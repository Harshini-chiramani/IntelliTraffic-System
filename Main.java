import java.util.Scanner;

import control.SmartTrafficController;
import junction.Junction;
import utils.TrafficSimulator;
import analytics.TrafficReport;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SmartTrafficController controller = SmartTrafficController.getInstance();
        TrafficSimulator simulator = new TrafficSimulator();
        TrafficReport report = new TrafficReport();

        // Create Junctions
        Junction j1 = new Junction("Junction-A");
        Junction j2 = new Junction("Junction-B");

        controller.addJunction(j1);
        controller.addJunction(j2);

        int choice;

        do {
            System.out.println("\n===== INTELLITRAFFIC SYSTEM =====");
            System.out.println("1. Simulate Traffic at Junction-A");
            System.out.println("2. Simulate Traffic at Junction-B");
            System.out.println("3. Process All Signals");
            System.out.println("4. Generate Traffic Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter number of vehicles to simulate: ");
                    int n1 = sc.nextInt();
                    simulator.simulateTraffic(j1, n1);
                    break;

                case 2:
                    System.out.print("Enter number of vehicles to simulate: ");
                    int n2 = sc.nextInt();
                    simulator.simulateTraffic(j2, n2);
                    break;

                case 3:
                    controller.processAllJunctions();
                    break;

                case 4:
                    report.generateReport();
                    break;

                case 5:
                    System.out.println("Exiting IntelliTraffic System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}