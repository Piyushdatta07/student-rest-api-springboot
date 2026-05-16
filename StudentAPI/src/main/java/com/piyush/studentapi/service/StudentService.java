package com.piyush.studentapi.service;

import com.piyush.studentapi.model.Student;
import com.piyush.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * StudentService - Business Logic Layer
 * Controller → Service → Repository → Database
 */
@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Get student by email
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    // Get students by branch
    public List<Student> getStudentsByBranch(String branch) {
        return studentRepository.findByBranch(branch);
    }

    // Get students by semester
    public List<Student> getStudentsBySemester(int semester) {
        return studentRepository.findBySemester(semester);
    }

    // Get top performers (CGPA > threshold)
    public List<Student> getTopPerformers(double cgpa) {
        return studentRepository.findByCgpaGreaterThan(cgpa);
    }

    // Create new student
    public Student createStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already registered: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    // Update existing student
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setBranch(updatedStudent.getBranch());
        existing.setSemester(updatedStudent.getSemester());
        existing.setCgpa(updatedStudent.getCgpa());

        return studentRepository.save(existing);
    }

    // Delete student
    public String deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with ID: " + id);
        }
        studentRepository.deleteById(id);
        return "Student with ID " + id + " deleted successfully.";
    }

    // Get total student count
    public long getTotalCount() {
        return studentRepository.count();
    }
}
