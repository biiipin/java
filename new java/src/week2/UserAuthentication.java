package week2;

import java.util.Scanner;

public class UserAuthentication {
    public static void main(String[] args) {
        String validUsername="admin";
        String validPwd="admin@password";
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter username");
        String username=sc.nextLine();
        System.out.println("Enter password");
        String password=sc.nextLine();
        if(username.equals(validUsername) && password.equals(validPwd))
        {
            System.out.println("Login Successful");
        }
        else if(!username.equals(validUsername) && !password.equals(validPwd))
        {
            System.out.println("Invalid username and password");
        }
        else if(!username.equals(validUsername) && password.equals(validPwd)){
            System.out.println("Invalid Username");
        }
        else {
            System.out.println("Invalid Password");
        }
    }
}
