package main;

import service.StudentService;
import exception.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while(true) {
            System.out.println("\n===== STUDENT PERFORMANCE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks");
            System.out.println("3. View Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Sort Students");
            System.out.println("7. Top Performers");
            System.out.println("8. View All Students");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            try {

                switch(choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        service.addStudent(id, name);
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Subject: ");
                        String subject = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        service.addMarks(sid, subject, marks);
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        service.viewStudent(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        service.deleteStudent(sc.nextInt());
                        break;

                    case 5:
                        System.out.print("Enter ID: ");
                        service.searchStudent(sc.nextInt());
                        break;

                    case 6:
                        System.out.println("1. Sort by ID");
                        System.out.println("2. Sort by Name");
                        System.out.println("3. Sort by Average");

                        int sortChoice = sc.nextInt();

                        if(sortChoice == 1)
                            service.sortById();
                        else if(sortChoice == 2)
                            service.sortByName();
                        else
                            service.sortByAverage();

                        break;

                    case 7:
                        System.out.print("Enter top N students: ");
                        int n = sc.nextInt();
                        service.topPerformers(n);
                        break;

                    case 8:
                        service.viewAllStudents();
                        break;

                    case 9:
                        System.out.println("Exiting...");
                        System.out.println("Thank you! Visit Again!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }
            } catch(Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
