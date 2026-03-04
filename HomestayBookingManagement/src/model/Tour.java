package model;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author nhatthien
 */
public class Tour {

    private String tourID;
    private String tourName;
    private String time;
    private String price;
    private String homeID;
    private Date departure_date;
    private Date end_date;
    private String number_Tourist;
    private String booking;

    public Tour() {
    }

    public Tour(String tourID, String tourName,
                String time, String price,
                String homeID,
                Date departure_date,
                Date end_date,
                String number_Tourist,
                String booking) {

        this.tourID = tourID;
        this.tourName = tourName;
        this.time = time;
        this.price = price;
        this.homeID = homeID;
        this.departure_date = departure_date;
        this.end_date = end_date;
        this.number_Tourist = number_Tourist;
        this.booking = booking;
    }


    public String getTourID() {
        return tourID;
    }

    public void setTourID(String tourID) {
        this.tourID = tourID;
    }

    public String getTourName() {
        return tourName;
    }

    public void setTourName(String tourName) {
        this.tourName = tourName;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getHomeID() {
        return homeID;
    }

    public void setHomeID(String homeID) {
        this.homeID = homeID;
    }

    public Date getDeparture_date() {
        return departure_date;
    }

    public void setDeparture_date(Date departure_date) {
        this.departure_date = departure_date;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }

    public String getNumber_Tourist() {
        return number_Tourist;
    }

    public void setNumber_Tourist(String number_Tourist) {
        this.number_Tourist = number_Tourist;
    }

    public String getBooking() {
        return booking;
    }

    public void setBooking(String booking) {
        this.booking = booking;
    }


    @Override
    public String toString() {

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        return tourID + "," +
               tourName + "," +
               time + "," +
               price + "," +
               homeID + "," +
               sdf.format(departure_date) + "," +
               sdf.format(end_date) + "," +
               number_Tourist + "," +
               booking;
    }

}
    
    
    
 

