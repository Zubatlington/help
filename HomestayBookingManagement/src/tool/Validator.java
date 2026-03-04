/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author nhatthien
 */
public class Validator {
  
    private static final String BOOKING_ID_PATTERN = "^B\\d{5}$";
    private static final String TOUR_ID_PATTERN = "^T\\d{5}$";
    private static final String HOME_ID_PATTERN = "^HS\\d{4}$";
    private static final String NAME_PATTERN = "^.{1,50}$";
    private static final String PHONE_PATTERN = "^\\d{10}$";
    private static final String DATE_PATTERN = "^\\d{2}/\\d{2}/\\d{4}$";


    public static boolean validBookingID(String id) {
        return id != null && id.matches(BOOKING_ID_PATTERN);
    }

    public static boolean validName(String name) {
        return name != null && name.matches(NAME_PATTERN);
    }

    public static boolean validPhone(String phone) {
        return phone != null && phone.matches(PHONE_PATTERN);
    }



    public static boolean validTourID(String id) {
        return id != null && id.matches(TOUR_ID_PATTERN);
    }
    public static boolean validHomeID(String id) {
        return id != null && id.matches(HOME_ID_PATTERN);
    }
    
    public static boolean validPositiveNumber(String s) {
        try {
            int n = Integer.parseInt(s);
            return n > 0;
        } catch (Exception e) {
            return false;
        }
    }
        
    public static Date parseDate(String input) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        return sdf.parse(input);
    }
    
       public static boolean validDate(String input) {
        try {
            parseDate(input);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
       
        // booking_date < departure_date
   public static boolean validBookingDate(Date bookingDate,
                                       Date departureDate) {
    if (bookingDate == null || departureDate == null)
        return false;
    return bookingDate.before(departureDate);
}



    // end_date >= departure_date
   public static boolean validTourDate(Date departure,
                                    Date end) {
    if (departure == null || end == null)
        return false;
    return !end.before(departure);
}

public static boolean validDateFormat(String input) {
    return input != null && input.matches(DATE_PATTERN);
}


    public static boolean validFutureDate(String input) {
        try {
            Date eventDate = parseDate(input);
            Date today = new Date();
            return eventDate.after(today);
        } catch (Exception e) {
            return false;
        }
    }
}
