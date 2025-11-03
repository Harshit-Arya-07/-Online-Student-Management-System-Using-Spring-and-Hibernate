package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.PaymentDAO;
import com.example.studentmgmt.model.Payment;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class PaymentService {
    private final PaymentDAO paymentDAO;

    public PaymentService(PaymentDAO paymentDAO) {
        this.paymentDAO = paymentDAO;
    }

    @Transactional(readOnly = true)
    public List<Payment> findByStudent(Long studentId) {
        return paymentDAO.findByStudentId(studentId);
    }

    @Transactional(readOnly = true)
    public List<Payment> findAll() {
        return paymentDAO.findAll();
    }
}
