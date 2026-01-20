package week3;

import java.util.Scanner;

public class AtmWithdraw {
    public static void main(String[] args) {
        int balance = 5000;
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter Withdraw Amount");
//        int amount=sc.nextInt();
        while (balance > 0) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Withdraw Amount");
            int amount = sc.nextInt();
            if (amount <= 0 || amount > 5000){
                System.out.println("Invalid Amount");
            } else {
                int remaining = balance - amount;
                balance=remaining;
                System.out.println(balance);
            }
        }
    }
}

