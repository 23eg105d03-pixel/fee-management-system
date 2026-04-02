package com.college.feemanagement.config;

import com.college.feemanagement.model.*;
import com.college.feemanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final FeeStructureRepository feeStructureRepository;
    private final FeeRecordRepository feeRecordRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create Fee Structures
        FeeStructure btech = FeeStructure.builder()
                .feeName("B.Tech Annual Fee 2024")
                .course("B.Tech")
                .academicYear(2024)
                .tuitionFee(new BigDecimal("80000"))
                .examFee(new BigDecimal("3000"))
                .libraryFee(new BigDecimal("2000"))
                .labFee(new BigDecimal("5000"))
                .sportsFee(new BigDecimal("1500"))
                .otherFee(new BigDecimal("1000"))
                .description("B.Tech annual fee structure for 2024")
                .build();
        feeStructureRepository.save(btech);

        FeeStructure mba = FeeStructure.builder()
                .feeName("MBA Annual Fee 2024")
                .course("MBA")
                .academicYear(2024)
                .tuitionFee(new BigDecimal("120000"))
                .examFee(new BigDecimal("4000"))
                .libraryFee(new BigDecimal("3000"))
                .labFee(new BigDecimal("2000"))
                .sportsFee(new BigDecimal("1500"))
                .otherFee(new BigDecimal("1500"))
                .description("MBA annual fee structure for 2024")
                .build();
        feeStructureRepository.save(mba);

        FeeStructure bsc = FeeStructure.builder()
                .feeName("B.Sc Annual Fee 2024")
                .course("B.Sc")
                .academicYear(2024)
                .tuitionFee(new BigDecimal("40000"))
                .examFee(new BigDecimal("2000"))
                .libraryFee(new BigDecimal("1500"))
                .labFee(new BigDecimal("3000"))
                .sportsFee(new BigDecimal("1000"))
                .description("B.Sc annual fee structure for 2024")
                .build();
        feeStructureRepository.save(bsc);

        // Create Students
        Student s1 = Student.builder()
                .studentId("STU0001").firstName("Rahul").lastName("Sharma")
                .email("rahul.sharma@college.edu").phone("9876543210")
                .course("B.Tech").department("Computer Science").year(2)
                .admissionDate(LocalDate.of(2023, 7, 15))
                .status(Student.StudentStatus.ACTIVE)
                .address("123, Main Street, Delhi")
                .guardianName("Mr. Rajesh Sharma").guardianPhone("9876543200")
                .build();
        studentRepository.save(s1);

        Student s2 = Student.builder()
                .studentId("STU0002").firstName("Priya").lastName("Patel")
                .email("priya.patel@college.edu").phone("9876543211")
                .course("MBA").department("Business Administration").year(1)
                .admissionDate(LocalDate.of(2024, 7, 10))
                .status(Student.StudentStatus.ACTIVE)
                .address("45, Park Avenue, Mumbai")
                .guardianName("Mrs. Sunita Patel").guardianPhone("9876543201")
                .build();
        studentRepository.save(s2);

        Student s3 = Student.builder()
                .studentId("STU0003").firstName("Amit").lastName("Kumar")
                .email("amit.kumar@college.edu").phone("9876543212")
                .course("B.Sc").department("Physics").year(3)
                .admissionDate(LocalDate.of(2022, 7, 20))
                .status(Student.StudentStatus.ACTIVE)
                .address("78, Ring Road, Bangalore")
                .build();
        studentRepository.save(s3);

        Student s4 = Student.builder()
                .studentId("STU0004").firstName("Sneha").lastName("Gupta")
                .email("sneha.gupta@college.edu").phone("9876543213")
                .course("B.Tech").department("Electronics").year(1)
                .admissionDate(LocalDate.of(2024, 7, 12))
                .status(Student.StudentStatus.ACTIVE)
                .address("22, Lake View, Chennai")
                .build();
        studentRepository.save(s4);

        Student s5 = Student.builder()
                .studentId("STU0005").firstName("Vikram").lastName("Singh")
                .email("vikram.singh@college.edu").phone("9876543214")
                .course("B.Tech").department("Mechanical").year(4)
                .admissionDate(LocalDate.of(2021, 7, 18))
                .status(Student.StudentStatus.ACTIVE)
                .address("56, Civil Lines, Jaipur")
                .build();
        studentRepository.save(s5);

        // Create Fee Records
        FeeRecord fr1 = FeeRecord.builder()
                .student(s1).feeStructure(btech)
                .academicYear(2024).semester("Odd")
                .totalAmount(btech.getTotalFee())
                .paidAmount(new BigDecimal("50000"))
                .discountAmount(BigDecimal.ZERO)
                .status(FeeRecord.FeeStatus.PARTIAL)
                .dueDate(LocalDate.of(2024, 9, 30))
                .createdDate(LocalDate.of(2024, 7, 15))
                .build();
        feeRecordRepository.save(fr1);

        FeeRecord fr2 = FeeRecord.builder()
                .student(s2).feeStructure(mba)
                .academicYear(2024).semester("Odd")
                .totalAmount(mba.getTotalFee())
                .paidAmount(mba.getTotalFee())
                .discountAmount(BigDecimal.ZERO)
                .status(FeeRecord.FeeStatus.PAID)
                .dueDate(LocalDate.of(2024, 8, 31))
                .createdDate(LocalDate.of(2024, 7, 10))
                .build();
        feeRecordRepository.save(fr2);

        FeeRecord fr3 = FeeRecord.builder()
                .student(s3).feeStructure(bsc)
                .academicYear(2024).semester("Odd")
                .totalAmount(bsc.getTotalFee())
                .paidAmount(BigDecimal.ZERO)
                .discountAmount(BigDecimal.ZERO)
                .status(FeeRecord.FeeStatus.OVERDUE)
                .dueDate(LocalDate.of(2024, 8, 15))
                .createdDate(LocalDate.of(2024, 7, 20))
                .build();
        feeRecordRepository.save(fr3);

        FeeRecord fr4 = FeeRecord.builder()
                .student(s4).feeStructure(btech)
                .academicYear(2024).semester("Odd")
                .totalAmount(btech.getTotalFee())
                .paidAmount(BigDecimal.ZERO)
                .discountAmount(BigDecimal.ZERO)
                .status(FeeRecord.FeeStatus.PENDING)
                .dueDate(LocalDate.of(2024, 10, 31))
                .createdDate(LocalDate.of(2024, 7, 12))
                .build();
        feeRecordRepository.save(fr4);

        // Create Payments
        Payment p1 = Payment.builder()
                .receiptNumber("REC-2024-001")
                .feeRecord(fr1).amount(new BigDecimal("30000"))
                .paymentMode(Payment.PaymentMode.ONLINE)
                .transactionId("TXN123456")
                .paymentDate(LocalDateTime.of(2024, 7, 16, 10, 30))
                .collectedBy("admin").status(Payment.PaymentStatus.SUCCESS)
                .remarks("First installment").build();
        paymentRepository.save(p1);

        Payment p2 = Payment.builder()
                .receiptNumber("REC-2024-002")
                .feeRecord(fr1).amount(new BigDecimal("20000"))
                .paymentMode(Payment.PaymentMode.CASH)
                .paymentDate(LocalDateTime.of(2024, 8, 5, 11, 0))
                .collectedBy("accountant").status(Payment.PaymentStatus.SUCCESS)
                .remarks("Second installment").build();
        paymentRepository.save(p2);

        Payment p3 = Payment.builder()
                .receiptNumber("REC-2024-003")
                .feeRecord(fr2).amount(mba.getTotalFee())
                .paymentMode(Payment.PaymentMode.NEFT)
                .transactionId("NEFT789012")
                .paymentDate(LocalDateTime.of(2024, 7, 11, 9, 0))
                .collectedBy("admin").status(Payment.PaymentStatus.SUCCESS)
                .remarks("Full payment").build();
        paymentRepository.save(p3);
    }
}
