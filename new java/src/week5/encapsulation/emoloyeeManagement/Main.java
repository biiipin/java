package week5.encapsulation.emoloyeeManagement;

public class Main {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setName("Bipin");
        e.setSalary(500000, "hr");
        System.out.println("Name :" + e.getName());
        System.out.println("salary :" + e.getSalary());
    }
}