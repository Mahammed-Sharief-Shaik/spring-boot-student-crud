package com.matrix.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.matrix.crud.model.Student;

// @Repository
public interface  StudentRepository extends JpaRepository<Student, Long> {

}
