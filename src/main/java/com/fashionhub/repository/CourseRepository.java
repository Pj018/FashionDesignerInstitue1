package com.fashionhub.repository;

import com.fashionhub.entity.Course;
import com.fashionhub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCategory(String category);
    List<Course> findByInstructor(User instructor);
    List<Course> findByNameContainingIgnoreCase(String name);
    List<Course> findByLevel(String level);
    java.util.Optional<Course> findByName(String name);

    @Query("SELECT c FROM Course c WHERE " +
           "LOWER(c.name) LIKE LOWER(CONCAT('%',:query,'%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%',:query,'%')) OR " +
           "LOWER(c.category) LIKE LOWER(CONCAT('%',:query,'%'))")
    List<Course> searchCourses(@Param("query") String query);
}


