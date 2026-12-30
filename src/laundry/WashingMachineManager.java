package laundry;

import java.util.concurrent.Semaphore;

public class WashingMachineManager {

    private static final int TOTAL_MACHINES = 6;

    private final Semaphore machines =
            new Semaphore(TOTAL_MACHINES, true);

    private final StatisticsManager statisticsManager;

    public WashingMachineManager(
            StatisticsManager statisticsManager) {

        this.statisticsManager = statisticsManager;
    }

    public void useWashingMachine(int customerId) {
        boolean washingCompleted = false;
        while (!washingCompleted) {
            boolean machineAcquired = false;
            try {
                System.out.println(
                        "[Customer-" + customerId +
                                "] Waiting for a washing machine."
                );
                // Wait until a washing machine is available
                machines.acquire();
                machineAcquired = true;
                // Record that this customer started using a washer
                statisticsManager.washerStarted();
                System.out.println(
                        "[Customer-" + customerId +
                                "] Got a washing machine."
                );

                // Washing time: 4-6 seconds
                int washingTime =
                        4000 + (int) (Math.random() * 2001);

                System.out.println(
                        "[Customer-" + customerId +
                                "] Washing for " +
                                (washingTime / 1000) +
                                " seconds."
                );

                Thread.sleep(washingTime);

                // 5% chance of washing machine failure
                int failureChance =
                        (int) (Math.random() * 100);

                if (failureChance < 5) {

                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Washing machine FAILED!"
                    );

                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Waiting and retrying washing."
                    );

                    // Record that the washer is no longer being used
                    statisticsManager.washerFinished();

                    // Release the failed machine
                    machines.release();
                    machineAcquired = false;

                    // Short retry delay
                    Thread.sleep(1000);

                } else {

                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Washing completed."
                    );

                    washingCompleted = true;
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        "[Customer-" + customerId +
                                "] Washing was interrupted."
                );

                break;

            } finally {

                if (machineAcquired) {

                    // Record that the washer is no longer being used
                    statisticsManager.washerFinished();

                    // Release the washing machine
                    machines.release();

                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Washing machine released."
                    );
                }
            }
        }
    }
}