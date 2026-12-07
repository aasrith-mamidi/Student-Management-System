
package com.sms;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        while (true) {
            System.out.println("STUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Create Student");
            System.out.println("2. Add Course");
            System.out.println("3. View Students");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. View Courses");
            System.out.println("8. Assign Course");
            System.out.println("9. Add Result");
            System.out.println("10. View Result");
            System.out.println("11. Exit");

            System.out.println("Enter Your Choice:");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("Enter Student ID:");
                int studentId = sc.nextInt();

                System.out.println("Enter Student Name:");
                String name = sc.next();

                System.out.println("Enter Age:");
                int age = sc.nextInt();

                System.out.println("Enter Email:");
                String email = sc.next();

                service.createStudent(studentId, name, age, email);
                break;

            case 2:
                System.out.println("Enter Course ID:");
                int courseId = sc.nextInt();

                System.out.println("Enter Course Name:");
                String courseName = sc.next();

                System.out.println("Enter Course Duration:");
                int duration = sc.nextInt();

                service.addCourse(courseId, courseName, duration);
                break;

            case 3:
                service.viewStudents();
                break;

            case 4:
                System.out.println("Enter Student ID:");
                studentId = sc.nextInt();

                service.searchStudent(studentId);
                break;

            case 5:
                System.out.println("Enter Student ID:");
                studentId = sc.nextInt();

                System.out.println("Enter Updated Name:");
                name = sc.next();

                System.out.println("Enter Updated Age:");
                age = sc.nextInt();

                System.out.println("Enter Updated Email:");
                email = sc.next();

                service.updateStudent(studentId, name, age, email);
                break;

            case 6:
                System.out.println("Enter Student ID:");
                studentId = sc.nextInt();

                service.deleteStudent(studentId);
                break;

            case 7:
                service.viewCourses();
                break;

            case 8:
                System.out.println("Enter Student ID:");
                studentId = sc.nextInt();

                System.out.println("Enter Course ID:");
                courseId = sc.nextInt();

                service.assignCourse(studentId, courseId);
                break;

            case 9:
                System.out.println("Enter Result ID:");
                int resultId = sc.nextInt();

                System.out.println("Enter Student ID:");
                studentId = sc.nextInt();

                System.out.println("Enter Obtained Marks:");
                double marks = sc.nextDouble();

                System.out.println("Enter Total Marks:");
                double totalMarks = sc.nextDouble();

                service.addResult(resultId, studentId, marks, totalMarks);
                break;

            case 10:
                System.out.println("Enter Student ID:");
                studentId = sc.nextInt();

                service.viewResult(studentId);
                break;

            case 11:
                System.out.println("Exiting Student Management System");
                sc.close();
                return;

            default:
                System.out.println("Please Enter a Valid Choice");
            }
        }
    }
}
