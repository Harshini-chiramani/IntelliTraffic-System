package models;

public class EmergencyVehicle extends Vehicle {

    public EmergencyVehicle(String vehicleNumber) {
        super(vehicleNumber, "Emergency", 10);
    }

    @Override
    public void vehicleInfo() {
        System.out.println("Emergency Vehicle | Number: " + getVehicleNumber());
    }
}