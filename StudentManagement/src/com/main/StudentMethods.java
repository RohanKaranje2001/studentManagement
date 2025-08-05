package com.main;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMethods {
	private ArrayList<Student> studentList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        float marks = sc.nextFloat();

        Student newStudent = new Student(id, name, marks);
        studentList.add(newStudent);
        System.out.println(" Student added successfully.");
    }

    public void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            System.out.println("\nStudent Records:");
            for (Student s : studentList) {
                System.out.println(s);
            }
        }
    }

    public void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Student s : studentList) {
            if (s.getId() == id) {
            	sc.nextLine(); 
                System.out.print("Enter new name: ");
                String name = sc.nextLine();
                System.out.print("Enter new marks: ");
                float marks = sc.nextFloat();

                s.setName(name);
                s.setMarks(marks);
                found = true;
                System.out.println(" Student record updated successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println(" Student ID not found.");
        }
    }

    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        boolean removed = studentList.removeIf(s -> s.getId() == id);

        if (removed) {
            System.out.println(" Student deleted successfully.");
        } else {
            System.out.println(" Student ID not found.");
        }
    }
}
