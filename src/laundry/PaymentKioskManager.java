package laundry;

import java.util.concurrent.Semaphore;

public class PaymentKioskManager {

    private static final int TOTAL_KIOSKS = 2;

    // Semaphore controls access to the two payment kiosks
    private final Semaphore kiosks =
            new Semaphore(TOTAL_KIOSKS, true);

    // Statistics manager used to update the GUI
    private final StatisticsManager statisticsManager;


    // Constructor
    public PaymentKioskManager(
            StatisticsManager statisticsManager) {

        this.statisticsManager = statisticsManager;
    }


    public void makePayment(int customerId) {

        boolean paymentCompleted = false;

        // Customer retries until payment is successfully completed
        while (!paymentCompleted) {

            boolean kioskAcquired = false;
            boolean wasWaiting = false;

            try {

                System.out.println(
                        "[Customer-" + customerId +
                                "] Waiting for a payment kiosk."
                );


                /*
                 * First try to get a kiosk immediately.
                 *
                 * If a kiosk is available, the customer does not
                 * enter the payment queue.
                 */
                if (kiosks.tryAcquire()) {

                    kioskAcquired = true;

                } else {

                    /*
                     * Both kiosks are currently occupied.
                     * Therefore, this customer enters the queue.
                     */
                    wasWaiting = true;

                    statisticsManager.paymentQueueStarted();

                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Added to payment queue."
                    );


                    // Wait until a kiosk becomes available
                    kiosks.acquire();

                    kioskAcquired = true;

                    // Customer has left the waiting queue
                    statisticsManager.paymentQueueFinished();

                    wasWaiting = false;
                }


                // Record that a payment kiosk is now being used
                statisticsManager.paymentKioskStarted();

                System.out.println(
                        "[Customer-" + customerId +
                                "] Got a payment kiosk."
                );


                // Payment takes 1-2 seconds
                int paymentTime =
                        1000 + (int) (Math.random() * 1001);

                System.out.println(
                        "[Customer-" + customerId +
                                "] Making payment for " +
                                (paymentTime / 1000) +
                                " seconds."
                );

                Thread.sleep(paymentTime);


                // 5% chance that the payment kiosk fails
                int failureChance =
                        (int) (Math.random() * 100);
                if (failureChance < 5) {
                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Payment kiosk FAILED!"
                    );
                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Retrying payment after 2 seconds."
                    );
                    // Kiosk is no longer being used
                    statisticsManager.paymentKioskFinished();
                    // Release the failed kiosk
                    kiosks.release();
                    kioskAcquired = false;
                    // Required 2-second retry delay
                    Thread.sleep(2000);
                } else {
                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Payment completed."
                    );
                    paymentCompleted = true;
                }


            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        "[Customer-" + customerId +
                                "] Payment was interrupted."
                );

                break;


            } finally {

                /*
                 * If the customer was interrupted while waiting
                 * in the queue, remove them from the queue.
                 */
                if (wasWaiting) {

                    statisticsManager.paymentQueueFinished();
                }


                /*
                 * If the customer still owns a kiosk,
                 * release it.
                 */
                if (kioskAcquired) {

                    statisticsManager.paymentKioskFinished();

                    kiosks.release();

                    System.out.println(
                            "[Customer-" + customerId +
                                    "] Payment kiosk released."
                    );
                }
            }
        }
    }
}