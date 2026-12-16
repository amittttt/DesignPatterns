package org.CircuitBraker;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Trip after 3 failures; wait 2000ms before testing recovery
        CircuitBreaker breaker = new CircuitBreaker(3, 2000);

        // Simulate 5 failing calls
        for (int i = 1; i <= 5; i++) {
            String response = breaker.execute(
                    () -> { throw new RuntimeException("Payment Service Timeout"); },
                    () -> "Fallback: Payment queued for retry"
            );
            System.out.println("Call " + i + " -> " + response);
        }

        // Wait for cooldown (2 seconds) -> transitions to HALF_OPEN
        Thread.sleep(2100);

        // Service recovers!
        String recoveryResponse = breaker.execute(
                () -> "Payment Processed: $150",
                () -> "Fallback: Payment queued for retry"
        );
        System.out.println("Call 6 -> " + recoveryResponse);
    }
}
