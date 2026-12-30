package laundry;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class StatisticsManager {

    // GUI reference
    private LaundryGUI gui;

    // Total number of customers who completed the laundry process
    private final AtomicInteger totalCustomersServed =
            new AtomicInteger(0);

    // Total time spent by all completed customers
    private final AtomicLong totalCustomerTime =
            new AtomicLong(0);

    // Current number of customers using washing machines
    private final AtomicInteger currentWashers =
            new AtomicInteger(0);

    // Maximum number of washing machines used at the same time
    private final AtomicInteger maxConcurrentWashers =
            new AtomicInteger(0);

    // Current number of customers using dryers
    private final AtomicInteger currentDryers =
            new AtomicInteger(0);

    // Maximum number of dryers used at the same time
    private final AtomicInteger maxConcurrentDryers =
            new AtomicInteger(0);

    // Current number of customers using payment kiosks
    private final AtomicInteger currentPaymentKiosks =
            new AtomicInteger(0);

    // Number of customers waiting for payment
    private final AtomicInteger paymentQueue =
            new AtomicInteger(0);


    // Connect the GUI to the statistics manager
    public void setGUI(LaundryGUI gui) {
        this.gui = gui;
    }


    // Record completed customer
    public void recordCustomer(long customerTime) {

        int served =
                totalCustomersServed.incrementAndGet();

        totalCustomerTime.addAndGet(customerTime);

        if (gui != null) {
            gui.updateCustomers(served);

            gui.updateStatus(
                    "Customer " + served +
                            " completed the laundry process."
            );
        }
    }


    // Called when a customer starts using a washing machine
    public void washerStarted() {

        int current =
                currentWashers.incrementAndGet();

        maxConcurrentWashers.updateAndGet(
                max -> Math.max(max, current)
        );

        if (gui != null) {
            gui.updateWashers(current);

            gui.updateStatus(
                    "A washing machine is being used."
            );
        }
    }


    // Called when a customer finishes using a washing machine
    public void washerFinished() {

        int current =
                currentWashers.decrementAndGet();

        if (gui != null) {
            gui.updateWashers(current);
        }
    }


    // Called when a customer starts using a dryer
    public void dryerStarted() {

        int current =
                currentDryers.incrementAndGet();

        maxConcurrentDryers.updateAndGet(
                max -> Math.max(max, current)
        );

        if (gui != null) {
            gui.updateDryers(current);

            gui.updateStatus(
                    "A dryer is being used."
            );
        }
    }


    // Called when a customer finishes using a dryer
    public void dryerFinished() {

        int current =
                currentDryers.decrementAndGet();

        if (gui != null) {
            gui.updateDryers(current);
        }
    }


    // Called when a customer starts waiting for a payment kiosk
    public void paymentQueueStarted() {

        int current =
                paymentQueue.incrementAndGet();

        if (gui != null) {
            gui.updatePaymentQueue(current);

            gui.updateStatus(
                    "Customer waiting for a payment kiosk."
            );
        }
    }


    // Called when a customer gets a payment kiosk
    public void paymentQueueFinished() {

        int current =
                paymentQueue.decrementAndGet();

        if (gui != null) {
            gui.updatePaymentQueue(current);
        }
    }


    // Called when a customer starts using a payment kiosk
    public void paymentKioskStarted() {

        int current =
                currentPaymentKiosks.incrementAndGet();

        if (gui != null) {
            gui.updatePaymentKiosks(current);

            gui.updateStatus(
                    "A payment kiosk is being used."
            );
        }
    }


    // Called when a customer finishes using a payment kiosk
    public void paymentKioskFinished() {

        int current =
                currentPaymentKiosks.decrementAndGet();

        if (gui != null) {
            gui.updatePaymentKiosks(current);
        }
    }


    public int getTotalCustomersServed() {
        return totalCustomersServed.get();
    }


    public double getAverageCustomerTime() {

        int customers =
                totalCustomersServed.get();

        if (customers == 0) {
            return 0;
        }

        return (double) totalCustomerTime.get()
                / customers
                / 1000.0;
    }


    public int getMaxConcurrentWashers() {
        return maxConcurrentWashers.get();
    }


    public int getMaxConcurrentDryers() {
        return maxConcurrentDryers.get();
    }


    // Print final statistics
    public void printStatistics() {

        System.out.println(
                "\nSIMULATION COMPLETE"
        );

        System.out.println(
                "Total customers served: " +
                        getTotalCustomersServed()
        );

        System.out.printf(
                "Average customer time: %.2f seconds\n",
                getAverageCustomerTime()
        );

        System.out.println(
                "Maximum washers used simultaneously: " +
                        getMaxConcurrentWashers()
        );

        System.out.println(
                "Maximum dryers used simultaneously: " +
                        getMaxConcurrentDryers()
        );
    }
}