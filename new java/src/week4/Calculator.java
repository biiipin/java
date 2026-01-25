package week4;

import java.util.Scanner;

public class Calculator{
    public static void add (int a, int b){
        System.out.println("result = " + (a + b));
    }
    public static void subtract (int a, int b){
        System.out.println("result = " + (a - b));
    }
     public static void multiply (int a, int b){
        System.out.println("result = " + (a * b));
    }
     public static void division (int a, int b){
        System.out.println("result = " + (a / b));
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        boolean isEnd = false;
        while(isEnd == false){
            System.out.println("Choose an option");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option){
                case 1 -> {
                    System.out.println("Enter first number");
                    int a = sc.nextInt();
                    System.out.println("Enter second number");
                    int b= sc.nextInt();
                    add(a,b);
                }
                case 2 -> {
                    System.out.println("Enter first number");
                    int a = sc.nextInt();
                    System.out.println("Enter second number");
                    int b= sc.nextInt();
                    subtract(a,b);
                }
                case 3 -> {
                    System.out.println("Enter first number");
                    int a = sc.nextInt();
                    System.out.println("Enter second number");
                    int b= sc.nextInt();
                    multiply(a,b);
                }
                case 4 -> {
                    System.out.println("Enter first number");
                    int a = sc.nextInt();
                    System.out.println("Enter second number");
                    int b= sc.nextInt();
                    division(a,b);
                }
                case 5 -> {
                    System.out.println("Exiting....");
                    isEnd=true;
                }
                default -> System.out.println("invalid option");

            }
        }
        


    }
    
}