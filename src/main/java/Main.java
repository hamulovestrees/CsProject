public class Main {
    public static void main(String[] args) {
        Department d = new Department("computer scence");
        System.out.println(d);
        System.out.println(Department.isDepartmentNameValid("math 201"));
        System.out.println(new Department("cs 101"));
    }
}