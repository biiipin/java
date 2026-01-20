package week4;


import java.util.Scanner;

public class Reservation {

    public static void checkAvailability(String inputDate) {
        String[] reservationDates = {"2025-01-21", "2025-01-23", "2025-01-24", "2025-01-29"};
        String[] booked = {"2025-01-21", "2025-01-22"};

        boolean isBooked = false;
        boolean isReserved = false;

        // Check booked dates
        for (String bookedDate : booked) {
            if (bookedDate.equals(inputDate)) {
                isBooked = true;
                break;
            }
        }

        // Check reserved dates
        for (String date : reservationDates) {
            if (date.equals(inputDate)) {
                isReserved = true;
                break;
            }
        }

        // Final decision
        if (isBooked) {
            System.out.println("Already booked");
        } else if (isReserved) {
            System.out.println("Reserved by other");
        } else {
            System.out.println("You can reserve on " + inputDate);
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the date you want to reserve:");
        String inputDate = sc.nextLine();
        checkAvailability(inputDate);
    }
}

