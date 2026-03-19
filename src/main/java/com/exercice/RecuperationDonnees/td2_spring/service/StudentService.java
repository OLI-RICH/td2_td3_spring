package com.exercice.RecuperationDonnees.td2_spring.service;

import com.exercice.RecuperationDonnees.td2_spring.model.Student;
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


    public String getStudentNames() {
        if (students.isEmpty()) {
            return "Aucun étudiant enregistré";
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < students.size(); i++) {
            result.append(students.get(i).getFullName());
            if (i < students.size() - 1) {
                result.append(", ");
            }
        }
        return result.toString();
    }
}
