/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nhatthien
 */
public class Homestay {

    private String homeID;
    private String homeName;
    private String roomNumber;
    private String address;
    private String maximumCapacity;

    public Homestay() {
    }

    public Homestay(String homeID, String homeName,
                    String roomNumber, String address,
                    String maximumCapacity) {

        this.homeID = homeID;
        this.homeName = homeName;
        this.roomNumber = roomNumber;
        this.address = address;
        this.maximumCapacity = maximumCapacity;
    }


    public String getHomeID() {
        return homeID;
    }

    public void setHomeID(String homeID) {
        this.homeID = homeID;
    }

    public String getHomeName() {
        return homeName;
    }

    public void setHomeName(String homeName) {
        this.homeName = homeName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMaximumCapacity() {
        return maximumCapacity;
    }

    public void setMaximumCapacity(String maximumCapacity) {
        this.maximumCapacity = maximumCapacity;
    }


    @Override
    public String toString() {
        // use hyphens as field separators; this prevents commas in the address
        // from breaking the simple split logic used by the file helper
        return homeID + "-" +
               homeName + "-" +
               roomNumber + "-" +
               address + "-" +
               maximumCapacity;
    }

}