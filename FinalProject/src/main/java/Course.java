import lombok.Getter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;


    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getDepartmentId() + "-" + String.format("%02d", nextId);
        nextId++;
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }


    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }


    public void setCredits(double credits) {
        this.credits = credits;
    }


    public void setDepartment(Department department) {
        this.department = department;
    }


    public void setAssignments(List<Assignment> assignments) {
        this.assignments = assignments;
    }


    public void setRegisteredStudents(List<Student> registeredStudents) {
        this.registeredStudents = registeredStudents;
    }


    public void setFinalScores(List<Integer> finalScores) {
        this.finalScores = finalScores;
    }


    public static int getNextId() {
        return nextId;
    }


    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        boolean valid = Math.abs(sum - 100) < 0.0001;
        return valid;
    }


    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        finalScores.add(null);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        return true;
    }


    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }


    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;

            for (int j = 0; j < assignments.size(); j++) {
                Integer score = assignments.get(j).getScores().get(i);

                if (score != null) {
                    total += score * assignments.get(j).getWeight();
                }
            }

            averages[i] = (int) Math.round(total / 100);
        }

        return averages;
    }


    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }


    public void displayScores() {
        System.out.printf("Course: %s (%s)\n", courseName, courseId);
        System.out.printf("%-20s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }

        System.out.printf("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%15s", (score == null) ? "-" : score);
            }

            Integer finalScore = finalScores.get(i);
            System.out.printf("%15s\n", (finalScore == null) ? "-" : finalScore);
        }

        System.out.printf("%-20s", "Average");

        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }

        System.out.printf("\n");
    }


    public String toSimplifiedString() {
        String departmentName = (department == null) ? "null" : department.getDepartmentName();

        return courseId + " - " + courseName + " - " + credits + " credits - " + departmentName;
    }


    @Override
    public String toString() {
        String departmentName = (department == null) ? "null" : department.getDepartmentName();
        String assignmentText = "";

        for (Assignment assignment : assignments) {
            assignmentText += "\n    " + assignment.toString();
        }

        String studentText = "";

        for (Student student : registeredStudents) {
            studentText += "\n    " + student.toSimplifiedString();
        }

        return "Course: " + courseId + " - " + courseName + " - " + credits + " credits - " + departmentName
                + "\n  Assignments:" + assignmentText
                + "\n  Registered students:" + studentText
                + "\n  Assignment weights valid: " + isAssignmentWeightValid();
    }


    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Course)) {
            return false;
        }

        Course course = (Course) object;

        return this.courseId != null && this.courseId.equals(course.courseId);
    }
}
