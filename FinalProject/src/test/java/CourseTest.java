import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseTest {

    private Department createDepartment() {
        return new Department("Computer Science");
    }

    private Student createStudent(Department department) {
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");
        return new Student("yi wang", Gender.MALE, address, department);
    }

    @Test
    @DisplayName("constructor: the id is C-departmentId-twoDigits")
    void constructor_idFormat() {
        Department department = createDepartment();
        Course course = new Course("programming 1", 3, department);

        assertTrue(course.getCourseId().startsWith("C-" + department.getDepartmentId() + "-"));
        assertEquals(8, course.getCourseId().length());
        assertEquals("Programming 1", course.getCourseName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("addAssignment: always returns true and stores the assignment")
    void addAssignment_adds() {
        Course course = new Course("Programming 1", 3, createDepartment());

        assertTrue(course.addAssignment("assignment01", 50));
        assertEquals(1, course.getAssignments().size());
        assertEquals("Assignment01", course.getAssignments().get(0).getAssignmentName());
    }

    @Test
    @DisplayName("addAssignment: a null score is added for every student already registered")
    void addAssignment_nullScoreForRegisteredStudent() {
        Department department = createDepartment();
        Course course = new Course("Programming 1", 3, department);
        Student student = createStudent(department);
        course.registerStudent(student);

        course.addAssignment("Final Exam", 100);

        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    @DisplayName("isAssignmentWeightValid: 50 + 50 is valid")
    void isAssignmentWeightValid_valid() {
        Course course = new Course("Programming 1", 3, createDepartment());
        course.addAssignment("Assignment01", 50);
        course.addAssignment("Assignment02", 50);

        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    @DisplayName("isAssignmentWeightValid: 50 + 60 is not valid")
    void isAssignmentWeightValid_invalid() {
        Course course = new Course("Programming 1", 3, createDepartment());
        course.addAssignment("Assignment01", 50);
        course.addAssignment("Assignment02", 60);

        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    @DisplayName("registerStudent: adds the student on both sides and one null final score")
    void registerStudent_bothSides() {
        Department department = createDepartment();
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Assignment01", 100);
        Student student = createStudent(department);

        boolean result = course.registerStudent(student);

        assertTrue(result);
        assertTrue(course.getRegisteredStudents().contains(student));
        assertTrue(student.getRegisteredCourses().contains(course));
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertNull(course.getFinalScores().get(0));
    }

    @Test
    @DisplayName("registerStudent: a second registration returns false")
    void registerStudent_twice() {
        Department department = createDepartment();
        Course course = new Course("Programming 1", 3, department);
        Student student = createStudent(department);

        course.registerStudent(student);

        assertFalse(course.registerStudent(student));
        assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    @DisplayName("calcStudentsAverage: the weighted average of known scores")
    void calcStudentsAverage_knownScores() {
        Department department = createDepartment();
        Course course = new Course("Programming 1", 3, department);
        Student student1 = createStudent(department);
        Student student2 = createStudent(department);

        course.addAssignment("Assignment01", 50);
        course.addAssignment("Assignment02", 50);
        course.registerStudent(student1);
        course.registerStudent(student2);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getAssignments().get(0).getScores().set(1, 70);
        course.getAssignments().get(1).getScores().set(1, 100);

        int[] averages = course.calcStudentsAverage();

        assertEquals(85, averages[0]);
        assertEquals(85, averages[1]);
    }

    @Test
    @DisplayName("calcStudentsAverage: a null score counts as zero")
    void calcStudentsAverage_nullScore() {
        Department department = createDepartment();
        Course course = new Course("Programming 1", 3, department);
        Student student = createStudent(department);

        course.addAssignment("Assignment01", 50);
        course.addAssignment("Assignment02", 50);
        course.registerStudent(student);
        course.getAssignments().get(0).getScores().set(0, 90);

        int[] averages = course.calcStudentsAverage();

        assertEquals(45, averages[0]);
    }

    @Test
    @DisplayName("generateScores: fills every score and every final score")
    void generateScores_fillsEverything() {
        Department department = createDepartment();
        Course course = new Course("Programming 1", 3, department);
        Student student = createStudent(department);

        course.addAssignment("Assignment01", 50);
        course.addAssignment("Assignment02", 50);
        course.registerStudent(student);

        course.generateScores();

        for (Assignment assignment : course.getAssignments()) {
            assertNotNull(assignment.getScores().get(0));
        }

        assertNotNull(course.getFinalScores().get(0));
        assertTrue(course.getFinalScores().get(0) >= 0);
        assertTrue(course.getFinalScores().get(0) <= 100);
    }

    @Test
    @DisplayName("toSimplifiedString: contains the id, the name, the credits and the department")
    void toSimplifiedString_content() {
        Course course = new Course("Programming 1", 3, createDepartment());
        String text = course.toSimplifiedString();

        assertTrue(text.contains(course.getCourseId()));
        assertTrue(text.contains("Programming 1"));
        assertTrue(text.contains("3"));
        assertTrue(text.contains("Computer Science"));
    }

    @Test
    @DisplayName("toString: shows if the weights are valid")
    void toString_weightLine() {
        Course course = new Course("Programming 1", 3, createDepartment());
        course.addAssignment("Assignment01", 100);

        assertTrue(course.toString().contains("Assignment weights valid: true"));
    }

    @Test
    @DisplayName("equals: another type")
    void equals_otherType() {
        Course course = new Course("Programming 1", 3, createDepartment());

        assertFalse(course.equals("Programming 1"));
    }

    @Test
    @DisplayName("equals: two references to the same course")
    void equals_sameCourse() {
        Course course = new Course("Programming 1", 3, createDepartment());

        assertTrue(course.equals(course));
    }
}
