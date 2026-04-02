package com.college.feemanagement.controller;

import com.college.feemanagement.model.*;
import com.college.feemanagement.service.FeeService;
import com.college.feemanagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/fees")
@RequiredArgsConstructor
public class FeeController {
    private final FeeService feeService;
    private final StudentService studentService;

    @GetMapping("/structures")
    public String listStructures(Model model) {
        model.addAttribute("structures", feeService.getAllFeeStructures());
        return "fee/structures";
    }

    @GetMapping("/structures/new")
    public String newStructure(Model model) {
        model.addAttribute("structure", new FeeStructure());
        return "fee/structure-form";
    }

    @PostMapping("/structures/save")
    public String saveStructure(@ModelAttribute FeeStructure structure, RedirectAttributes ra) {
        feeService.saveFeeStructure(structure);
        ra.addFlashAttribute("success", "Fee structure saved!");
        return "redirect:/fees/structures";
    }

    @GetMapping("/structures/{id}/edit")
    public String editStructure(@PathVariable Long id, Model model) {
        model.addAttribute("structure", feeService.getFeeStructureById(id).orElseThrow());
        return "fee/structure-form";
    }

    @PostMapping("/structures/{id}/delete")
    public String deleteStructure(@PathVariable Long id, RedirectAttributes ra) {
        feeService.deleteFeeStructure(id);
        ra.addFlashAttribute("success", "Fee structure deleted!");
        return "redirect:/fees/structures";
    }

    @GetMapping("/records")
    public String listRecords(Model model) {
        model.addAttribute("records", feeService.getAllFeeRecords());
        return "fee/records";
    }

    @GetMapping("/records/new")
    public String newRecord(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("structures", feeService.getAllFeeStructures());
        return "fee/record-form";
    }

    @PostMapping("/records/save")
    public String saveRecord(@RequestParam Long studentId, @RequestParam Long feeStructureId,
                              @RequestParam Integer academicYear, @RequestParam String semester,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
                              @RequestParam(required = false) String remarks, RedirectAttributes ra) {
        feeService.createFeeRecord(studentId, feeStructureId, academicYear, semester, dueDate, remarks);
        ra.addFlashAttribute("success", "Fee record created!");
        return "redirect:/fees/records";
    }

    @GetMapping("/records/{id}/view")
    public String viewRecord(@PathVariable Long id, Model model) {
        model.addAttribute("record", feeService.getFeeRecordById(id).orElseThrow());
        return "fee/record-view";
    }

    @PostMapping("/records/{id}/delete")
    public String deleteRecord(@PathVariable Long id, RedirectAttributes ra) {
        feeService.deleteFeeRecord(id);
        ra.addFlashAttribute("success", "Fee record deleted!");
        return "redirect:/fees/records";
    }

    @GetMapping("/payments")
    public String listPayments(Model model) {
        model.addAttribute("payments", feeService.getAllPayments());
        return "fee/payments";
    }

    @GetMapping("/payments/new")
    public String newPayment(@RequestParam(required = false) Long feeRecordId, Model model) {
        if (feeRecordId != null) model.addAttribute("selectedRecord", feeService.getFeeRecordById(feeRecordId).orElse(null));
        model.addAttribute("records", feeService.getAllFeeRecords());
        model.addAttribute("paymentModes", Payment.PaymentMode.values());
        return "fee/payment-form";
    }

    @PostMapping("/payments/save")
    public String savePayment(@RequestParam Long feeRecordId, @RequestParam BigDecimal amount,
                               @RequestParam Payment.PaymentMode paymentMode,
                               @RequestParam(required = false) String transactionId,
                               @RequestParam(required = false) String chequeNumber,
                               @RequestParam(required = false) String bankName,
                               @RequestParam(required = false) String collectedBy,
                               @RequestParam(required = false) String remarks, RedirectAttributes ra) {
        Payment payment = feeService.recordPayment(feeRecordId, amount, paymentMode, transactionId, chequeNumber, bankName, collectedBy, remarks);
        ra.addFlashAttribute("success", "Payment recorded! Receipt: " + payment.getReceiptNumber());
        return "redirect:/fees/payments";
    }

    @GetMapping("/payments/{id}/receipt")
    public String viewReceipt(@PathVariable Long id, Model model) {
        model.addAttribute("payment", feeService.getPaymentById(id).orElseThrow());
        return "fee/receipt";
    }
}
