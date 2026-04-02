package com.college.feemanagement.controller;

import com.college.feemanagement.service.FeeService;
import com.college.feemanagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    private final StudentService studentService;
    private final FeeService feeService;

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalStudents", studentService.countStudents());
        model.addAttribute("activeStudents", studentService.countActiveStudents());
        model.addAttribute("totalFeeAmount", feeService.getTotalFeeAmount());
        model.addAttribute("totalPaidAmount", feeService.getTotalPaidAmount());
        model.addAttribute("totalCollected", feeService.getTotalCollected());
        model.addAttribute("overdueFees", feeService.countOverdueFees());
        model.addAttribute("paidFees", feeService.countPaidFees());
        model.addAttribute("totalFeeRecords", feeService.countFeeRecords());
        model.addAttribute("recentPayments", feeService.getRecentPayments());
        return "dashboard";
    }
}
