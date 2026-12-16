import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Department d = new Department("computer science");
        Address a = new Address(100, "Sainte-Croix", "Interstellar-Mars", Province.QC, "H4L3X9");
        Student s1 = new Student("harman doroughty", Gender.FEMALE, a, d);
        Student s2 = new Student("harvey specter", Gender.MALE, a, d);
        Course c = new Course("programming 1", 3, d);

        c.addAssignment("quiz", 40);
        c.addAssignment("final", 60);
        s1.registerCourse(c);
        s2.registerCourse(c);
        c.generateScores();
        c.displayScores();
        System.out.println(Arrays.toString(c.calcStudentsAverage()));
    }
}