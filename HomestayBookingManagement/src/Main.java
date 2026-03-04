    import controller.BookingController;
import controller.HomestayController;
import controller.TourController;
import java.util.*;
import model.Booking;
import model.Tour;
import model.Homestay;
import view.Menu;
import view.View;
import tool.Validator;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static BookingController bookingController;
    private static HomestayController homestayController;
    private static TourController tourController;
    private static boolean dataChanged = false;

    public static void main(String[] args) {
        // initialize controllers; terminate if any file cannot be read
        tourController = new TourController();
        homestayController = new HomestayController();
        bookingController = new BookingController();

        int choice;
        do {
            choice = Menu.getChoice();
            handleChoice(choice);
        } while (choice != 10);
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addNewTour();
                break;
            case 2:
                updateTourByID();
                break;
            case 3:
                listPastTours();
                break;
            case 4:
                listFutureBookingAmounts();
                break;
            case 5:
                addNewBooking();
                break;
            case 6:
                removeBookingByID();
                break;
            case 7:
                updateBookingByID();
                break;
            case 8:
                searchBookingsByName();
                break;
            case 9:
                statisticsTouristsPerHomestay();
                break;
            case 10:
                exitProgram();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }


    private static void addNewTour() {
        Tour t = new Tour();

        String id;
        do {
            System.out.print("Tour ID: ");
            id = sc.nextLine().trim();
            if (!Validator.validTourID(id)) {
                System.out.println("Invalid ID format");
                continue;
            }
            if (tourController.findTour(id) != null) {
                System.out.println("ID already exists");
                continue;
            }
            break;
        } while (true);
        t.setTourID(id);

        String name;
        do {
            System.out.print("Tour Name: ");
            name = sc.nextLine().trim();
        } while (name.isEmpty());
        t.setTourName(name);

        String time;
        do {
            System.out.print("Time: ");
            time = sc.nextLine().trim();
        } while (time.isEmpty());
        t.setTime(time);

        String price;
        do {
            System.out.print("Price: ");
            price = sc.nextLine().trim();
        } while (!Validator.validPositiveNumber(price));
        t.setPrice(price);

        String homeID;
        do {
            System.out.print("Home ID: ");
            homeID = sc.nextLine().trim();
            if (!Validator.validHomeID(homeID)) {
                System.out.println("Invalid home ID format");
                continue;
            }
            if (homestayController.findHomestay(homeID) == null) {
                System.out.println("Home ID does not exist");
                continue;
            }
            break;
        } while (true);
        t.setHomeID(homeID);

        Date depDate;
        while (true) {
            System.out.print("Departure date (dd/MM/yyyy): ");
            String s = sc.nextLine().trim();
            if (!Validator.validDate(s)) {
                System.out.println("Invalid date format");
                continue;
            }
            try {
                depDate = Validator.parseDate(s);
                break;
            } catch (Exception ex) {
                System.out.println("Date parse error");
            }
        }
        t.setDeparture_date(depDate);

        Date endDate;
        while (true) {
            System.out.print("End date (dd/MM/yyyy): ");
            String s = sc.nextLine().trim();
            if (!Validator.validDate(s)) {
                System.out.println("Invalid date format");
                continue;
            }
            try {
                endDate = Validator.parseDate(s);
                if (!Validator.validTourDate(depDate, endDate)) {
                    System.out.println("End date must be on or after departure date");
                    continue;
                }
                break;
            } catch (Exception ex) {
                System.out.println("Date parse error");
            }
        }
        t.setEnd_date(endDate);

        String numTourist;
        while (true) {
            System.out.print("Number of tourists: ");
            numTourist = sc.nextLine().trim();
            if (!Validator.validPositiveNumber(numTourist)) {
                System.out.println("Must be a positive integer");
                continue;
            }
            int num = Integer.parseInt(numTourist);
            int capacity = Integer.parseInt(homestayController.findHomestay(homeID).getMaximumCapacity());
            if (num > capacity) {
                System.out.println("Number exceeds homestay capacity");
                continue;
            }
            break;
        }
        t.setNumber_Tourist(numTourist);

        t.setBooking("false");

        if (hasOverlap(t, null)) {
            System.out.println("Tour dates overlap with existing tour for the same homestay");
            return;
        }

        if (tourController.addTour(t)) {
            System.out.println("Tour added successfully");
            dataChanged = true;
        } else {
            System.out.println("Failed to add tour");
        }
    }

    private static void updateTourByID() {
        System.out.print("Tour ID to update: ");
        String id = sc.nextLine().trim();
        Tour old = tourController.findTour(id);
        if (old == null) {
            System.out.println("This tour does not exist!");
            return;
        }

        Tour copy = new Tour(
                old.getTourID(),
                old.getTourName(),
                old.getTime(),
                old.getPrice(),
                old.getHomeID(),
                old.getDeparture_date(),
                old.getEnd_date(),
                old.getNumber_Tourist(),
                old.getBooking()
        );

        System.out.print("New name (empty to keep) : ");
        String v = sc.nextLine().trim();
        if (!v.isEmpty()) copy.setTourName(v);

        System.out.print("New time (empty to keep) : ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) copy.setTime(v);

        System.out.print("New price (empty to keep) : ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validPositiveNumber(v))
                copy.setPrice(v);
            else
                System.out.println("Invalid price input, keeping old value");
        }

        System.out.print("New home ID (empty to keep) : ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validHomeID(v) && homestayController.findHomestay(v) != null) {
                copy.setHomeID(v);
            } else {
                System.out.println("Invalid or unknown home ID, keeping old value");
            }
        }

        System.out.print("New departure date (dd/MM/yyyy) (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validDate(v)) {
                try {
                    Date d = Validator.parseDate(v);
                    copy.setDeparture_date(d);
                } catch (Exception e) {
                    System.out.println("Date parse error, keeping old value");
                }
            } else {
                System.out.println("Invalid date format, keeping old value");
            }
        }

       
        System.out.print("New end date (dd/MM/yyyy) (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validDate(v)) {
                try {
                    Date d = Validator.parseDate(v);
                    copy.setEnd_date(d);
                } catch (Exception e) {
                    System.out.println("Date parse error, keeping old value");
                }
            } else {
                System.out.println("Invalid date format, keeping old value");
            }
        }


        System.out.print("New number of tourists (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validPositiveNumber(v)) {
                int num = Integer.parseInt(v);
                int capacity = Integer.parseInt(homestayController.findHomestay(copy.getHomeID()).getMaximumCapacity());
                if (num <= capacity) {
                    copy.setNumber_Tourist(v);
                } else {
                    System.out.println("New number exceeds homestay capacity, keeping old value");
                }
            } else {
                System.out.println("Invalid number input, keeping old value");
            }
        }

        System.out.print("New booking flag (true/false) (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (v.equalsIgnoreCase("true") || v.equalsIgnoreCase("false")) {
                copy.setBooking(v.toLowerCase());
            } else {
                System.out.println("Invalid booking flag, keeping old value");
            }
        }

        if (!Validator.validTourID(copy.getTourID())
                || copy.getTourName().isEmpty()
                || copy.getTime().isEmpty()
                || !Validator.validPositiveNumber(copy.getPrice())
                || !Validator.validHomeID(copy.getHomeID())
                || homestayController.findHomestay(copy.getHomeID()) == null
                || copy.getDeparture_date() == null
                || copy.getEnd_date() == null
                || !Validator.validTourDate(copy.getDeparture_date(), copy.getEnd_date())
                || !Validator.validPositiveNumber(copy.getNumber_Tourist())
                || Integer.parseInt(copy.getNumber_Tourist()) > Integer.parseInt(homestayController.findHomestay(copy.getHomeID()).getMaximumCapacity())
                || hasOverlap(copy, old)) {
            System.out.println("Updated tour violates constraints or overlaps");
            return;
        }

        if (tourController.updateTour(copy)) {
            System.out.println("Tour updated successfully");
            dataChanged = true;
        } else {
            System.out.println("Failed to update tour");
        }
    }

    private static boolean hasOverlap(Tour candidate, Tour ignore) {
        for (Tour other : tourController.getAll()) {
            if (ignore != null && other.getTourID().equalsIgnoreCase(ignore.getTourID()))
                continue;
            if (!other.getHomeID().equalsIgnoreCase(candidate.getHomeID()))
                continue;
            Date a1 = other.getDeparture_date();
            Date a2 = other.getEnd_date();
            Date b1 = candidate.getDeparture_date();
            Date b2 = candidate.getEnd_date();
            if ((b1.compareTo(a1) >= 0 && b1.compareTo(a2) <= 0)
                    || (b2.compareTo(a1) >= 0 && b2.compareTo(a2) <= 0)
                    || (a1.compareTo(b1) >= 0 && a1.compareTo(b2) <= 0)
                    || (a2.compareTo(b1) >= 0 && a2.compareTo(b2) <= 0)) {
                return true;
            }
        }
        return false;
    }

    private static void listPastTours() {
        Date today = new Date();
        ArrayList<Tour> past = new ArrayList<>();
        for (Tour t : tourController.getAll()) {
            if (t.getDeparture_date().before(today)) {
                past.add(t);
            }
        }
        View.displayTour(past);
    }

    private static void listFutureBookingAmounts() {
        Date today = new Date();
        List<Tour> future = new ArrayList<>();
        for (Tour t : tourController.getAll()) {
            if (t.getDeparture_date().after(today)) {
                future.add(t);
            }
        }
        // sort by total amount = price*number_Tourist desc
        future.sort((a, b) -> {
            int aAmt = Integer.parseInt(a.getPrice()) * Integer.parseInt(a.getNumber_Tourist());
            int bAmt = Integer.parseInt(b.getPrice()) * Integer.parseInt(b.getNumber_Tourist());
            return Integer.compare(bAmt, aAmt);
        });
        System.out.println("TourID | Name | TotalAmount");
        for (Tour t : future) {
            int amt = Integer.parseInt(t.getPrice()) * Integer.parseInt(t.getNumber_Tourist());
            System.out.println(t.getTourID() + " | " + t.getTourName() + " | " + amt);
        }
    }

   

    private static void addNewBooking() {
        Booking b = View.inputBooking(tourController);
        if (bookingController.findBooking(b.getBookingID()) != null) {
            System.out.println("Booking ID existed");
            return;
        }
        if (bookingController.addBooking(b)) {
            Tour t = tourController.findTour(b.getTourID());
            if (t != null) {
                t.setBooking("true");
            }
            System.out.println("Booking added");
            dataChanged = true;
        }
    }

    private static void removeBookingByID() {
        System.out.print("Booking ID to delete: ");
        String id = sc.nextLine().trim();
        Booking b = bookingController.findBooking(id);
        if (b == null) {
            System.out.println("This booking does not exist!");
            return;
        }
        if (bookingController.removeBooking(id)) {
            Tour t = tourController.findTour(b.getTourID());
            if (t != null) {
                t.setBooking("false");
            }
            System.out.println("Booking removed");
            dataChanged = true;
        }
    }

    private static void updateBookingByID() {
        System.out.print("Booking ID to update: ");
        String id = sc.nextLine().trim();
        Booking old = bookingController.findBooking(id);
        if (old == null) {
            System.out.println("This Booking does not exist!");
            return;
        }
        // we will build a copy so we can validate before applying
        Booking copy = new Booking();
        copy.setBookingID(old.getBookingID());
        copy.setFullName(old.getFullName());
        copy.setTourID(old.getTourID());
        copy.setBooking_date(old.getBooking_date());
        copy.setPhone(old.getPhone());

        System.out.print("New full name (empty to keep): ");
        String v = sc.nextLine().trim();
        if (!v.isEmpty()) copy.setFullName(v);

        System.out.print("New tour ID (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validTourID(v) && tourController.findTour(v) != null) {
                copy.setTourID(v);
            } else {
                System.out.println("Invalid or unknown tour ID, keeping old value");
            }
        }

        System.out.print("New booking date (dd/MM/yyyy) (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validDate(v)) {
                try {
                    Date d = Validator.parseDate(v);
                    Tour tour = tourController.findTour(copy.getTourID());
                    if (tour != null && Validator.validBookingDate(d, tour.getDeparture_date())) {
                        copy.setBooking_date(d);
                    } else {
                        System.out.println("Date must be before departure, keeping old");
                    }
                } catch (Exception e) {
                    System.out.println("Parse error, keeping old");
                }
            }
        }

        System.out.print("New phone (empty to keep): ");
        v = sc.nextLine().trim();
        if (!v.isEmpty()) {
            if (Validator.validPhone(v)) {
                copy.setPhone(v);
            } else {
                System.out.println("Invalid phone, keeping old value");
            }
        }

        if (bookingController.updateBooking(copy)) {
            // adjust booking flag if tour changed
            if (!old.getTourID().equalsIgnoreCase(copy.getTourID())) {
                Tour oldTour = tourController.findTour(old.getTourID());
                if (oldTour != null) oldTour.setBooking("false");
                Tour newTour = tourController.findTour(copy.getTourID());
                if (newTour != null) newTour.setBooking("true");
            }
            System.out.println("Booking updated");
            dataChanged = true;
        }
    }

    private static void searchBookingsByName() {
        System.out.print("Enter full or partial name: ");
        String query = sc.nextLine().toLowerCase();
        ArrayList<Booking> output = new ArrayList<>();
        for (Booking b : bookingController.getAll()) {
            if (b.getFullName().toLowerCase().contains(query)) {
                output.add(b);
            }
        }
        View.displayBooking(output);
    }

    private static void statisticsTouristsPerHomestay() {
        Map<String, Integer> map = new HashMap<>();
        for (Tour t : tourController.getAll()) {
            if ("true".equalsIgnoreCase(t.getBooking())) {
                String hid = t.getHomeID();
                int num = Integer.parseInt(t.getNumber_Tourist());
                map.put(hid, map.getOrDefault(hid, 0) + num);
            }
        }
        System.out.println("HomeName | Number_Tourist");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            Homestay h = homestayController.findHomestay(e.getKey());
            String name = h == null ? e.getKey() : h.getHomeName();
            System.out.println(name + " | " + e.getValue());
        }
    }

    private static void exitProgram() {
        if (dataChanged) {
            System.out.print("Data has changed, save before exit? (y/n): ");
            String ans = sc.nextLine().trim().toLowerCase();
            if (ans.startsWith("y")) {
                bookingController.save();
                tourController.save();
                homestayController.save();
                System.out.println("Data saved.");
            }
        }
        System.out.println("Goodbye");
    }
}
