import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentTest {

    private Student createStudent() {
        Department department = new Department("Computer Science");
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");

        return new Student("yi wang", Gender.MALE, address, department);
    }

    private Course createCourse(Department department) {
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Assignment01", 50);
        course.addAssignment("Assignment02", 50);

        return course;
    }

    @Test
    @DisplayName("constructor: the id starts with S and has six digits")
    void constructor_idFormat() {
        Student student = createStudent();

        assertTrue(student.getStudentId().startsWith("S"));
        assertEquals(7, student.getStudentId().length());
    }

    @Test
    @DisplayName("constructor: the name is stored in title case")
    void constructor_titleCaseName() {
        Student student = createStudent();

        assertEquals("Yi Wang", student.getStudentName());
    }

    @Test
    @DisplayName("registerCourse: adds the course on both sides and one null score per assignment")
    void registerCourse_bothSides() {
        Department department = new Department("Computer Science");
        Student student = createStudent();
        Course course = createCourse(department);

        boolean result = student.registerCourse(course);

        assertTrue(result);
        assertTrue(student.getRegisteredCourses().contains(course));
        assertTrue(course.getRegisteredStudents().contains(student));
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertEquals(1, course.getAssignments().get(1).getScores().size());
        assertNull(course.getAssignments().get(1).getScores().get(0));
        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
    }

    @Test
    @DisplayName("registerCourse: a second registration returns false")
    void registerCourse_twice() {
        Department department = new Department("Computer Science");
        Student student = createStudent();
        Course course = createCourse(department);

        student.registerCourse(course);

        assertFalse(student.registerCourse(course));
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getAssignments().get(0).getScores().size());
    }

    @Test
    @DisplayName("dropCourse: removes the course on both sides")
    void dropCourse_bothSides() {
        Department department = new Department("Computer Science");
        Student student = createStudent();
        Course course = createCourse(department);
        student.registerCourse(course);

        boolean result = student.dropCourse(course);

        assertTrue(result);
        assertFalse(student.getRegisteredCourses().contains(course));
        assertFalse(course.getRegisteredStudents().contains(student));
    }

    @Test
    @DisplayName("dropCourse: a course that was never registered returns false")
    void dropCourse_notRegistered() {
        Department department = new Department("Computer Science");
        Student student = createStudent();
        Course course = createCourse(department);

        assertFalse(student.dropCourse(course));
    }

    @Test
    @DisplayName("toSimplifiedString: contains the id, the name and the department name")
    void toSimplifiedString_content() {
        Student student = createStudent();
        String text = student.toSimplifiedString();

        assertTrue(text.contains(student.getStudentId()));
        assertTrue(text.contains("Yi Wang"));
        assertTrue(text.contains("Computer Science"));
    }

    @Test
    @DisplayName("equals: two references to the same student")
    void equals_sameId() {
        Student student = createStudent();

        assertTrue(student.equals(student));
    }

    @Test
    @DisplayName("equals: two students have different ids")
    void equals_differentIds() {
        Student student1 = createStudent();
        Student student2 = createStudent();

        assertFalse(student1.equals(student2));
    }

    @Test
    @DisplayName("equals: another type")
    void equals_otherType() {
        Student student = createStudent();

        assertFalse(student.equals("Yi Wang"));
    }
}
