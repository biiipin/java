package week5.studentmanagement;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("bipin", 21, "A", 50.23);
        s1.details();
        Student s2 = new Student("diwas", 22, "B", 10.3);
        s2.details();
        Student s3 = new Student("manish", 23, "C", 20.2);
        s3.details();
    }
}
