package models;

public class Car extends Vehicle {

    public Car(String vehicleNumber) {
        super(vehicleNumber, "Car", 2);
    }

    @Override
    public void vehicleInfo() {
        System.out.println("Car | Number: " + getVehicleNumber());
    }
}