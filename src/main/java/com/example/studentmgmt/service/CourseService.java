package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.CourseDAO;
import com.example.studentmgmt.model.Course;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class CourseService {
    private final CourseDAO courseDAO;

    public CourseService(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    @Transactional
    public Long addCourse(String name, Integer duration) {
        return courseDAO.save(new Course(name, duration));
    }

    @Transactional
    public void updateCourse(Long id, String name, Integer duration) {
        Course c = courseDAO.findById(id);
        if (c == null) throw new IllegalArgumentException("Course not found: " + id);
        if (name != null && !name.isBlank()) c.setCourseName(name);
        if (duration != null) c.setDuration(duration);
        courseDAO.update(c);
    }

    @Transactional
    public void deleteCourse(Long id) {
        courseDAO.delete(id);
    }

    @Transactional(readOnly = true)
    public List<Course> listCourses() {
        return courseDAO.findAll();
    }

    @Transactional(readOnly = true)
    public Course getCourse(Long id) {
        return courseDAO.findById(id);
    }
}
