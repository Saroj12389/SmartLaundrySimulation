package laundry;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        System.out.println("SMART LAUNDRY SIMULATION");

        // Create statistics manager
        StatisticsManager statisticsManager =
                new StatisticsManager();

        // Create GUIg
        LaundryGUI gui = new LaundryGUI();

        // Connect GUI with statistics manager
        statisticsManager.setGUI(gui);

        // Create resource managers
        WashingMachineManager washingMachineManager =
                new WashingMachineManager(statisticsManager);

        DryerManager dryerManager =
                new DryerManager(statisticsManager);

        PaymentKioskManager paymentKioskManager =
                new PaymentKioskManager(statisticsManager);

        Random random = new Random();

        List<Customer> customers =
                new ArrayList<>();


        // Create and start 50 customer threads
        for (int i = 1; i <= 50; i++) {

            Customer customer =
                    new Customer(
                            i,
                            washingMachineManager,
                            dryerManager,
                            paymentKioskManager,
                            statisticsManager
                    );

            customers.add(customer);

            // Start customer thread
            customer.start();

            // Random arrival time: 0-3 seconds
            int arrivalDelay =
                    random.nextInt(3001);

            try {

                Thread.sleep(arrivalDelay);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        "Customer arrival was interrupted."
                );

                break;
            }
        }


        System.out.println(
                "All 50 customer threads have been started."
        );


        // Wait for all customers to finish
        for (Customer customer : customers) {

            try {

                customer.join();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        "Main thread was interrupted while waiting."
                );

                break;
            }
        }


        // Print final statistics
        statisticsManager.printStatistics();


        // Update GUI when simulation is complete
        gui.updateStatus(
                "Simulation completed."
        );

        System.out.println(
                "All customers have finished."
        );
        // Run bonus congested payment scenario
        CongestedPaymentScenario.runScenario();
    }
}