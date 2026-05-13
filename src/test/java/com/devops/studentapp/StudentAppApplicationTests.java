package com.devops.studentapp;

import com.devops.studentapp.model.Student;
import com.devops.studentapp.repository.StudentRepository;
import com.devops.studentapp.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentAppApplicationTests {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void contextLoads() {
        assertNotNull(studentService);
    }

    @Test
    void testSaveAndRetrieveStudent() {
        Student s = new Student("Test User", "testuser@test.com", "DevOps", 8);
        Student saved = studentService.saveStudent(s);

        assertNotNull(saved.getId());
        assertEquals("Test User", saved.getName());
    }

    @Test
    void testGetAllStudents() {
        List<Student> students = studentService.getAllStudents();
        assertFalse(students.isEmpty());
    }

    @Test
    void testDeleteStudent() {
        Student s = new Student("Delete Me", "deleteme@test.com", "Testing", 5);
        Student saved = studentService.saveStudent(s);

        studentService.deleteStudent(saved.getId());

        assertThrows(RuntimeException.class, () -> studentService.getStudentById(saved.getId()));
    }

    @Test
    void testTotalCount() {
        long count = studentService.getTotalCount();
        assertTrue(count >= 0);
    }
}
