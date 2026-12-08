
public class GradeTracker {

    public static void main(String[] args) {

        Student s1 = new Student("Ali", "001", 85, 90, 80);
        Student s2 = new Student("Ahmed", "002", 75, 80, 70);
        Student s3 = new Student("Sara", "003", 90, 95, 85);

        System.out.println("Student Averages:");

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
