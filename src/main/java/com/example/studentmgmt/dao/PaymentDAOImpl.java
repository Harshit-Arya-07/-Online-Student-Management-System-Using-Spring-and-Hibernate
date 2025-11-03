package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Payment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {
    private final SessionFactory sessionFactory;

    public PaymentDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Payment payment) {
        return (Long) currentSession().save(payment);
    }

    @Override
    public List<Payment> findByStudentId(Long studentId) {
        return currentSession()
                .createQuery("from Payment p where p.student.studentId = :sid order by p.date desc", Payment.class)
                .setParameter("sid", studentId)
                .getResultList();
    }

    @Override
    public List<Payment> findAll() {
        return currentSession().createQuery("from Payment p order by p.date desc", Payment.class).getResultList();
    }
}
