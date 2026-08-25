package com.aiims;


import java.util.HashMap;

public class Parking {
    public int FLOORS = 5;
    public int SLOTS_PER_FLOOR = 10;
    public boolean[][] slotStatus = new boolean[FLOORS][SLOTS_PER_FLOOR];
    public HashMap<String, String> parkings = new HashMap<>();


    public void parkAVehicle(int floor, int slot, String vehicleNumber) {
        if (slotStatus[floor][slot] == false) {
            slotStatus[floor][slot] = true;
            parkings.put(floor + "-" + slot, vehicleNumber);
            System.out.println("Vehicle " + vehicleNumber + " successfully parked at Floor " + floor + ", Slot " + slot);
        } else {
            System.out.println("Slot is already occupied");
        }

    }

    public void removeAVehicle(int floor, int slot) {
        parkings.remove(floor + "-" + slot);
        slotStatus[floor][slot] = false;
        System.out.println("Vehicle successfully removed.");
    }

    public void checkSlotAvailability(int floor, int slot) {
        if (slotStatus[floor][slot] == true) {
            System.out.println("Parking slot is occupied");
        } else {
            System.out.println("Parking slot is available");
        }
    }

    public void getVehicleNumber(int floor, int slot) {
        String vehicleNumber = parkings.get(floor + "-" + slot);
        if (vehicleNumber != null) {
            System.out.println("Vehicle at Floor " + floor + " , Slot " + slot + " : " + vehicleNumber);
        } else {
            System.out.println("No vehicle is parked at " + floor + " , Slot " + slot);
        }
    }

    public int getTotalVehiclesParked() {
        return parkings.size();
    }

    public void showAllOccupiedSlots() {
        for (int floor = 0; floor < FLOORS; floor++) {//9
            for (int slot = 0; slot < SLOTS_PER_FLOOR; slot++) {//3 -> 9D
                String status = slotStatus[floor][slot] ? "(Parked)" : "(No Vehicle)";
                System.out.println("Floor " + floor + " , Slot " + slot + "--> " + status);
            }
        }

    }
}
