import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AssignmentTest {

    @Test
    @DisplayName("constructor: the name is stored in title case and the score list is empty")
    void constructor_fields() {
        Assignment assignment = new Assignment("final exam", 40);

        assertEquals("Final Exam", assignment.getAssignmentName());
        assertEquals(40, assignment.getWeight());
        assertTrue(assignment.getScores().isEmpty());
        assertTrue(assignment.getAssignmentId().startsWith("A"));
    }

    @Test
    @DisplayName("calcAssignmentAvg: null scores are ignored")
    void calcAssignmentAvg_ignoresNull() {
        Assignment assignment = new Assignment("Exam01", 50);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(90);

        assertEquals(85, assignment.calcAssignmentAvg());
    }

    @Test
    @DisplayName("calcAssignmentAvg: no score yet")
    void calcAssignmentAvg_noScore() {
        Assignment assignment = new Assignment("Exam01", 50);

        assertEquals(0, assignment.calcAssignmentAvg());
    }

    @Test
    @DisplayName("generateRandomScore: every score is filled and stays between 0 and 100")
    void generateRandomScore_range() {
        Assignment assignment = new Assignment("Exam01", 50);

        for (int i = 0; i < 100; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        assertEquals(100, assignment.getScores().size());

        for (Integer score : assignment.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0);
            assertTrue(score <= 100);
        }
    }

    @Test
    @DisplayName("generateRandomScore: the 90 to 100 band can give 100")
    void generateRandomScore_topScore() {
        boolean foundHundred = false;

        for (int round = 0; round < 200 && !foundHundred; round++) {
            Assignment assignment = new Assignment("Exam01", 50);

            for (int i = 0; i < 200; i++) {
                assignment.getScores().add(null);
            }

            assignment.generateRandomScore();

            for (Integer score : assignment.getScores()) {
                if (score == 100) {
                    foundHundred = true;
                }
            }
        }

        assertTrue(foundHundred);
    }

    @Test
    @DisplayName("toString: contains the id, the name and the weight")
    void toString_content() {
        Assignment assignment = new Assignment("Exam01", 50);
        String text = assignment.toString();

        assertTrue(text.contains("Exam01"));
        assertTrue(text.contains("50"));
        assertFalse(text.isEmpty());
    }

    @Test
    @DisplayName("setScores: replaces the list")
    void setScores_newList() {
        Assignment assignment = new Assignment("Exam01", 50);
        List<Integer> scores = new ArrayList<>();
        scores.add(70);
        scores.add(80);

        assignment.setScores(scores);

        assertEquals(2, assignment.getScores().size());
        assertEquals(75, assignment.calcAssignmentAvg());
    }
}
