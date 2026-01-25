package week4;

import java.util.Scanner;

public class EmployeeSalary {
    public static int monthlyWorkingHr= 230;
    public static int monthlySalary=50000;
    public static int bonusRate= 2000;
    public static void calculateSalary(int hoursWorked){
        double finalSalary= 0;
        if(hoursWorked> monthlyWorkingHr){
            double bonusAmount= calculateBonus(hoursWorked);
            finalSalary= monthlySalary + bonusAmount;
        }
        else if (hoursWorked< monthlyWorkingHr){
            double rate= monthlySalary / monthlyWorkingHr;
            int lessHR= monthlyWorkingHr - hoursWorked;
            double lessAmount= rate * lessHR;
            finalSalary= monthlySalary - lessAmount;
        }
        else{
            finalSalary= monthlySalary;
        }
        System.out.println("salary = " + finalSalary);

    }
    public static double calculateBonus(int hoursWorked){
        int extraHr= hoursWorked- monthlyWorkingHr;
        return extraHr * bonusRate;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the worked hours");
        int hoursWorked= sc.nextInt();
        calculateSalary(hoursWorked);

    }
}
