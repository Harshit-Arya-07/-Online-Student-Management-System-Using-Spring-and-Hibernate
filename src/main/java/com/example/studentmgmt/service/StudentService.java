package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.CourseDAO;
import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.model.Course;
import com.example.studentmgmt.model.Student;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

public class StudentService {
    private final StudentDAO studentDAO;
    private final CourseDAO courseDAO;

    public StudentService(StudentDAO studentDAO, CourseDAO courseDAO) {
        this.studentDAO = studentDAO;
        this.courseDAO = courseDAO;
    }

    @Transactional
    public Long addStudent(String name, BigDecimal initialBalance) {
        Student s = new Student(name, initialBalance);
        return studentDAO.save(s);
    }

    @Transactional(readOnly = true)
    public Student getStudent(Long id) {
        return studentDAO.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Student> listStudents() {
        return studentDAO.findAll();
    }

    @Transactional
    public void updateStudentName(Long id, String newName) {
        Student s = studentDAO.findById(id);
        if (s == null) throw new IllegalArgumentException("Student not found: " + id);
        s.setName(newName);
        studentDAO.update(s);
    }

    @Transactional
    public void assignCourse(Long studentId, Long courseId) {
        Student s = studentDAO.findById(studentId);
        if (s == null) throw new IllegalArgumentException("Student not found: " + studentId);
        Course c = courseDAO.findById(courseId);
        if (c == null) throw new IllegalArgumentException("Course not found: " + courseId);
        s.setCourse(c);
        studentDAO.update(s);
    }

    @Transactional
    public void deleteStudent(Long id) {
        studentDAO.delete(id);
    }
}
