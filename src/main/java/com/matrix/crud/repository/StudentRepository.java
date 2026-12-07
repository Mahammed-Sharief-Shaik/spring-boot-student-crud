package com.matrix.crud.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.matrix.crud.model.Student;

// @Repository
public interface  StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByIsDeletedIsFalse();
    Optional<Student> findByIdAndIsDeletedIsFalse(Long id);
    // void deleteByIdAndIsDeletedIsFalse(Long id);
}
