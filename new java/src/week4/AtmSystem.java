package week4;

import java.util.Scanner;

public class AtmSystem {
    static int balance=5000;
    public static void withdrawAmount(int amount){
        if (amount > balance){
            System.out.println("insufficient balance");
        } else if (amount<=0) {
            System.out.println("invalid amount");
        }
        else {
            int remainingBalance= balance-amount;
            balance= remainingBalance;
            System.out.println("withdrew amount " + amount);
            System.out.println("Remainning Amount " + remainingBalance);
        }

    }
    public static void depositAmount(int amount){
        if (amount<= 0){
            System.out.println(" Invalid amount");
        } else{
            balance +=amount;
            System.out.println("Deposited amount " + amount);
        }

    }
    public static void checkBalance(){
        System.out.println("Total amount " + balance);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isEnd = false;
        while (!isEnd) {
            System.out.println("choose an option");
            System.out.println("1. withdraw");
            System.out.println("2. deposit");
            System.out.println("3. check balance");
            System.out.println("4. exit");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("enter withdraw amount");
                    int amount = sc.nextInt();
                    withdrawAmount(amount);
                    break;
                case 2:
                    System.out.println("enter deposit amount");
                    int amt = sc.nextInt();
                    depositAmount(amt);
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("exiting.....");
                    isEnd=true;
                    break;
                default:
                    System.out.println("invalid option");
            }
        }
    }


}
