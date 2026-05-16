package com.piyush.studentapi.controller;

import com.piyush.studentapi.model.Student;
import com.piyush.studentapi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * StudentController - REST API Endpoints
 *
 * Base URL: http://localhost:8080/api/students
 *
 * GET    /api/students              → Get all students
 * GET    /api/students/{id}         → Get student by ID
 * GET    /api/students/email/{email}→ Get student by email
 * GET    /api/students/branch/{b}   → Get students by branch
 * GET    /api/students/semester/{s} → Get students by semester
 * GET    /api/students/toppers      → Get CGPA > 8.0
 * GET    /api/students/count        → Total student count
 * POST   /api/students              → Create new student
 * PUT    /api/students/{id}         → Update student
 * DELETE /api/students/{id}         → Delete student
 */
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ─────────────────────────────────────────
    // GET ALL STUDENTS
    // ─────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // ─────────────────────────────────────────
    // GET STUDENT BY ID
    // ─────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─────────────────────────────────────────
    // GET STUDENT BY EMAIL
    // ─────────────────────────────────────────
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getStudentByEmail(@PathVariable String email) {
        return studentService.getStudentByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─────────────────────────────────────────
    // GET STUDENTS BY BRANCH
    // ─────────────────────────────────────────
    @GetMapping("/branch/{branch}")
    public ResponseEntity<List<Student>> getByBranch(@PathVariable String branch) {
        return ResponseEntity.ok(studentService.getStudentsByBranch(branch));
    }

    // ─────────────────────────────────────────
    // GET STUDENTS BY SEMESTER
    // ─────────────────────────────────────────
    @GetMapping("/semester/{semester}")
    public ResponseEntity<List<Student>> getBySemester(@PathVariable int semester) {
        return ResponseEntity.ok(studentService.getStudentsBySemester(semester));
    }

    // ─────────────────────────────────────────
    // GET TOP PERFORMERS (CGPA > 8.0)
    // ─────────────────────────────────────────
    @GetMapping("/toppers")
    public ResponseEntity<List<Student>> getToppers() {
        return ResponseEntity.ok(studentService.getTopPerformers(8.0));
    }

    // ─────────────────────────────────────────
    // GET TOTAL COUNT
    // ─────────────────────────────────────────
    @GetMapping("/count")
    public ResponseEntity<String> getCount() {
        return ResponseEntity.ok("Total Students: " + studentService.getTotalCount());
    }

    // ─────────────────────────────────────────
    // CREATE NEW STUDENT (POST)
    // ─────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> createStudent(@Valid @RequestBody Student student) {
        try {
            Student created = studentService.createStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ─────────────────────────────────────────
    // UPDATE STUDENT (PUT)
    // ─────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id,
                                            @Valid @RequestBody Student student) {
        try {
            Student updated = studentService.updateStudent(id, student);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─────────────────────────────────────────
    // DELETE STUDENT (DELETE)
    // ─────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        try {
            String message = studentService.deleteStudent(id);
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
