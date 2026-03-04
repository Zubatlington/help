package view;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import controller.TourController;
import model.Booking;
import model.Homestay;
import model.Tour;
import tool.Validator;

public class View {

    private static Scanner sc = new Scanner(System.in);


  
    public static Booking inputBooking(TourController tourCtrl) {

        Booking b = new Booking();

        String id;
        do{
            System.out.print("Booking ID: ");
            id = sc.nextLine();
        }while(!Validator.validBookingID(id));
        b.setBookingID(id);

        String fullName;
        do{
            System.out.print("Full Name: ");
            fullName = sc.nextLine();
        }while(fullName.trim().isEmpty());
        b.setFullName(fullName);

        String tourID;
        Tour tour = null;
        do{
            System.out.print("Tour ID: ");
            tourID = sc.nextLine();
            if(Validator.validTourID(tourID)){
                tour = tourCtrl.findTour(tourID);
                if(tour == null){
                    System.out.println("Tour does not exist");
                }
            }
        }while(!Validator.validTourID(tourID) || tour == null);
        b.setTourID(tourID);

        // booking date must be before the departure date of the tour
        Date bookingDate = null;
        while(true){
            System.out.print("Booking Date (dd/MM/yyyy): ");
            String dateStr = sc.nextLine();
            if(!Validator.validDate(dateStr)){
                System.out.println("Invalid date format");
                continue;
            }
            try{
                bookingDate = Validator.parseDate(dateStr);
                if(!Validator.validBookingDate(bookingDate, tour.getDeparture_date())){
                    System.out.println("Booking date must be before tour departure date");
                    continue;
                }
                break;
            }catch(Exception ex){
                System.out.println("Date error");
            }
        }
        b.setBooking_date(bookingDate);

        String phone;
        do{
            System.out.print("Phone: ");
            phone = sc.nextLine();
        }while(!Validator.validPhone(phone));
        b.setPhone(phone);

        return b;
    }



    // ===== DISPLAY HOMESTAY =====

    public static void displayHomestay(
            ArrayList<Homestay> list){

        System.out.println("------ HOMESTAY LIST ------");

        for(Homestay h : list){

            System.out.println(
            h.getHomeID()+" | "+
            h.getHomeName()+" | "+
            h.getRoomNumber()+" | "+
            h.getAddress()+" | "+
            h.getMaximumCapacity());
        }
    }



    // ===== DISPLAY TOUR =====

    public static void displayTour(
            ArrayList<Tour> list){

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("------ TOUR LIST ------");

        for(Tour t : list){

            System.out.println(
            t.getTourID()+" | "+
            t.getTourName()+" | "+
            t.getTime()+" | "+
            t.getPrice()+" | "+
            t.getHomeID()+" | "+
            sdf.format(t.getDeparture_date())+" | "+
            sdf.format(t.getEnd_date())+" | "+
            t.getNumber_Tourist()+" | "+
            t.getBooking());
        }
    }



    // ===== DISPLAY BOOKING =====

    public static void displayBooking(
            ArrayList<Booking> list){

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("------ BOOKING LIST ------");

        for(Booking b : list){

            System.out.println(
            b.getBookingID()+" | "+
            b.getFullName()+" | "+
            b.getTourID()+" | "+
            sdf.format(b.getBooking_date())+" | "+
            b.getPhone());
        }
    }



    // ===== INPUT STRING =====

    public static String inputString(String msg){

        System.out.print(msg);

        return sc.nextLine();
    }


    // ===== INPUT ID =====

    public static String inputID(String msg){

        System.out.print(msg);

        return sc.nextLine();
    }

}