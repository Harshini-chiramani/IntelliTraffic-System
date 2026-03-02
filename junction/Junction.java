package junction;

import java.util.ArrayList;
import java.util.List;

public class Junction {

    private String junctionName;
    private List<Lane> lanes;

    public Junction(String junctionName) {
        this.junctionName = junctionName;
        lanes = new ArrayList<>();

        // Create 4 default lanes
        lanes.add(new Lane("North"));
        lanes.add(new Lane("South"));
        lanes.add(new Lane("East"));
        lanes.add(new Lane("West"));
    }

    public String getJunctionName() {
        return junctionName;
    }

    public List<Lane> getLanes() {
        return lanes;
    }

    // Calculate total density of junction
    public int calculateTotalDensity() {
        int total = 0;
        for (Lane lane : lanes) {
            total += lane.calculateLaneDensity();
        }
        return total;
    }

    // Find most congested lane
    public Lane getMostCongestedLane() {
        Lane maxLane = lanes.get(0);
        for (Lane lane : lanes) {
            if (lane.calculateLaneDensity() > maxLane.calculateLaneDensity()) {
                maxLane = lane;
            }
        }
        return maxLane;
    }

    // Check if any lane has emergency vehicle
    public Lane checkEmergency() {
        for (Lane lane : lanes) {
            if (lane.hasEmergencyVehicle()) {
                return lane;
            }
        }
        return null;
    }

    // Smart signal processing
    public void processSignal() {

        System.out.println("\nProcessing signals at Junction: " + junctionName);

        Lane emergencyLane = checkEmergency();

        if (emergencyLane != null) {
            System.out.println("🚑 Emergency detected in " + emergencyLane.getDirection() + " lane.");
            System.out.println("Signal turned GREEN for " + emergencyLane.getDirection());
            return;
        }

        Lane busiestLane = getMostCongestedLane();
        int density = busiestLane.calculateLaneDensity();

        int greenTime = density * 5;   // Smart logic

        System.out.println("Most congested lane: " + busiestLane.getDirection());
        System.out.println("Green Signal Time: " + greenTime + " seconds");
    }
}