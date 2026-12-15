import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Assignment a = new Assignment("lab 1", 20);
        a.setScores(new ArrayList<>(Arrays.asList(80, 90, 100)));
        System.out.println(a);
        System.out.println(a.calcAssignmentAvg());
    }
}