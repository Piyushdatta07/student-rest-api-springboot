package com.piyush.studentapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Student Entity - Maps to 'students' table in H2 database
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Branch is required")
    private String branch;

    @Min(value = 1, message = "Semester must be at least 1")
    @Max(value = 8, message = "Semester cannot exceed 8")
    private int semester;

    @DecimalMin(value = "0.0") @DecimalMax(value = "10.0")
    private double cgpa;

    // Default constructor (required by JPA)
    public Student() {}

    // Parameterized constructor
    public Student(String name, String email, String branch, int semester, double cgpa) {
        this.name = name;
        this.email = email;
        this.branch = branch;
        this.semester = semester;
        this.cgpa = cgpa;
    }

    // Getters
    public Long getId()         { return id; }
    public String getName()     { return name; }
    public String getEmail()    { return email; }
    public String getBranch()   { return branch; }
    public int getSemester()    { return semester; }
    public double getCgpa()     { return cgpa; }

    // Setters
    public void setId(Long id)          { this.id = id; }
    public void setName(String name)    { this.name = name; }
    public void setEmail(String email)  { this.email = email; }
    public void setBranch(String branch){ this.branch = branch; }
    public void setSemester(int sem)    { this.semester = sem; }
    public void setCgpa(double cgpa)    { this.cgpa = cgpa; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', email='" + email +
               "', branch='" + branch + "', semester=" + semester + ", cgpa=" + cgpa + "}";
    }
}
