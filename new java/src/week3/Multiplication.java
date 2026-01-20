package week3;

import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            int ans= n * i;
            System.out.println( n + ("*") + i + "=" + ans);
        }
    }
}
