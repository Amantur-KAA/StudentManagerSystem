package org.example.model;

import org.example.exception.InvalidGradeException;

public class Student extends Person {
    private double grade;

    public Student(int id, String name, double grade) throws InvalidGradeException {
        super(id, name);
        setGrade(grade);
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) throws InvalidGradeException {
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeException("Grade must be between 0 and 100!");
        }
        this.grade = grade;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + grade;
    }

    public String display() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}