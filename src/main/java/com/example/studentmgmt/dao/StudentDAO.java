package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Student;

import java.util.List;

public interface StudentDAO {
    Long save(Student student);
    void update(Student student);
    void delete(Long id);
    Student findById(Long id);
    List<Student> findAll();
}
