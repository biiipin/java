package week3;

import java.util.Scanner;

public class PasswordAuthentication {
    public static void main(String[] args) {
        //String username = "admin";
        String password = "password";
        int count = 0;
        while (count < 3){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter password");
            String pass=sc.nextLine();
            if (pass.equals(password)){
                System.out.println("access granted");
                break;
            } else{
                count++;
                System.out.println("wrong password");
            }
        }
        if (count==3)
            System.out.println("Locked out");
    }
}