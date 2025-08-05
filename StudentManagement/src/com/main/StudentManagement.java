package com.main;

import java.util.Scanner;

public class StudentManagement {

	public static void main(String[] args) {

		
		StudentMethods Sm = new StudentMethods();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                	Sm.addStudent();
                    break;

                case 2:
                	Sm.viewStudents();
                    break;

                case 3:
                	Sm.updateStudent();
                    break;

                case 4:
                	Sm.deleteStudent();
                    break;

                case 5:
                    System.out.println("Program is Exited...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
        
        //sc.close();
	}

}
