package week2;

import java.util.Scanner;

public class CurrencyConverter {
        public static void  main(String[] args)
        {
            Scanner sc= new Scanner(System.in);
            System.out.println("Enter the amount in USD");
            int usd= sc.nextInt();
            int rupee= usd * 83;
            System.out.println("The amount in INR is "+ rupee);
        }

}
