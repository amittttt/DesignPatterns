package org.CircuitBraker;

import java.util.function.Supplier;

public class CircuitBreaker {

    private enum State { CLOSED, OPEN, HALF_OPEN }

    private State state = State.CLOSED;
    private final int failureThreshold;
    private final long openStateTimeoutMs;

    private int failureCount = 0;
    private long lastFailureTime = 0;

    public CircuitBreaker(int failureThreshold, long openStateTimeoutMs) {
        this.failureThreshold = failureThreshold;
        this.openStateTimeoutMs = openStateTimeoutMs;
    }

    public synchronized <T> T execute(Supplier<T> remoteCall, Supplier<T> fallback) {
        // 1. Check if OPEN breaker should transition to HALF_OPEN
        if (state == State.OPEN) {
            if (System.currentTimeMillis() - lastFailureTime >= openStateTimeoutMs) {
                state = State.HALF_OPEN;
                System.out.println("[CircuitBreaker] Cooldown ended -> HALF_OPEN");
            } else {
                System.out.println("[CircuitBreaker] Circuit is OPEN -> Failing fast!");
                return fallback.get();
            }
        }

        // 2. Attempt the remote call (CLOSED or HALF_OPEN)
        try {
            T result = remoteCall.get();
            reset(); // Success! Reset failures and close circuit
            return result;
        } catch (Exception e) {
            recordFailure();
            System.out.println("[CircuitBreaker] Call failed (" + failureCount + "/" + failureThreshold + ")");
            return fallback.get();
        }
    }

    private void recordFailure() {
        failureCount++;
        lastFailureTime = System.currentTimeMillis();
        if (state == State.HALF_OPEN || failureCount >= failureThreshold) {
            state = State.OPEN;
            System.out.println("[CircuitBreaker] Threshold reached -> Tripped to OPEN!");
        }
    }

    private void reset() {
        if (state != State.CLOSED) {
            System.out.println("[CircuitBreaker] Call succeeded -> Reset to CLOSED");
        }
        failureCount = 0;
        state = State.CLOSED;
    }

}
