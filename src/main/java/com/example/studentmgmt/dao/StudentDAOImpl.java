package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class StudentDAOImpl implements StudentDAO {
    private final SessionFactory sessionFactory;

    public StudentDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Student student) {
        return (Long) currentSession().save(student);
    }

    @Override
    public void update(Student student) {
        currentSession().update(student);
    }

    @Override
    public void delete(Long id) {
        Student s = currentSession().get(Student.class, id);
        if (s != null) currentSession().delete(s);
    }

    @Override
    public Student findById(Long id) {
        return currentSession().get(Student.class, id);
    }

    @Override
    public List<Student> findAll() {
        return currentSession().createQuery("from Student", Student.class).getResultList();
    }
}
