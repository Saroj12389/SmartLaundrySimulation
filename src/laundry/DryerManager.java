package laundry;

import java.util.concurrent.Semaphore;

public class DryerManager {

    private static final int TOTAL_DRYERS = 4;

    private final Semaphore dryers =
            new Semaphore(TOTAL_DRYERS, true);

    private final StatisticsManager statisticsManager;

    public DryerManager(
            StatisticsManager statisticsManager) {

        this.statisticsManager = statisticsManager;
    }

    public void useDryer(int customerId) {

        boolean dryerAcquired = false;

        try {

            System.out.println(
                    "[Customer-" + customerId +
                            "] Waiting for a dryer."
            );

            // Wait until a dryer is available
            dryers.acquire();
            dryerAcquired = true;

            // Record that this customer started using a dryer
            statisticsManager.dryerStarted();

            System.out.println(
                    "[Customer-" + customerId +
                            "] Got a dryer."
            );

            // Drying time: 3-5 seconds
            int dryingTime =
                    3000 + (int) (Math.random() * 2001);

            System.out.println(
                    "[Customer-" + customerId +
                            "] Drying for " +
                            (dryingTime / 1000) +
                            " seconds."
            );

            Thread.sleep(dryingTime);

            System.out.println(
                    "[Customer-" + customerId +
                            "] Drying completed."
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "[Customer-" + customerId +
                            "] Drying was interrupted."
            );

        } finally {

            if (dryerAcquired) {

                // Record that the dryer is no longer being used
                statisticsManager.dryerFinished();

                // Release the dryer
                dryers.release();

                System.out.println(
                        "[Customer-" + customerId +
                                "] Dryer released."
                );
            }
        }
    }
}