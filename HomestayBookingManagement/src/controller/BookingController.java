package controller;

import fileio.BookingFileHelper;
import java.util.ArrayList;
import model.Booking;

public class BookingController {

    private ArrayList<Booking> list;
    private BookingFileHelper helper;

    public BookingController() {

        helper = new BookingFileHelper();

        try {
            list = (ArrayList<Booking>) helper.read();
        } catch (Exception e) {
            System.out.println("Error loading booking file: " + e.getMessage());
            System.exit(1);
        }
    }


    public boolean addBooking(Booking b) {

        if(findBooking(b.getBookingID()) != null){
            return false;
        }

        list.add(b);

        return true;
    }


    public Booking findBooking(String id){

        for(Booking b : list){

            if(b.getBookingID().equalsIgnoreCase(id)){
                return b;
            }
        }

        return null;
    }


    public boolean removeBooking(String id){

        Booking b = findBooking(id);

        if(b == null){
            return false;
        }

        list.remove(b);

        return true;
    }


    public boolean updateBooking(Booking newBooking){

        Booking oldBooking =
                findBooking(newBooking.getBookingID());

        if(oldBooking == null){
            return false;
        }

        oldBooking.setFullName(
                newBooking.getFullName());

        oldBooking.setTourID(
                newBooking.getTourID());

        oldBooking.setBooking_date(
                newBooking.getBooking_date());

        oldBooking.setPhone(
                newBooking.getPhone());

        return true;
    }


    public ArrayList<Booking> getAll(){

        return list;
    }


    public boolean save(){

        try {

            helper.write(list);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

}