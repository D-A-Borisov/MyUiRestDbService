package com.example.MyUiRestDbService.dao;

import com.example.MyUiRestDbService.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findById(Long studentId);

    void deleteById(Long studentId);
}