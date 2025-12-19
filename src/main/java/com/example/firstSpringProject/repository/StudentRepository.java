package com.example.firstSpringProject.repository;

import com.example.firstSpringProject.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // You can add custom query methods here if needed
    Optional<Student> findByEmailId(String emailId);
}
