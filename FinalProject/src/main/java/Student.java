import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Student {
    private String studentId;
    private String studentName;
    @Setter private Gender gender;
    @Setter private Address address;
    @Setter private Department department;
    @Setter private List<Course> registeredCourses;
    private static int nextId = 1;


    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        nextId++;
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }


    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }


    public static int getNextId() {
        return nextId;
    }


    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);

        if (!course.getRegisteredStudents().contains(this)) {
            course.getRegisteredStudents().add(this);
        }

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        course.getFinalScores().add(null);

        return true;
    }


    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);

        if (course.getRegisteredStudents().contains(this)) {
            course.getRegisteredStudents().remove(this);
        }

        return true;
    }


    public String toSimplifiedString() {
        String departmentName = (department == null) ? "null" : department.getDepartmentName();

        return studentId + " - " + studentName + " - " + departmentName;
    }


    @Override
    public String toString() {
        String addressText = (address == null) ? "null" : address.toString();
        String departmentName = (department == null) ? "null" : department.getDepartmentName();
        String courseText = "";

        for (Course course : registeredCourses) {
            String courseDepartment = (course.getDepartment() == null)
                    ? "null"
                    : course.getDepartment().getDepartmentName();

            courseText += "\n    " + course.getCourseId() + " - " + course.getCourseName()
                    + " - " + courseDepartment;
        }

        return "Student: " + studentId + " - " + studentName + " - " + gender
                + "\n  Address: " + addressText
                + "\n  Department: " + departmentName
                + "\n  Courses:" + courseText;
    }


    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Student)) {
            return false;
        }

        Student student = (Student) object;

        return this.studentId != null && this.studentId.equals(student.studentId);
    }
}
