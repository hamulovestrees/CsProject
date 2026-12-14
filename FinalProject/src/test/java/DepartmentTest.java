import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DepartmentTest {

    @Test
    @DisplayName("isDepartmentNameValid: letters and spaces are valid")
    void isDepartmentNameValid_lettersAndSpaces() {
        String input = "Computer Science";
        boolean expResult = true;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: a digit is not valid")
    void isDepartmentNameValid_digit() {
        String input = "Computer Science 2";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: a symbol is not valid")
    void isDepartmentNameValid_symbol() {
        String input = "Computer-Science";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: empty and null are not valid")
    void isDepartmentNameValid_emptyAndNull() {
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    @DisplayName("constructor: the id starts with D and has two digits")
    void constructor_idFormat() {
        Department department = new Department("Computer Science");

        assertTrue(department.getDepartmentId().startsWith("D"));
        assertEquals(3, department.getDepartmentId().length());
    }

    @Test
    @DisplayName("constructor: the name is stored in title case")
    void constructor_titleCaseName() {
        Department department = new Department("computer science");
        assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    @DisplayName("constructor: an invalid name creates an empty department")
    void constructor_invalidName() {
        Department department = new Department("Computer Science 2");

        assertNull(department.getDepartmentId());
        assertNull(department.getDepartmentName());
    }

    @Test
    @DisplayName("setter: an invalid name is not stored")
    void setDepartmentName_invalid() {
        Department department = new Department("Computer Science");
        department.setDepartmentName("Math 2");
        assertNull(department.getDepartmentName());
    }

    @Test
    @DisplayName("equals: same id")
    void equals_sameId() {
        Department department = new Department("Computer Science");

        assertTrue(department.equals(department));
    }

    @Test
    @DisplayName("equals: another type")
    void equals_otherType() {
        Department department = new Department("Computer Science");

        assertFalse(department.equals("Computer Science"));
    }
}
