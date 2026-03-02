package analytics;

import java.io.FileWriter;
import java.io.IOException;

import control.SmartTrafficController;
import junction.Junction;

public class TrafficReport {

    public void generateReport() {

        SmartTrafficController controller = SmartTrafficController.getInstance();

        try {
            FileWriter writer = new FileWriter("TrafficReport.txt");

            writer.write("===== INTELLITRAFFIC SYSTEM REPORT =====\n\n");

            writer.write("Total Vehicles Processed: "
                    + controller.getTotalVehiclesProcessed() + "\n");

            writer.write("Emergency Events: "
                    + controller.getEmergencyEvents() + "\n\n");

            writer.write("Junction Details:\n");

            for (Junction junction : controller.getJunctions()) {
                writer.write("Junction: " + junction.getJunctionName() + "\n");
                writer.write("Total Density: "
                        + junction.calculateTotalDensity() + "\n\n");
            }

            writer.close();

            System.out.println("\nTraffic Report Generated Successfully!");
        } catch (IOException e) {
            System.out.println("Error generating report.");
        }
    }
}