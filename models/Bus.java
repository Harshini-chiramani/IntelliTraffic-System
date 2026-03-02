package models;

public class Bus extends Vehicle {

    public Bus(String vehicleNumber) {
        super(vehicleNumber, "Bus", 4);
    }

    @Override
    public void vehicleInfo() {
        System.out.println("Bus | Number: " + getVehicleNumber());
    }
}