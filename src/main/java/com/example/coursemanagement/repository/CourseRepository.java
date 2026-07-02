package com.example.coursemanagement.repository;

import com.example.coursemanagement.entity.Course;
import com.example.coursemanagement.enums.CourseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByStatus(CourseStatus status);

    List<Course> findByInstructorId(Long instructorId);

   List<Course> findByTitleContainingIgnoreCase(String keyword);

    long countByStatus(CourseStatus status);
}