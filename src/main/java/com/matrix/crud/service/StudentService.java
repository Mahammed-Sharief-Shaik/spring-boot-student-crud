package com.matrix.crud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.matrix.crud.exception.StudentAlreadyExistsException;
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
        if (studentRequest.getId() != null && studentRepository.existsById(studentRequest.getId())) {
            throw new StudentAlreadyExistsException(studentRequest.getId());
        }

        studentRequest.setDeleted(false);
        return studentRepository.save(studentRequest);
    }

    public List<Student> getAllStudents() {
        List<Student> studentList = studentRepository.findByIsDeletedIsFalse();
        return studentList;
    }

    public Student getStudentById(Long studentId) {
        return studentRepository
                .findByIdAndIsDeletedIsFalse(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
    }

    public Student updateStudent(Student studentRequest, Long id) {
        Student existingStudent = studentRepository
                .findByIdAndIsDeletedIsFalse(id)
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
        Student existing = studentRepository.findByIdAndIsDeletedIsFalse(id)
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
    if (!studentRepository.existsById(id)) {
        throw new StudentNotFoundException(id);
    }
    studentRepository.deleteById(id);
}

    public void softDelete(Long id) {
    Student student = studentRepository.findByIdAndIsDeletedIsFalse(id)
            .orElseThrow(() -> new StudentNotFoundException(id));

    student.setDeleted(true);
    studentRepository.save(student);
}

}
