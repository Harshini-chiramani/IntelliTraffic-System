package models;

public class Bike extends Vehicle {

    public Bike(String vehicleNumber) {
        super(vehicleNumber, "Bike", 1);
    }

    @Override
    public void vehicleInfo() {
        System.out.println("Bike | Number: " + getVehicleNumber());
    }
}