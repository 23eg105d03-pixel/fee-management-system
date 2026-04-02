package com.college.feemanagement.service;

import com.college.feemanagement.model.*;
import com.college.feemanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FeeService {

    private final FeeRecordRepository feeRecordRepository;
    private final FeeStructureRepository feeStructureRepository;
    private final PaymentRepository paymentRepository;
    private final StudentRepository studentRepository;

    // --- Fee Structure ---
    public List<FeeStructure> getAllFeeStructures() {
        return feeStructureRepository.findAll();
    }

    public Optional<FeeStructure> getFeeStructureById(Long id) {
        return feeStructureRepository.findById(id);
    }

    public FeeStructure saveFeeStructure(FeeStructure feeStructure) {
        return feeStructureRepository.save(feeStructure);
    }

    public void deleteFeeStructure(Long id) {
        feeStructureRepository.deleteById(id);
    }

    // --- Fee Records ---
    public List<FeeRecord> getAllFeeRecords() {
        return feeRecordRepository.findAll();
    }

    public Optional<FeeRecord> getFeeRecordById(Long id) {
        return feeRecordRepository.findById(id);
    }

    public List<FeeRecord> getFeeRecordsByStudent(Long studentId) {
        return feeRecordRepository.findByStudentId(studentId);
    }

    public FeeRecord createFeeRecord(Long studentId, Long feeStructureId, Integer academicYear, String semester, LocalDate dueDate, String remarks) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        FeeStructure feeStructure = feeStructureRepository.findById(feeStructureId)
                .orElseThrow(() -> new RuntimeException("Fee structure not found"));

        FeeRecord record = FeeRecord.builder()
                .student(student)
                .feeStructure(feeStructure)
                .academicYear(academicYear)
                .semester(semester)
                .totalAmount(feeStructure.getTotalFee())
                .paidAmount(BigDecimal.ZERO)
                .discountAmount(BigDecimal.ZERO)
                .status(FeeRecord.FeeStatus.PENDING)
                .dueDate(dueDate)
                .createdDate(LocalDate.now())
                .remarks(remarks)
                .build();

        return feeRecordRepository.save(record);
    }

    public FeeRecord saveFeeRecord(FeeRecord feeRecord) {
        return feeRecordRepository.save(feeRecord);
    }

    public void deleteFeeRecord(Long id) {
        feeRecordRepository.deleteById(id);
    }

    // --- Payments ---
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public List<Payment> getRecentPayments() {
        return paymentRepository.findTop10ByOrderByPaymentDateDesc();
    }

    public Payment recordPayment(Long feeRecordId, BigDecimal amount, Payment.PaymentMode mode,
                                  String transactionId, String chequeNumber, String bankName,
                                  String collectedBy, String remarks) {
        FeeRecord feeRecord = feeRecordRepository.findById(feeRecordId)
                .orElseThrow(() -> new RuntimeException("Fee record not found"));

        Payment payment = Payment.builder()
                .receiptNumber(generateReceiptNumber())
                .feeRecord(feeRecord)
                .amount(amount)
                .paymentMode(mode)
                .transactionId(transactionId)
                .chequeNumber(chequeNumber)
                .bankName(bankName)
                .paymentDate(LocalDateTime.now())
                .collectedBy(collectedBy)
                .remarks(remarks)
                .status(Payment.PaymentStatus.SUCCESS)
                .build();

        paymentRepository.save(payment);

        // Update fee record
        BigDecimal newPaid = feeRecord.getPaidAmount().add(amount);
        feeRecord.setPaidAmount(newPaid);

        BigDecimal effective = feeRecord.getTotalAmount().subtract(
                feeRecord.getDiscountAmount() != null ? feeRecord.getDiscountAmount() : BigDecimal.ZERO);

        if (newPaid.compareTo(effective) >= 0) {
            feeRecord.setStatus(FeeRecord.FeeStatus.PAID);
        } else if (newPaid.compareTo(BigDecimal.ZERO) > 0) {
            feeRecord.setStatus(FeeRecord.FeeStatus.PARTIAL);
        }

        feeRecordRepository.save(feeRecord);
        return payment;
    }

    // --- Dashboard Stats ---
    public BigDecimal getTotalFeeAmount() {
        return feeRecordRepository.getTotalFeeAmount();
    }

    public BigDecimal getTotalPaidAmount() {
        return feeRecordRepository.getTotalPaidAmount();
    }

    public BigDecimal getTotalCollected() {
        return paymentRepository.getTotalCollected();
    }

    public Long countOverdueFees() {
        return feeRecordRepository.countOverdueFees();
    }

    public Long countPaidFees() {
        return feeRecordRepository.countPaidFees();
    }

    public long countFeeRecords() {
        return feeRecordRepository.count();
    }

    private String generateReceiptNumber() {
        return "REC-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
}
