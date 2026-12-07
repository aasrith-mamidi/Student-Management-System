
package com.sms;

import java.util.LinkedHashMap;

public class StudentService {

    LinkedHashMap<Integer, Student> students;
    LinkedHashMap<Integer, Course> courses;
    LinkedHashMap<Integer, Result> results;

    public StudentService() {
        students = new LinkedHashMap<>();
        courses = new LinkedHashMap<>();
        results = new LinkedHashMap<>();
    }
    // Create Student
    public void createStudent(int id, String name, int age, String email) {
        if (students.containsKey(id)) {
            System.out.println("Student ID Already Exists");
        } else {
            Student student = new Student(id, name, age, email);
            students.put(id, student);
            System.out.println("Student Created Successfully");
        }
    }
    // Add Course
    public void addCourse(int id, String name, int duration) {
        if (courses.containsKey(id)) {
            System.out.println("Course ID Already Exists");
        } else {
            Course course = new Course(id, name, duration);
            courses.put(id, course);
            System.out.println("Course Added Successfully");
        }
    }
    // View Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Records Found");
        } else {
            for (Student student : students.values()) {
                System.out.println(student);
            }
        }
    }
    // Search Student
    public void searchStudent(int id) {
        if (students.containsKey(id)) {
            Student student = students.get(id);
            System.out.println(student);
        } else {
            try {
                throw new InvalidStudentException();
            } catch (InvalidStudentException e) {
                e.printStackTrace();
            }
        }
    }
    // Update Student
    public void updateStudent(int id, String name, int age, String email) {
        if (students.containsKey(id)) {
            Student student = students.get(id);

            student.setStudentName(name);
            student.setAge(age);
            student.setEmail(email);

            System.out.println("Student Updated Successfully");
        } else {
            try {
                throw new InvalidStudentException();
            } catch (InvalidStudentException e) {
            	e.printStackTrace();
            }
        }
    }
    // Delete Student
    public void deleteStudent(int id) {

        if (students.containsKey(id)) {
            students.remove(id);
            results.remove(id);
            System.out.println("Student Deleted Successfully");
        } else {
            try {
                throw new InvalidStudentException();
            } catch (InvalidStudentException e) {
            	e.printStackTrace();
            }
        }
    }
    // View Courses
    public void viewCourses() {

        if (courses.isEmpty()) {
            System.out.println("No Courses Available");
        } else {
            for (Course course : courses.values()) {
                System.out.println(course);
            }
        }
    }
    // Assign Course to Student
    public void assignCourse(int studentId, int courseId) {

        if (!students.containsKey(studentId)) {
            System.out.println("Invalid Student ID");
        } else if (!courses.containsKey(courseId)) {
            try {
                throw new InvalidCourseException();
            } catch (InvalidCourseException e) {
            	e.printStackTrace();;
            }
        } else {
            System.out.println("Course Assigned Successfully");
        }
    }
    // Add Result
    public void addResult(int resultId, int studentId, double marks, double totalMarks) {

        if (!students.containsKey(studentId)) {
            System.out.println("Invalid Student ID");
            return;
        }

        if (results.containsKey(resultId)) {
            System.out.println("Result ID Already Exists");
            return;
        }

        if (marks < 0 || totalMarks <= 0 || marks > totalMarks) {
            System.out.println("Invalid Marks");
            return;
        }

        double percentage = (marks / totalMarks) * 100;

        String grade;

        if (percentage >= 90) {
            grade = "A";
        } else if (percentage >= 75) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }

        Result result = new Result(
                resultId, studentId, marks, percentage, grade);

        results.put(resultId, result);

        System.out.println("Result Added Successfully");
    }
    // View Result
    public void viewResult(int studentId) {

        if (!students.containsKey(studentId)) {
            System.out.println("Invalid Student ID");
            return;
        }

        boolean found = false;

        for (Result result : results.values()) {
            if (result.getStudentId() == studentId) {
                System.out.println(result);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Result Not Available");
        }
    }
}
