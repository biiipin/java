package week2;

import java.util.Scanner;

public class OnlineShopping {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter purchase amount");
        int amount =sc.nextInt();
        if(amount>500){
            int discountamt= amount * 20/100;
            int totalamount= amount-discountamt;
            System.out.println("the total amount is" + totalamount);
        }
        else if(amount<=500 & amount>= 200) {
            int discountamt=amount * 10/100;
            int totalamount= amount-discountamt;
            System.out.println("the total amount is" + totalamount);
        }
        else if(amount<200){
            System.out.println("The total amount is" + amount);
        }
        else{
            System.out.println("invalid purchase amount");
        }
    }
}
