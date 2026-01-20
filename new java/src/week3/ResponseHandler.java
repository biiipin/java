package week3;

import java.util.Scanner;

public class ResponseHandler {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter HTTPS status code");
        int statusCode =sc.nextInt();
        switch (statusCode){
            case 200-> System.out.println("OK");
            case 400 -> System.out.println("Not Found");
            case 500-> System.out.println("Internal Server Error");
           default -> System.out.println("Unknown Status");
     }
    }
}
