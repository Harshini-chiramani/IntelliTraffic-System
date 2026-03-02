package junction;

import java.util.LinkedList;
import java.util.Queue;
import models.Vehicle;

public class Lane {

    private String direction;   // North, South, East, West
    private Queue<Vehicle> vehicles;

    public Lane(String direction) {
        this.direction = direction;
        vehicles = new LinkedList<>();
    }

    // Add vehicle to lane
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println(vehicle.getVehicleType() + " added to " + direction + " lane.");
    }

    // Remove vehicle (simulate movement)
    public void removeVehicle() {
        if (!vehicles.isEmpty()) {
            Vehicle v = vehicles.poll();
            System.out.println(v.getVehicleType() + " left " + direction + " lane.");
        } else {
            System.out.println(direction + " lane is empty.");
        }
    }

    // Calculate density using weight
    public int calculateLaneDensity() {
        int totalWeight = 0;
        for (Vehicle v : vehicles) {
            totalWeight += v.getWeight();
        }
        return totalWeight;
    }

    public String getDirection() {
        return direction;
    }

    public int getVehicleCount() {
        return vehicles.size();
    }

    public boolean hasEmergencyVehicle() {
        for (Vehicle v : vehicles) {
            if (v.getVehicleType().equals("Emergency")) {
                return true;
            }
        }
        return false;
    }
}