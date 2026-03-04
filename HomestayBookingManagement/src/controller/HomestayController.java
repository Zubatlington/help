package controller;

import fileio.HomestayFileHelper;
import java.util.ArrayList;
import model.Homestay;

public class HomestayController {

    private ArrayList<Homestay> list;
    private HomestayFileHelper helper;

    public HomestayController() {

        helper = new HomestayFileHelper();

        try {

            list = (ArrayList<Homestay>) helper.read();

        } catch (Exception e) {

            System.out.println("Error loading homestay file: " + e.getMessage());
            System.exit(1);
        }
    }

    public boolean addHomestay(Homestay h) {

        if (findHomestay(h.getHomeID()) != null) {
            return false;
        }

        list.add(h);

        return true;
    }

    public Homestay findHomestay(String id) {

        for (Homestay h : list) {

            if (h.getHomeID().equalsIgnoreCase(id)) {
                return h;
            }
        }

        return null;
    }

    public boolean updateHomestay(Homestay newHomestay) {

        Homestay oldHomestay
                = findHomestay(newHomestay.getHomeID());

        if (oldHomestay == null) {
            return false;
        }

        oldHomestay.setHomeName(
                newHomestay.getHomeName());

        oldHomestay.setRoomNumber(
                newHomestay.getRoomNumber());

        oldHomestay.setAddress(
                newHomestay.getAddress());

        oldHomestay.setMaximumCapacity(
                newHomestay.getMaximumCapacity());

        return true;
    }

    public boolean removeHomestay(String id) {

        Homestay h = findHomestay(id);

        if (h == null) {
            return false;
        }

        list.remove(h);

        return true;
    }

    public ArrayList<Homestay> getAll() {

        return list;
    }

    public boolean save() {

        try {

            helper.write(list);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

}
