import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import util.Util;




import static org.junit.jupiter.api.Assertions.assertEquals;




class UtilTest {


    @Test
    @DisplayName("toTitleCase: one word")
    void toTitleCase_oneWord() {
        String input = "hello";
        String expResult = "Hello";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: two words")
    void toTitleCase_twoWords() {
        String input = "yi wang";
        String expResult = "Yi Wang";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: every word")
    void toTitleCase_everyWord() {
        String input = "computer science and math";
        String expResult = "Computer Science And Math";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }



    @Test
    @DisplayName("toTitleCase : Uppercase")
    void toTitleCase_uppercaseInput() {
        String input = "PROGRAMMING ONE";
        String expResult = "Programming One";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }


    @Test
    @DisplayName("toTitleCase: empty string")
    void toTitleCase_emptyString() {
        String input = "";
        String expResult = "";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: spaces before and after")
    void toTitleCase_spacesAround() {
        String input = "  ava harrington  ";
        String expResult = "Ava Harrington";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }
}
