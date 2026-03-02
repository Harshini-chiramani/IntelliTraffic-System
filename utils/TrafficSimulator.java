package utils;

import java.util.Random;

import models.*;
import junction.Junction;
import junction.Lane;
import control.SmartTrafficController;

public class TrafficSimulator {

    private Random random = new Random();

    public void simulateTraffic(Junction junction, int numberOfVehicles) {

        SmartTrafficController controller = SmartTrafficController.getInstance();

        for (int i = 0; i < numberOfVehicles; i++) {

            int type = random.nextInt(5);  // 0-4 vehicle types
            String vehicleNumber = "V" + random.nextInt(1000);

            Vehicle vehicle;

            switch (type) {
                case 0:
                    vehicle = new Car(vehicleNumber);
                    break;
                case 1:
                    vehicle = new Bike(vehicleNumber);
                    break;
                case 2:
                    vehicle = new Bus(vehicleNumber);
                    break;
                case 3:
                    vehicle = new Truck(vehicleNumber);
                    break;
                default:
                    vehicle = new EmergencyVehicle(vehicleNumber);
                    controller.incrementEmergencyCount();
            }

            // Choose random lane
            int laneIndex = random.nextInt(4);
            Lane selectedLane = junction.getLanes().get(laneIndex);

            selectedLane.addVehicle(vehicle);
            controller.incrementVehicleCount();
        }

        System.out.println("\nTraffic Simulation Completed for " + junction.getJunctionName());
    }
}