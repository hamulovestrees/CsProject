import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;


    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.assignmentName = Util.toTitleCase(assignmentName);
        this.weight = weight;
        this.scores = new ArrayList<>();
    }


    public void setAssignmentName(String assignmentName) {
        this.assignmentName = Util.toTitleCase(assignmentName);
    }


    public void setScores(List<Integer> scores) {
        this.scores = scores;
    }


    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return sum / count;
    }


    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int draw = random.nextInt(0, 11);
            int score;

            if (draw == 0) {
                score = random.nextInt(0, 60);
            } else if (draw == 1 || draw == 2) {
                score = random.nextInt(60, 70);
            } else if (draw == 3 || draw == 4) {
                score = random.nextInt(70, 80);
            } else if (draw >= 5 && draw <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }


    @Override
    public String toString() {
        return assignmentId + " - " + assignmentName + " - weight: " + weight;
    }
}
