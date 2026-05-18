package org.example.service;

import org.example.model.Student;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;
    private FileManager fileManager = new FileManager();

    public StudentManager() {
        students = fileManager.load();
    }

    public void addStudent(Student s) {
        students.add(s);
        fileManager.save(students);
    }

    public void showAll() {
        for (Student s : students) {
            System.out.println(s.display());
        }
    }

    public void findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println(s.display());
                return;
            }
        }
        System.out.println("Not found");
    }

    public void averageGrade() {
        if (students.isEmpty()) return;

        double sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        System.out.println("Average: " + (sum / students.size()));
    }

    public void topStudent() {
        if (students.isEmpty()) return;

        Student top = students.get(0);
        for (Student s : students) {
            if (s.getGrade() > top.getGrade()) {
                top = s;
            }
        }
        System.out.println("Top student: " + top.display());
    }
}