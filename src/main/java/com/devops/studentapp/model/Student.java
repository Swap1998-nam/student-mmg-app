package com.devops.studentapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be 2-50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Course is required")
    private String course;

    @Min(value = 1, message = "Grade must be at least 1")
    @Max(value = 10, message = "Grade must be at most 10")
    private int grade;

    // Constructors
    public Student() {}

    public Student(String name, String email, String course, int grade) {
        this.name   = name;
        this.email  = email;
        this.course = course;
        this.grade  = grade;
    }

    // Getters & Setters
    public Long getId()              { return id; }
    public void setId(Long id)       { this.id = id; }

    public String getName()          { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }

    public String getCourse()              { return course; }
    public void setCourse(String course)   { this.course = course; }

    public int getGrade()            { return grade; }
    public void setGrade(int grade)  { this.grade = grade; }
}
