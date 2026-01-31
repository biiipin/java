package week5.encapsulation.emoloyeeManagement;

public class Employee {
    private String name;
    private double salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary, String role) {
        if (role.equalsIgnoreCase("HR")) {
            this.salary = salary;
        }
            else{
                System.out.println("Not Authorized");
            }

        }
}

