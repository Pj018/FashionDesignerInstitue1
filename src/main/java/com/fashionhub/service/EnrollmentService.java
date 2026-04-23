package com.fashionhub.service;

import com.fashionhub.entity.Enrollment;
import com.fashionhub.entity.User;
import com.fashionhub.entity.Course;
import com.fashionhub.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment enroll(User user, Course course) {
        if (enrollmentRepository.findByUserAndCourse(user, course).isPresent()) {
            return null; // Already enrolled
        }
        Enrollment enrollment = Enrollment.builder()
                .user(user)
                .course(course)
                .build();
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByUser(User user) {
        return enrollmentRepository.findByUser(user);
    }

    public List<Enrollment> getEnrollmentsByCourse(Course course) {
        return enrollmentRepository.findByCourse(course);
    }
}
