package com.college.feemanagement.service;

import com.college.feemanagement.model.Student;
import com.college.feemanagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public Student saveStudent(Student student) {
        if (student.getId() == null) {
            if (student.getAdmissionDate() == null) {
                student.setAdmissionDate(LocalDate.now());
            }
            if (student.getStudentId() == null || student.getStudentId().isEmpty()) {
                student.setStudentId(generateStudentId());
            }
        }
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> searchStudents(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return studentRepository.findAll();
        }
        return studentRepository.searchStudents(keyword.trim());
    }

    public long countStudents() {
        return studentRepository.count();
    }

    public long countActiveStudents() {
        return studentRepository.findByStatus(Student.StudentStatus.ACTIVE).size();
    }

    private String generateStudentId() {
        long count = studentRepository.count() + 1;
        return "STU" + String.format("%04d", count);
    }

    public boolean existsByStudentId(String studentId) {
        return studentRepository.existsByStudentId(studentId);
    }

    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }
}
