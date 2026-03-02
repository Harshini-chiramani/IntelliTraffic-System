package models;

public class Truck extends Vehicle {

    public Truck(String vehicleNumber) {
        super(vehicleNumber, "Truck", 5);
    }

    @Override
    public void vehicleInfo() {
        System.out.println("Truck | Number: " + getVehicleNumber());
    }
}