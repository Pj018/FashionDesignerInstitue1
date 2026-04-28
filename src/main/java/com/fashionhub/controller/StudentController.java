package com.fashionhub.controller;

import com.fashionhub.entity.Course;
import com.fashionhub.entity.User;
import com.fashionhub.service.CourseService;
import com.fashionhub.service.EnrollmentService;
import com.fashionhub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        if (principal == null) {
            // Handle guest view for post-payment demonstration
            User guest = User.builder()
                    .name("Guest Student")
                    .email("guest@example.com")
                    .role("ROLE_USER")
                    .build();
            model.addAttribute("user", guest);
            model.addAttribute("isGuest", true);
            model.addAttribute("availableCourses", courseService.getAllCourses());
            return "student/dashboard";
        }
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        model.addAttribute("isGuest", false);
        model.addAttribute("enrollments", enrollmentService.getEnrollmentsByUser(user));
        model.addAttribute("availableCourses", courseService.getAllCourses());
        return "student/dashboard";
    }

    @PostMapping("/enroll/{id}")
    public String enroll(@PathVariable Long id, Principal principal) {
        User user = userService.findByEmail(principal.getName());
        Course course = courseService.getCourseById(id);
        enrollmentService.enroll(user, course);
        return "redirect:/student/dashboard?enrolled";
    }

    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        return "student/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User user, Principal principal) {
        userService.updateProfile(user);
        // If email changed, we might need to re-login, but for now just redirect
        return "redirect:/student/profile?updated";
    }
}
