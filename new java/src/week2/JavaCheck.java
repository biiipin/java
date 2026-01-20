package week2;

import java.util.Scanner;

public class JavaCheck {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int inputVal= sc.nextInt();
        if (inputVal>0){
            System.out.println("The number is positive");}
        else if (inputVal<0){
            System.out.println("The number is Negative");
        }
        else{
            System.out.println("the number is Zero");
        }
    }
}
