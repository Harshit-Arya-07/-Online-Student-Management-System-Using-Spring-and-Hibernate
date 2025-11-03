package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class CourseDAOImpl implements CourseDAO {
    private final SessionFactory sessionFactory;

    public CourseDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Course course) {
        return (Long) currentSession().save(course);
    }

    @Override
    public void update(Course course) {
        currentSession().update(course);
    }

    @Override
    public void delete(Long id) {
        Course c = currentSession().get(Course.class, id);
        if (c != null) currentSession().delete(c);
    }

    @Override
    public Course findById(Long id) {
        return currentSession().get(Course.class, id);
    }

    @Override
    public Course findByName(String name) {
        return currentSession()
                .createQuery("from Course c where c.courseName = :name", Course.class)
                .setParameter("name", name)
                .uniqueResultOptional()
                .orElse(null);
    }

    @Override
    public List<Course> findAll() {
        return currentSession().createQuery("from Course", Course.class).getResultList();
    }
}
