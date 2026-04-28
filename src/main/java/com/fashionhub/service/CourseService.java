package com.fashionhub.service;

import com.fashionhub.entity.Course;
import com.fashionhub.entity.User;
import com.fashionhub.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Course> getCoursesByCategory(String category) {
        return courseRepository.findByCategory(category);
    }

    public List<Course> getCoursesByInstructor(User instructor) {
        return courseRepository.findByInstructor(instructor);
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public Course getCourseByName(String name) {
        return courseRepository.findByName(name).orElse(null);
    }

    public List<Course> searchCourses(String query) {
        if (query == null || query.trim().isEmpty()) return List.of();
        // Replace spaces with % to allow partial matches like "Fashion Design" matching "Fashion and Apparel Design"
        String flexibleQuery = query.trim().replaceAll("\\s+", "%");
        return courseRepository.searchCourses(flexibleQuery);
    }



    public List<Course> getCoursesByLevel(String level) {
        return courseRepository.findByLevel(level);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
