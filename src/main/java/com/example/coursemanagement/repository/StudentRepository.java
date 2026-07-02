package com.example.coursemanagement.repository;

import com.example.coursemanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    Optional<Student> findByNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}