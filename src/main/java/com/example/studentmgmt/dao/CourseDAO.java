package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Course;

import java.util.List;

public interface CourseDAO {
    Long save(Course course);
    void update(Course course);
    void delete(Long id);
    Course findById(Long id);
    Course findByName(String name);
    List<Course> findAll();
}
