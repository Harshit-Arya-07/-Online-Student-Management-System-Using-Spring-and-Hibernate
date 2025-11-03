package com.example.studentmgmt.web;

import com.example.studentmgmt.model.Course;
import com.example.studentmgmt.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.listCourses());
        model.addAttribute("course", new Course());
        return "courses";
    }

    @PostMapping
    public String add(@RequestParam String courseName, @RequestParam Integer duration) {
        courseService.addCourse(courseName, duration);
        return "redirect:/courses";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id, @RequestParam String courseName, @RequestParam Integer duration) {
        courseService.updateCourse(id, courseName, duration);
        return "redirect:/courses";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }
}
