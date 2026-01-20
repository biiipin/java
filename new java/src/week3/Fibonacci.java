package week3;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of fibonacci series");
        int num= sc.nextInt();
        int firstNum=0;
        int secondNum=1;
        for(int i=1;i<=num;i++)
        {
            System.out.print(firstNum + " ");
            int nextNum=firstNum+secondNum;
            firstNum=secondNum;
            secondNum=nextNum;

        }

    }
}
