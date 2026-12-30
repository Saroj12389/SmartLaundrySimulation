package laundry;

public class Customer extends Thread {

    private final int customerId;
    private final WashingMachineManager washingMachineManager;
    private final DryerManager dryerManager;
    private final PaymentKioskManager paymentKioskManager;
    private final StatisticsManager statisticsManager;

    // Used to calculate how long this customer spent in the laundry
    private long startTime;
    private long endTime;

    public Customer(
            int customerId,
            WashingMachineManager washingMachineManager,
            DryerManager dryerManager,
            PaymentKioskManager paymentKioskManager,
            StatisticsManager statisticsManager) {

        this.customerId = customerId;
        this.washingMachineManager = washingMachineManager;
        this.dryerManager = dryerManager;
        this.paymentKioskManager = paymentKioskManager;
        this.statisticsManager = statisticsManager;
    }

    @Override
    public void run() {

        // Record the time when the customer arrives
        startTime = System.currentTimeMillis();

        System.out.println(
                "[Customer-" + customerId +
                        "] Arrived at the laundry."
        );

        // Stage 1: Washing
        washingMachineManager.useWashingMachine(customerId);

        // Stage 2: Drying
        dryerManager.useDryer(customerId);

        // Stage 3: Payment
        paymentKioskManager.makePayment(customerId);

        // Stage 4: Exit
        endTime = System.currentTimeMillis();

        System.out.println(
                "[Customer-" + customerId +
                        "] Exited the laundry."
        );

        // Calculate customer's total time
        long totalTime = endTime - startTime;

        System.out.println(
                "[Customer-" + customerId +
                        "] Total time in laundry: " +
                        (totalTime / 1000.0) +
                        " seconds."
        );

        // Record completed customer statistics
        statisticsManager.recordCustomer(totalTime);
    }

    // Returns the total time spent by this customer
    public long getTotalTime() {
        return endTime - startTime;
    }
}