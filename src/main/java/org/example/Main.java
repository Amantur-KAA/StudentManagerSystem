package org.example;

import org.example.model.Student;
import org.example.service.StudentManager;

import java.util.Scanner;

public class    Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {
            System.out.println("1. Add student");
            System.out.println("2. Show all students");
            System.out.println("3. Find student");
            System.out.println("4. Average");
            System.out.println("5. Top student");
            System.out.println("6. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Grade: ");
                        double grade = sc.nextDouble();

                        manager.addStudent(new Student(id, name, grade));

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                        sc.nextLine();
                    }
                    break;

                case 2:
                    manager.showAll();
                    break;

                case 3:
                    System.out.print("Enter name: ");
                    String search = sc.nextLine();
                    manager.findStudent(search);
                    break;

                case 4:
                    manager.averageGrade();
                    break;

                case 5:
                    manager.topStudent();
                    break;

                case 6:
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("Invalid number! Enter from 1 to 6");
            }

        } while (choice != 6);
    }
}