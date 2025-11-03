package com.example.studentmgmt.web;

import com.example.studentmgmt.service.FeeService;
import com.example.studentmgmt.service.PaymentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/payments")
public class PaymentController {
    private final FeeService feeService;
    private final PaymentService paymentService;

    public PaymentController(FeeService feeService, PaymentService paymentService) {
        this.feeService = feeService;
        this.paymentService = paymentService;
    }

    @GetMapping
    public String all(Model model) {
        model.addAttribute("payments", paymentService.findAll());
        return "payments";
    }

    @PostMapping("/pay")
    public String pay(@RequestParam Long studentId, @RequestParam BigDecimal amount) {
        feeService.payFee(studentId, amount);
        return "redirect:/students/" + studentId;
    }

    @PostMapping("/refund")
    public String refund(@RequestParam Long studentId, @RequestParam BigDecimal amount) {
        feeService.refund(studentId, amount);
        return "redirect:/students/" + studentId;
    }
}
