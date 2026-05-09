package com.school.controller;

import com.school.model.Student;
import com.school.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class StudentWebController {

    @Autowired
    private StudentService studentService;

    // Homepage with Search - Now using optimized service method
    // Homepage with Search
    @GetMapping("/")
    public String home(@RequestParam(required = false) String keyword, Model model) {
        Pageable pageable = PageRequest.of(0, 50); // Show up to 50 students for UI

        Page<Student> studentsPage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            studentsPage = studentService.searchStudents(keyword.trim(), pageable);
            model.addAttribute("keyword", keyword.trim());
        } else {
            studentsPage = studentService.searchStudents(null, pageable);
        }

        model.addAttribute("students", studentsPage.getContent());
        return "students";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("isEdit", false);
        return "add-student";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("isEdit", true);
        return "add-student";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, 
                              @RequestParam(required = false) Boolean isEdit) {
        try {
            if (Boolean.TRUE.equals(isEdit)) {
                studentService.updateStudent(student.getId(), student);
            } else {
                studentService.addStudent(student);
            }
            return "redirect:/";
        } catch (Exception e) {
            return "redirect:/";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/";
    }
}