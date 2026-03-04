/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;
import java.text.SimpleDateFormat;


/**
 *
 * @author nhatthien
 */
public class Booking {
    private String bookingID;
    private String fullName;
    private String tourID;
    private Date booking_date;
    private String phone;

    public Booking() {
    }

    public Booking(String bookingID, String fullName, Date booking_date, String phone) {
        this.bookingID = bookingID;
        this.fullName = fullName;
        this.booking_date = booking_date;
        this.phone = phone;
    }
    
    

    public String getBookingID() {
        return bookingID;
    }

    public void setBookingID(String bookingID) {
        this.bookingID = bookingID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTourID() {
        return tourID;
    }

    public void setTourID(String tourID) {
        this.tourID = tourID;
    }

    public Date getBooking_date() {
        return booking_date;
    }

    public void setBooking_date(Date booking_date) {
        this.booking_date = booking_date;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
public String toString() {

    SimpleDateFormat sdf =
            new SimpleDateFormat("dd/MM/yyyy");

    return bookingID + "," +
           fullName + "," +
           tourID + "," +
           sdf.format(booking_date) + "," +
           phone;
}
    
    
}
