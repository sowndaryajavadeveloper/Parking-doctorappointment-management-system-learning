package com.aiims;

import java.util.HashMap;

public class Doctorappointment {
        public int DOCTORS = 5;
        public int SLOTS_PER_DAY = 10;
        public boolean [][] slotStatus = new boolean[DOCTORS][SLOTS_PER_DAY];
        public HashMap<String, String> bookings = new HashMap<>();
        public int totalBookings = 0;


    public void bookAppointment(int doctor, int slot, String patientName){
        if (slotStatus[doctor][slot] == false){
            slotStatus[doctor][slot] = true;
            bookings.put(doctor + "-" + slot, patientName);
            System.out.println("Appointment successfully booked.");
            System.out.println(" Doctor " + doctor+ " Slot " + slot + "--> " + patientName);
            totalBookings++;
        } else{
            System.out.println("Slot is already booked.");
        }

    }

   public int getTotalBookings(){
        return totalBookings;
    }

    public void getPatientName(int doctor, int slot){
        String patientName = bookings.get(doctor + "-" + slot);
        if(patientName != null){
            System.out.println("Name of the Patient has been booked for Doctor " +doctor+ " and Slot " +slot+ " is " + patientName);

        }else{
            System.out.println("No patient is booked for Doctor " +doctor+ " and Slot " + slot);
        }

    }

    public void checkSlotAvailability(int doctor, int slot){
        if (slotStatus[doctor][slot]== true){
            System.out.println("slot is already booked");
        }else{
            System.out.println("Slot is available");
        }

    }

    public void cancelAppointment(int doctor, int slot){
        bookings.remove(doctor + "-" + slot);
        slotStatus[doctor][slot] = false;
        System.out.println("Appointment cancelled successfully");


    }

    public int getActiveBookings(){
        return bookings.size();
    }

}
