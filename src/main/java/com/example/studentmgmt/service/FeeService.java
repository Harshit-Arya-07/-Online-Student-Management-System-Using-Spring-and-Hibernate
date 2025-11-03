package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.PaymentDAO;
import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.model.Payment;
import com.example.studentmgmt.model.Student;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FeeService {
    private final StudentDAO studentDAO;
    private final PaymentDAO paymentDAO;

    public FeeService(StudentDAO studentDAO, PaymentDAO paymentDAO) {
        this.studentDAO = studentDAO;
        this.paymentDAO = paymentDAO;
    }

    @Transactional
    public Long payFee(Long studentId, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        Student s = studentDAO.findById(studentId);
        if (s == null) throw new IllegalArgumentException("Student not found: " + studentId);
        // Deduct from balance on payment
        s.setBalance(s.getBalance().subtract(amount));
        studentDAO.update(s);
        Payment p = new Payment(s, amount, LocalDateTime.now());
        return paymentDAO.save(p);
    }

    @Transactional
    public Long refund(Long studentId, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        Student s = studentDAO.findById(studentId);
        if (s == null) throw new IllegalArgumentException("Student not found: " + studentId);
        // Add back to balance on refund
        s.setBalance(s.getBalance().add(amount));
        studentDAO.update(s);
        Payment p = new Payment(s, amount.negate(), LocalDateTime.now());
        return paymentDAO.save(p);
    }
}
