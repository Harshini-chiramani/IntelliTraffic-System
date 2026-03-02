package models;

public abstract class Vehicle {

    private String vehicleNumber;
    private String vehicleType;
    protected int weight;   // Used for density calculation

    public Vehicle(String vehicleNumber, String vehicleType, int weight) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.weight = weight;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getWeight() {
        return weight;
    }

    public abstract void vehicleInfo();
}