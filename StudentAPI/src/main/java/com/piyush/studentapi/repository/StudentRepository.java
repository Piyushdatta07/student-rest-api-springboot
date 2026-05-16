package com.piyush.studentapi.repository;

import com.piyush.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * StudentRepository - JPA handles all DB operations automatically
 * No SQL needed! Spring generates queries from method names.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Find all students in a branch
    List<Student> findByBranch(String branch);

    // Find students with CGPA greater than given value
    List<Student> findByCgpaGreaterThan(double cgpa);

    // Find students by semester
    List<Student> findBySemester(int semester);

    // Check if email already exists
    boolean existsByEmail(String email);
}
