package week5.studentmanagement;

public class Student {
    String name;
    int rollNumber;
    String grade;
    Double marks;

    public Student(String name, int rollNumber, String grade, Double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.marks = marks;
    }
    public void details(){
        System.out.println("name : " + name);
        System.out.println("roll number : " + rollNumber);
        System.out.println("grade : " + grade);
        System.out.println("marks : " + marks);
    }
}
