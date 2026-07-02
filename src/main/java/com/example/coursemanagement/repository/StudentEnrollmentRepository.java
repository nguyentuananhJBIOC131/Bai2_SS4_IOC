package com.example.coursemanagement.repository;

import com.example.coursemanagement.entity.Course;
import com.example.coursemanagement.entity.Student;
import com.example.coursemanagement.entity.StudentEnrollment;
import com.example.coursemanagement.enums.CourseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment, Long> {

    List<StudentEnrollment> findByStudent(Student student);

    List<StudentEnrollment> findByCourse(Course course);

    Optional<StudentEnrollment> findByStudentAndCourse(Student student, Course course);

    List<StudentEnrollment> findByStatus(CourseStatus status);

    List<StudentEnrollment> findByStudentAndStatus(Student student, CourseStatus status);

    long countByCourse(Course course);

    long countByStudent(Student student);
}