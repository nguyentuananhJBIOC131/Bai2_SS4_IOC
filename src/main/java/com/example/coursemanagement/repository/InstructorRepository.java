package com.example.coursemanagement.repository;

import com.example.coursemanagement.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    Optional<Instructor> findByEmail(String email);

    Optional<Instructor> findByNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}