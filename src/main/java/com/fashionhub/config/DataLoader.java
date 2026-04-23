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
        if (userRepository.findByEmail("admin@fashionhub.com").isEmpty()) {
            // Clean slate for fresh setup
            courseRepository.deleteAll();
            userRepository.deleteAll();
            
            // 1. Create Users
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

            // 2. Create Courses with Category-specific High-Res Images
            
            // FASHION
            saveCourse("BSc. in Fashion and Apparel Design", "Fashion", "UG", "https://images.unsplash.com/photo-1539109136881-3be0616acf4b?auto=format&fit=crop&q=80", "3 Years", 185000.0, instructor, 
                "JD Institute offers a BSc. in Fashion and Apparel Design affiliated with Bengaluru City University. This program provides a foundation in fashion design through an exploratory curriculum, delving into fabric science, garment construction, and AI-driven design processes.");
            
            saveCourse("MSc. in Fashion Communication", "Fashion", "PG", "https://images.unsplash.com/photo-1441984904996-e0b6ba687e04?auto=format&fit=crop&q=80", "2 Years", 210000.0, instructor,
                "An advanced postgraduate program focusing on fashion journalism, PR, and digital media marketing for the global fashion capitals.");
            
            saveCourse("Fast Track Fashion Design", "Fashion", "DIPLOMA", "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?auto=format&fit=crop&q=80", "1 Year", 95000.0, instructor,
                "Intensive professional diploma for quick entry into the fashion industry with a focus on practical portfolio development.");

            // JEWELLERY
            saveCourse("B.Des in Jewellery Design", "Jewellery", "UG", "https://images.unsplash.com/photo-1599643477877-530eb83abc8e?auto=format&fit=crop&q=80", "4 Years", 175000.0, instructor, "Master the art of precious metal working and gemstone setting.");
            saveCourse("3D Jewellery Rendering", "Jewellery", "PG", "https://images.unsplash.com/photo-1515562141207-7a88be7ce338?auto=format&fit=crop&q=80", "2 Years", 220000.0, instructor, "Advanced CAD design for modern jewellery designers.");
            saveCourse("Diamond Grading", "Jewellery", "DIPLOMA", "https://images.unsplash.com/photo-1601121141461-9d6647bca1ed?auto=format&fit=crop&q=80", "6 Months", 45000.0, instructor, "Professional certification in diamond analysis and valuation.");
            
            // ANIMATION
            saveCourse("B.Des in Animation & VFX", "Animation", "UG", "https://images.unsplash.com/photo-1550745165-9bc0b252726f?auto=format&fit=crop&q=80", "4 Years", 165000.0, instructor, "Become a visual storyteller in the world of high-end animation.");
            saveCourse("3D Character Sculpting", "Animation", "PG", "https://images.unsplash.com/photo-1558655146-d09347e92766?auto=format&fit=crop&q=80", "2 Years", 195000.0, instructor, "Advanced digital sculpting with industry-standard tools.");
            saveCourse("CGI for Cinema", "Animation", "DIPLOMA", "https://images.unsplash.com/photo-1551269901-5c5e14c25df7?auto=format&fit=crop&q=80", "1 Year", 85000.0, instructor, "Master the visual effects used in modern Hollywood cinema.");

            // INTERIOR
            saveCourse("B.Sc in Interior Architecture", "Interior", "UG", "https://images.unsplash.com/photo-1618221195710-dd6b41faaea6?auto=format&fit=crop&q=80", "3 Years", 160000.0, instructor, "Designing spaces that inspire and empower.");
            saveCourse("M.Des in spatial Design", "Interior", "PG", "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?auto=format&fit=crop&q=80", "2 Years", 240000.0, instructor, "Conceptualizing the future of urban and spatial living environments.");
            saveCourse("Interior Styling", "Interior", "DIPLOMA", "https://images.unsplash.com/photo-1565538810643-95bdb8104517?auto=format&fit=crop&q=80", "6 Months", 40000.0, instructor, "The art of transforming spaces through textiles and lighting.");

            saveCourse("Masterclass in Couture", "Fashion", "PG", "https://images.unsplash.com/photo-1551488831-00ddcb6c6bd3?auto=format&fit=crop&q=80", "12 Months", 240000.0, instructor, "Comprehensive professional program designed by industry experts to master Masterclass in Couture in the Fashion domain.");

            System.out.println(">>> Database Reset & Seeded with 13 High-Res Programs!");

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
