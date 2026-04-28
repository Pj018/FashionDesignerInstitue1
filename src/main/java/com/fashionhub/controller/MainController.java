package com.fashionhub.controller;

import com.fashionhub.entity.Course;
import com.fashionhub.entity.User;
import com.fashionhub.service.CourseService;
import com.fashionhub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class MainController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserService userService;

    @Autowired
    private com.fashionhub.service.EnrollmentService enrollmentService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("fashionCourses", courseService.getCoursesByCategory("Fashion"));
        model.addAttribute("jewelleryCourses", courseService.getCoursesByCategory("Jewellery"));
        model.addAttribute("animationCourses", courseService.getCoursesByCategory("Animation"));
        model.addAttribute("interiorCourses", courseService.getCoursesByCategory("Interior"));
        return "main_index";
    }

    @GetMapping("/fashion")
    public String fashion(Model model) {
        model.addAttribute("courses", courseService.getCoursesByCategory("Fashion"));
        model.addAttribute("title", "Fashion Design");
        return "category_view";
    }

    @GetMapping("/jewellery")
    public String jewellery(Model model) {
        model.addAttribute("courses", courseService.getCoursesByCategory("Jewellery"));
        model.addAttribute("title", "Jewellery Design");
        return "category_view";
    }

    @GetMapping("/animation")
    public String animation(Model model) {
        model.addAttribute("courses", courseService.getCoursesByCategory("Animation"));
        model.addAttribute("title", "Animation & VFX");
        return "category_view";
    }

    @GetMapping("/interior")
    public String interior(Model model) {
        model.addAttribute("courses", courseService.getCoursesByCategory("Interior"));
        model.addAttribute("title", "Interior Design");
        return "category_view";
    }

    @GetMapping("/search")
    public String search(@RequestParam("query") String query, Model model) {
        model.addAttribute("courses", courseService.searchCourses(query));
        model.addAttribute("title", "Search Results for: " + query);
        return "category_view";
    }

    @GetMapping("/programs/ug")
    public String programsUG(Model model) {
        model.addAttribute("courses", courseService.getCoursesByLevel("UG"));
        model.addAttribute("title", "Undergraduate Programs (UG)");
        return "category_view";
    }

    @GetMapping("/programs/pg")
    public String programsPG(Model model) {
        model.addAttribute("courses", courseService.getCoursesByLevel("PG"));
        model.addAttribute("title", "Postgraduate Programs (PG)");
        return "category_view";
    }

    @GetMapping("/programs/diploma")
    public String programsDiploma(Model model) {
        model.addAttribute("courses", courseService.getCoursesByLevel("DIPLOMA"));
        model.addAttribute("title", "Diploma Programs");
        return "category_view";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        // Default to student role if not set
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER");
        }
        userService.saveUser(user);
        return "redirect:/login?registered";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/student-life")
    public String studentLife() {
        return "student_life";
    }

    @GetMapping("/course/{id}")
    public String courseDetails(@PathVariable("id") Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) return "redirect:/";
        model.addAttribute("course", course);
        return "course_details";
    }

    @GetMapping("/payment/{id}")
    public String paymentPage(@PathVariable("id") Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) return "redirect:/";
        model.addAttribute("course", course);
        return "payment";
    }

    @GetMapping("/payment-success")
    public String paymentSuccess() {
        return "payment_success";
    }

    @PostMapping("/payment/process/{id}")
    public String processPayment(@PathVariable("id") Long courseId, Authentication authentication) {
        if (authentication == null) return "redirect:/login"; // Must be logged in to save enrollment
        
        User user = userService.findByEmail(authentication.getName());
        Course course = courseService.getCourseById(courseId);
        
        if (user != null && course != null) {
            enrollmentService.enroll(user, course);
            return "redirect:/payment-success";
        }
        return "redirect:/";
    }

    @Autowired
    private com.fashionhub.repository.EnquiryRepository enquiryRepository;

    @PostMapping("/contact/send")
    public String handleEnquiry(@ModelAttribute com.fashionhub.entity.Enquiry enquiry) {
        enquiryRepository.save(enquiry);
        return "redirect:/contact?success";
    }

    @GetMapping("/portfolio/student")
    public String studentPortfolio(Model model) {
        return "student_portfolio";
    }

    @GetMapping("/portfolio/top-designers")
    public String topDesigners(Model model) {
        return "top_designers";
    }

    @GetMapping("/portfolio/final-year")
    public String finalYearProjects(Model model) {
        return "final_year_projects";
    }

    @GetMapping("/portfolio/fashion-collections")
    public String fashionCollections(Model model) {
        return "fashion_collections";
    }

    @GetMapping("/showcase/fashion-shows")
    public String fashionShows(Model model) {
        return "fashion_shows";
    }

    @GetMapping("/showcase/jewellery-exhibitions")
    public String jewelleryExhibitions(Model model) {
        return "jewellery_exhibitions";
    }

    @GetMapping("/showcase/animation-projects")
    public String animationProjects(Model model) {
        return "animation_projects";
    }

    @GetMapping("/showcase/interior-gallery")
    public String interiorGallery(Model model) {
        return "interior_gallery";
    }

    @GetMapping("/courses/view")
    public String viewCourseByName(@RequestParam("name") String name) {
        Course course = courseService.getCourseByName(name);
        if (course != null) {
            return "redirect:/course/" + course.getId();
        }
        return "redirect:/search?query=" + name;
    }

    @GetMapping("/default")
    public String defaultAfterLogin(Authentication authentication) {
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin/dashboard";
        } else if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_INSTRUCTOR"))) {
            return "redirect:/instructor/dashboard";
        }
        return "redirect:/student/dashboard";
    }
}
