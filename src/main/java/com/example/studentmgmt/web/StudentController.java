package com.example.studentmgmt.web;

import com.example.studentmgmt.model.Student;
import com.example.studentmgmt.service.CourseService;
import com.example.studentmgmt.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.listStudents());
        model.addAttribute("courses", courseService.listCourses());
        return "students";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudent(id));
        model.addAttribute("courses", courseService.listCourses());
        return "student_view";
    }

    @PostMapping
    public String add(@RequestParam String name, @RequestParam(defaultValue = "0") BigDecimal balance) {
        studentService.addStudent(name, balance);
        return "redirect:/students";
    }

    @PostMapping("/{id}/updateName")
    public String updateName(@PathVariable Long id, @RequestParam String name) {
        studentService.updateStudentName(id, name);
        return "redirect:/students/" + id;
    }

    @PostMapping("/{id}/assignCourse")
    public String assignCourse(@PathVariable Long id, @RequestParam Long courseId) {
        studentService.assignCourse(id, courseId);
        return "redirect:/students/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}
