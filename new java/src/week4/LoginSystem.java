package week4;

import java.util.Scanner;

public class LoginSystem {
    public static void validateUser(String userName, String password){
        String user= "admin";
        String pass= "admin123";
        if(userName.equals(user) && password.equals(pass)) {
            System.out.println("login successful");
        }
        else{
                System.out.println("login Failed");

            }

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter username");
        String userName= sc.nextLine();
        System.out.println("Enter password");
        String password= sc.nextLine();
        validateUser(userName, password);

    }
}
