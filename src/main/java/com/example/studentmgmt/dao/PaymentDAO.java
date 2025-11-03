package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Payment;

import java.util.List;

public interface PaymentDAO {
    Long save(Payment payment);
    List<Payment> findByStudentId(Long studentId);
    List<Payment> findAll();
}
