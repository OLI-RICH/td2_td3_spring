package com.exercice.td3_spring.service;

import com.exercice.td3_spring.model.Student;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> addStudents(List<Student> newStudents) {
        students.addAll(newStudents);
        return new ArrayList<>(students);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
}
