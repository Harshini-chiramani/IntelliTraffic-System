package control;

import java.util.ArrayList;
import java.util.List;
import junction.Junction;

public class SmartTrafficController {

    // Singleton instance
    private static SmartTrafficController instance;

    private List<Junction> junctions;

    private int totalVehiclesProcessed = 0;
    private int emergencyEvents = 0;

    // Private constructor (important for Singleton)
    private SmartTrafficController() {
        junctions = new ArrayList<>();
    }

    // Global access point
    public static SmartTrafficController getInstance() {
        if (instance == null) {
            instance = new SmartTrafficController();
        }
        return instance;
    }

    public void addJunction(Junction junction) {
        junctions.add(junction);
    }

    public List<Junction> getJunctions() {
        return junctions;
    }

    public void processAllJunctions() {
        for (Junction junction : junctions) {
            junction.processSignal();
        }
    }

    public void incrementVehicleCount() {
        totalVehiclesProcessed++;
    }

    public void incrementEmergencyCount() {
        emergencyEvents++;
    }

    public int getTotalVehiclesProcessed() {
        return totalVehiclesProcessed;
    }

    public int getEmergencyEvents() {
        return emergencyEvents;
    }
}