package com.aiims;



public class Main {
    public static void main(String[] args) {

        Doctorappointment hospital = new Doctorappointment();
        hospital.bookAppointment(1,1, "Shyam");
        hospital.bookAppointment(2,5, "Ram");
        hospital.bookAppointment(1,1, "Dev");
        System.out.println("All Appointments  " + hospital.getTotalBookings());
        hospital.getPatientName(1,1);
        hospital.getPatientName(1,2);
        hospital.checkSlotAvailability(1,2);
        hospital.cancelAppointment(2,5);
        System.out.println("Total Active Bookings: " + hospital.getActiveBookings());
        hospital.bookAppointment(2,6, "Ram");
        hospital.bookAppointment(3,5, "Ram");
        System.out.println("All Appointments  " + hospital.getTotalBookings());
        System.out.println("Total Active Bookings: " + hospital.getActiveBookings());

        Parking automobiles = new Parking();
        automobiles.parkAVehicle(1,1, "AP01AB1234");
        automobiles.parkAVehicle(1,2, "AP01AB4321");
        automobiles.parkAVehicle(1,7, "AP01AB3241");
        automobiles.removeAVehicle(1,1);
        automobiles.parkAVehicle(1,1, "AP01AB1234");
        automobiles.checkSlotAvailability(1,1);
        automobiles.checkSlotAvailability(2,5);
        automobiles.getVehicleNumber(1,7);
        automobiles.getVehicleNumber(2,4);
        System.out.println("Total vehicles parked : " + automobiles.getTotalVehiclesParked());
        automobiles.showAllOccupiedSlots();





    }
}
