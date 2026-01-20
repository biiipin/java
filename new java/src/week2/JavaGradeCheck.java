package week2;

import java.util.Scanner;

public class JavaGradeCheck {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter student's score");
        int valScore=sc.nextInt();
        if(valScore<=100 && valScore>=90){
            System.out.println("Grade A");
        } else if (valScore<=89 && valScore>=80) {
            System.out.println("Grade B");
        }
        else if (valScore<=79 && valScore>=70) {
            System.out.println("Grade C");
        }
        else if (valScore<=69 && valScore>=60) {
            System.out.println("Grade D");
        }
        else if(valScore<=59) {
            System.out.println("Grade F");
        }
        else{
            System.out.println("Invalid Score");
        }
    }
}
