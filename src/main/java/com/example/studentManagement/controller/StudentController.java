package com.example.studentManagement.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.studentManagement.model.Student;
import com.example.studentManagement.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/api/studentGet")
    public List<Student> getAllStudents() {
        return service.listAll();
    }

    @PostMapping("/api/studentPost")
    public Student createStudent(@RequestBody Student student) {
        return service.save(student);
    }

    @GetMapping("/api/student/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = service.get(id);
        if (student == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(student);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        Student student = service.get(id);
        if (student == null) return ResponseEntity.notFound().build();

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setCourse(updatedStudent.getCourse());

        return ResponseEntity.ok(service.save(student));
    } 
    @DeleteMapping("/api/student/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("doctor deleted successfully");
       
    }

}


