package org.example.service;

import org.example.model.Student;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private final String FILE_NAME = "students.txt";

    public void save(ArrayList<Student> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.println(s.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    public ArrayList<Student> load() {
        ArrayList<Student> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double grade = Double.parseDouble(data[2]);

                list.add(new Student(id, name, grade));
            }
        } catch (Exception e) {
            System.out.println("No file or error loading");
        }

        return list;
    }
}