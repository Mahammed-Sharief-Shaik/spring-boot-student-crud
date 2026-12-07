package com.matrix.crud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.matrix.crud.exception.StudentNotFoundException;
import com.matrix.crud.model.Student;
import com.matrix.crud.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentRequest) {
        // business logic for verification/validation
        // ............

        Student studentResponse = studentRepository.save(studentRequest);
        return studentResponse;
    }

    public List<Student> getAllStudents() {
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    public Student getStudentById(Long studentId) {
        return studentRepository
                .findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
    }

    public Student updateStudent(Student studentRequest, Long id) {
        Student existingStudent = studentRepository
                .findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        existingStudent.setName(studentRequest.getName());
        existingStudent.setRegNo(studentRequest.getRegNo());
        existingStudent.setEmail(studentRequest.getEmail());
        existingStudent.setDegree(studentRequest.getDegree());
        existingStudent.setBranch(studentRequest.getBranch());
        existingStudent.setSpecialization(studentRequest.getSpecialization());
        existingStudent.setDob(studentRequest.getDob());
        existingStudent.setYear(studentRequest.getYear());

        return studentRepository.save(existingStudent);
    }

    public Student patchStudent(Long id, Student studentReq) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (studentReq.getName() != null) {
            existing.setName(studentReq.getName());
        }
        if (studentReq.getRegNo() != null) {
            existing.setRegNo(studentReq.getRegNo());
        }
        if (studentReq.getEmail() != null) {
            existing.setEmail(studentReq.getEmail());
        }
        if (studentReq.getDegree() != null) {
            existing.setDegree(studentReq.getDegree());
        }
        if (studentReq.getBranch() != null) {
            existing.setBranch(studentReq.getBranch());
        }
        if (studentReq.getSpecialization() != null) {
            existing.setSpecialization(studentReq.getSpecialization());
        }
        if (studentReq.getDob() != null) {
            existing.setDob(studentReq.getDob());
        }
        if (studentReq.getYear() != 0) { // Or != null if using Integer instead of int
            existing.setYear(studentReq.getYear());
        }

        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

}
