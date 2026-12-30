package laundry;

import java.util.concurrent.atomic.AtomicInteger;

public class CongestedPaymentScenario {

    // Number of customers waiting for payment
    private static final AtomicInteger paymentQueue =
            new AtomicInteger(0);

    // The owner is called only once
    private static boolean ownerCalled = false;

    public static void runScenario() {

        System.out.println();
        System.out.println("CONGESTED PAYMENT SCENARIO");

        System.out.println(
                "Both payment kiosks have FAILED for the day."
        );

        System.out.println(
                "Customers will form a payment queue."
        );

        System.out.println();

        // Simulate 50 customers reaching the payment stage
        for (int customerId = 1; customerId <= 50; customerId++) {

            int currentQueue =
                    paymentQueue.incrementAndGet();

            System.out.println(
                    "[Customer-" + customerId +
                            "] Waiting in payment queue."
            );

            System.out.println(
                    "Payment queue size: " +
                            currentQueue
            );

            // Owner is called when queue reaches 30
            if (currentQueue >= 30 && !ownerCalled) {

                ownerCalled = true;

                System.out.println();
                System.out.println(
                        "PAYMENT QUEUE REACHED 30 CUSTOMERS"
                );

                System.out.println(
                        "OWNER HAS BEEN CALLED IN"
                );

                System.out.println();
            }

            // Small delay to make the congestion visible
            try {

                Thread.sleep(100);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        "Congested scenario was interrupted."
                );

                break;
            }
        }

        System.out.println();
        System.out.println(
                "Final payment queue size: " +
                        paymentQueue.get()
        );

        System.out.println(
                "Both payment kiosks remain unavailable."
        );
        System.out.println(
                "       CONGESTED SCENARIO COMPLETE"
        );
    }
}