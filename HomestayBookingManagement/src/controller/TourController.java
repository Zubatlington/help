package controller;

import fileio.TourFileHelper;
import java.util.ArrayList;
import model.Tour;

public class TourController {

    private ArrayList<Tour> list;
    private TourFileHelper helper;

    public TourController() {

        helper = new TourFileHelper();

        try {

            list = (ArrayList<Tour>) helper.read();

        } catch (Exception e) {

            System.out.println("Error loading tours file: " + e.getMessage());
            System.exit(1);
        }
    }


    public boolean addTour(Tour t){

        if(findTour(t.getTourID()) != null){
            return false;
        }

        list.add(t);

        return true;
    }


    public Tour findTour(String id){

        for(Tour t : list){

            if(t.getTourID().equalsIgnoreCase(id)){
                return t;
            }
        }

        return null;
    }


    public boolean updateTour(Tour newTour){

        Tour oldTour =
                findTour(newTour.getTourID());

        if(oldTour == null){
            return false;
        }

        oldTour.setTourName(
                newTour.getTourName());

        oldTour.setTime(
                newTour.getTime());

        oldTour.setPrice(
                newTour.getPrice());

        oldTour.setHomeID(
                newTour.getHomeID());

        oldTour.setDeparture_date(
                newTour.getDeparture_date());

        oldTour.setEnd_date(
                newTour.getEnd_date());

        oldTour.setNumber_Tourist(
                newTour.getNumber_Tourist());

        oldTour.setBooking(
                newTour.getBooking());

        return true;
    }


    public boolean removeTour(String id){

        Tour t = findTour(id);

        if(t == null){
            return false;
        }

        list.remove(t);

        return true;
    }


    public ArrayList<Tour> getAll(){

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