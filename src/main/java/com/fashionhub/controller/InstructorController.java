package com.fashionhub.controller;

import com.fashionhub.entity.Course;
import com.fashionhub.entity.User;
import com.fashionhub.service.CourseService;
import com.fashionhub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.UUID;

@Controller
@RequestMapping("/instructor")
public class InstructorController {

    @Value("${app.upload.dir}")
    private String uploadDir;


    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        User instructor = userService.findByEmail(principal.getName());
        model.addAttribute("instructor", instructor);
        model.addAttribute("myCourses", courseService.getCoursesByInstructor(instructor));
        return "instructor/dashboard";
    }

    @GetMapping("/course/add")
    public String addCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "instructor/course_form";
    }

    @PostMapping("/course/save")
    public String saveCourse(@ModelAttribute Course course, @RequestParam("imageFile") MultipartFile imageFile, Principal principal) {
        User instructor = userService.findByEmail(principal.getName());
        course.setInstructor(instructor);

        if (!imageFile.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path uploadPath = Paths.get(uploadDir).toAbsolutePath();
                
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(imageFile.getInputStream(), filePath);
                course.setImageUrl("/images/" + fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        
        courseService.saveCourse(course);
        return "redirect:/instructor/dashboard?saved";
    }


    @GetMapping("/course/edit/{id}")
    public String editCourseForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        return "instructor/course_form";
    }

    @GetMapping("/course/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/instructor/dashboard?deleted";
    }
}
