package com.fashionhub.controller;

import com.fashionhub.service.CourseService;
import com.fashionhub.service.UserService;
import com.fashionhub.repository.EnquiryRepository;
import com.fashionhub.repository.EnrollmentRepository;
import com.fashionhub.entity.Enrollment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private EnquiryRepository enquiryRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("courses", courseService.getAllCourses());
        
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        model.addAttribute("enrollments", enrollments);
        model.addAttribute("enquiries", enquiryRepository.findAll());
        
        double totalRevenue = enrollments.stream()
            .mapToDouble(e -> (e.getCourse() != null && e.getCourse().getFees() != null) ? e.getCourse().getFees() : 0.0)
            .sum();
        model.addAttribute("totalRevenue", totalRevenue);
        
        return "admin/dashboard";
    }

    @GetMapping("/user/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin/dashboard?userDeleted";
    }

    @GetMapping("/course/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/dashboard?courseDeleted";
    }
}
