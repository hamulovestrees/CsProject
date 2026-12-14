public class Main {


    public static void main(String[] args) {
        Department computerScience = new Department("computer science");

        Address address1 = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");
        Address address2 = new Address(250, "Cote-Vertu", "Saint-Laurent", Province.QC, "H4N1E9");
        Address address3 = new Address(75, "Du College", "Saint-Laurent", Province.QC, "H4M1A1");

        Student student1 = new Student("ethan collins", Gender.MALE, address1, computerScience);
        Student student2 = new Student("lucas bennett", Gender.MALE, address2, computerScience);
        Student student3 = new Student("ava harrington", Gender.FEMALE, address3, computerScience);

        Course course = new Course("programming 1", 3, computerScience);


        course.addAssignment("Assignment01", 20);
        course.addAssignment("Assignment02", 20);
        course.addAssignment("Assignment03", 20);
        course.addAssignment("Exam01", 20);
        course.addAssignment("Exam02", 20);

        student1.registerCourse(course);
        student2.registerCourse(course);
        student3.registerCourse(course);

        course.generateScores();
        course.displayScores();

       System.out.println();
        System.out.println(course);
        System.out.println();
        System.out.println(student1);
    }
}
