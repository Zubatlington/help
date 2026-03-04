package view;

import java.util.Scanner;

public class Menu {

    @SuppressWarnings("resource")
    public static int getChoice() {

        // reuse shared scanner from View to avoid resource leak
        Scanner sc = new Scanner(System.in);

        System.out.println("========= HOMESTAY BOOKING MANAGEMENT =========");

        System.out.println("1. Add a new Tour");
        System.out.println("2. Update a Tour by ID");
        System.out.println("3. List tours with departure date earlier than today");
        System.out.println("4. List total booking amount for future tours");
        System.out.println("5. Add a new Booking");
        System.out.println("6. Remove a Booking by ID");
        System.out.println("7. Update a Booking by ID");
        System.out.println("8. Search Bookings by full name");
        System.out.println("9. Statistics - total tourists per homestay");
        System.out.println("10. Quit program");

        System.out.print("Your choice: ");
        int choice = -1;
        try {
            choice = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException ex) {
            System.out.println("Please enter a valid number");
        }
        return choice;
    }

}