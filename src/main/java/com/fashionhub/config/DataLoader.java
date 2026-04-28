package com.fashionhub.config;

import com.fashionhub.entity.Course;
import com.fashionhub.entity.User;
import com.fashionhub.repository.CourseRepository;
import com.fashionhub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // ALWAYS clear courses and enrollments on startup for a fresh slate
        System.out.println(">>> Clearing all courses and enrollments from the database...");
        courseRepository.deleteAll();
        
        if (userRepository.findByEmail("admin@fashionhub.com").isEmpty()) {
            userRepository.deleteAll();
            
            // 1. Create Default Users (Keep these for access)
            User admin = new User();
            admin.setName("Super Admin");
            admin.setEmail("admin@fashionhub.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);

            User instructor = new User();
            instructor.setName("Jane Designer");
            instructor.setEmail("instructor@fashionhub.com");
            instructor.setPassword(passwordEncoder.encode("design123"));
            instructor.setRole("ROLE_INSTRUCTOR");
            userRepository.save(instructor);

            System.out.println(">>> Default Users Created (Admin & Instructor).");

            // 2. Seed key courses matching the Navigation Bar exactly
            saveCourse("Diploma in Fashion Designing", "Fashion Designing", "DIPLOMA", "https://images.unsplash.com/photo-1558769132-cb1aea458c5e?auto=format&fit=crop&q=80", "1 Year", 95000.0, instructor, 
                "A comprehensive one-year program covering garment construction, fashion illustration, and textile science.");
            
            saveCourse("Fashion Designing", "Fashion Designing", "BASIC", "https://images.unsplash.com/photo-1539109136881-3be0616acf4b?auto=format&fit=crop&q=80", "6 Months", 45000.0, instructor,
                "Foundation course for beginners in the world of fashion.");

            saveCourse("Jewellery Designing", "Jewellery Designing", "BASIC", "https://images.unsplash.com/photo-1599643477877-530eb83abc8e?auto=format&fit=crop&q=80", "6 Months", 55000.0, instructor,
                "Master the fundamentals of precious metal design.");

            saveCourse("Interior Designing", "Interior Designing", "BASIC", "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?auto=format&fit=crop&q=80", "6 Months", 65000.0, instructor,
                "Conceptualize and create stunning residential spaces.");

            saveCourse("Bachelor of Fashion Design (B.Des / B.Sc Fashion Design)", "Fashion Designing", "UG", "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?auto=format&fit=crop&q=80", "3 Years", 280000.0, instructor,
                "Our flagship undergraduate degree program for future fashion leaders.");

            System.out.println(">>> All sample courses have been removed as requested.");
            System.out.println(">>> Key Navigation Courses Seeded (Fashion, Jewellery, Interior, Diploma).");
        }
    }

    private void saveCourse(String name, String cat, String level, String img, String dur, Double fees, User inst, String desc) {
        Course c = new Course();
        c.setName(name);
        c.setCategory(cat);
        c.setLevel(level);
        c.setImageUrl(img);
        c.setDuration(dur);
        c.setFees(fees);
        c.setInstructor(inst);
        c.setDescription(desc);
        courseRepository.save(c);
    }
}
