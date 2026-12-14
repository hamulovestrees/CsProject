# Final Project

Name: Harman Singh Lakhian
Student ID: YOUR STUDENT ID

Introduction to Programming 420-SF1-RE.00001, term 20263.

## About

This project keeps track of students, courses and assignments.

- A student has a name, a gender, an address and a department.
- A course belongs to a department and has assignments.
- A student can register in a course and drop a course.
- A course checks that its assignment weights add up to 100.
- A course generates random scores and prints a score table.

## Classes

- Address: street number, street, city, province and postal code.
- Department: department id and name.
- Student: student id, name, gender, address and department.
- Assignment: assignment id, name, weight and scores.
- Course: course id, name, credits, department, assignments and students.
- Util: toTitleCase.

## How to run

    mvn compile
    mvn test
    mvn exec:java -Dexec.mainClass=Main

The class diagram is in class-diagram.md.
