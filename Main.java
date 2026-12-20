
class CircuitBreaker {

    private String state = "CLOSED";
    private int failures = 0;
    private int waitTicks = 0;

    private final int failureThreshold = 3;
    private final int resetTimeout = 2;

    public void request(boolean successful) {

        if (state.equals("OPEN")) {
            System.out.println("Request BLOCKED - Circuit is OPEN.");
            return;
        }

        if (successful) {
            System.out.println("Request SUCCESSFUL.");

            failures = 0;

            if (state.equals("HALF_OPEN")) {
                state = "CLOSED";
                System.out.println("Service recovered. Circuit CLOSED.");
            }

        } else {
            System.out.println("Request FAILED.");

            failures++;

            if (state.equals("HALF_OPEN")) {
                state = "OPEN";
                waitTicks = 0;
                System.out.println("Recovery failed. Circuit OPEN.");
            } else if (failures >= failureThreshold) {
                state = "OPEN";
                waitTicks = 0;
                System.out.println("Failure limit reached. Circuit OPEN.");
            }
        }
    }

    public void waitForRecovery() {

        if (!state.equals("OPEN")) {
            System.out.println("Circuit is not OPEN.");
            return;
        }

        waitTicks++;

        System.out.println("Waiting... " + waitTicks);

        if (waitTicks >= resetTimeout) {
            state = "HALF_OPEN";
            System.out.println("Circuit changed to HALF_OPEN.");
        }
    }

    public void showStatus() {
        System.out.println("Current State: " + state);
        System.out.println("Failure Count: " + failures);
        System.out.println("-------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        CircuitBreaker breaker = new CircuitBreaker();

        System.out.println("CIRCUIT BREAKER SIMULATOR");

        breaker.request(false);
        breaker.request(false);
        breaker.request(false);

        breaker.showStatus();

        breaker.request(true);

        breaker.waitForRecovery();
        breaker.waitForRecovery();

        breaker.showStatus();

        breaker.request(true);

        breaker.showStatus();

        breaker.request(true);
        breaker.showStatus();
    }
}
