package com.exercice.RecuperationDonnees.td2_spring.controller;

import com.exercice.RecuperationDonnees.td2_spring.model.Student;
import com.exercice.RecuperationDonnees.td2_spring.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;


    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam(value = "name", defaultValue = "Inconnu") String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public ResponseEntity<String> addStudents(@RequestBody List<Student> students) {
        studentService.addStudents(students);
        String studentNames = studentService.getStudentNames();
        return ResponseEntity.ok(studentNames);
    }
    
    @GetMapping("/students")
    public ResponseEntity<String> getStudents(@RequestHeader(value = "Accept", defaultValue = "text/plain") String acceptHeader) {
        if ("text/plain".equals(acceptHeader)) {
            String studentNames = studentService.getStudentNames();
            return ResponseEntity.ok(studentNames);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_ACCEPTABLE)
                    .body("Format non supporté. Seul text/plain est accepté.");
        }
    }
}