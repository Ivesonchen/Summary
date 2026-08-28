import java.util.*;

/**
 * Black-box server returns deterministic boolean outcomes for each request ID.
 */
class Server {
    private final List<Boolean> outcomes;
    int callCount = 0;

    Server(List<Boolean> outcomes) {
        this.outcomes = outcomes;
    }

    public boolean handle(int requestId) {
        callCount++;
        if (requestId < 0 || requestId >= outcomes.size()) {
            throw new IllegalArgumentException("No outcomes outcome for requestId=" + requestId);
        }
        return outcomes.get(requestId);
    }
}

class CircuitBreaker {
    private final Server server;
    private final int failureThreshold;
    private final int resetThreshold;

    private boolean open = false;
    private int consecutiveFailures = 0;
    private int consecutiveRejections = 0;

    CircuitBreaker(Server server, int failureThreshold, int resetThreshold) {
        this.server = server;
        this.failureThreshold = failureThreshold;
        this.resetThreshold = resetThreshold;
    }

    public Optional<Boolean> handle(int requestId) {
        if (open) {
            consecutiveRejections++;
            if (consecutiveRejections >= resetThreshold) {
                open = false;
                consecutiveFailures = 0;
                consecutiveRejections = 0;
            }
            return Optional.empty(); // Circuit is open, request rejected
        }

        // Circuit is closed, try the server
        boolean success = server.handle(requestId);

        if (success) {
            consecutiveFailures = 0;
        } else {
            consecutiveFailures++;
            if (consecutiveFailures >= failureThreshold) {
                open = true;
                consecutiveRejections = 0;
            }
        }

        return Optional.of(success);
    }
}

public class Gateway {
    private final CircuitBreaker primaryBreaker;
    private final CircuitBreaker secondaryBreaker;

    Gateway(CircuitBreaker primaryBreaker, CircuitBreaker secondaryBreaker) {
        this.primaryBreaker = primaryBreaker;
        this.secondaryBreaker = secondaryBreaker;
    }

    public List<String> routeRequests(int totalRequests) {
        List<String> results = new ArrayList<>();
        for (int i = 0; i < totalRequests; i++) {
            boolean primaryHandled = false;
            boolean secondaryHandled = false;

            // Try primary circuit breaker first
            Optional<Boolean> primaryResult = primaryBreaker.handle(i);

            if (primaryResult.isPresent()) {
                primaryHandled = true;
                // If primary succeeded, we're done
                if (primaryResult.get()) {
                    results.add("Primary");
                    continue;
                }
            }

            // Primary failed or circuit is open, try secondary
            Optional<Boolean> secondaryResult = secondaryBreaker.handle(i);

            if (secondaryResult.isPresent()) {
                secondaryHandled = true;
            }

            if (primaryHandled && secondaryHandled) {
                results.add("Primary -> Secondary");
            } else if (primaryHandled) {
                results.add("Primary");
            } else if (secondaryHandled) {
                results.add("Secondary");
            } else {
                results.add("Rejected");
            }
        }
        return results;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<Boolean> primaryOutcomes = Arrays.asList(true, false, false, true, true, false, true);
        List<Boolean> secondaryOutcomes = Arrays.asList(false, true, false, false, true, true, true);

        Server primary = new Server(primaryOutcomes);
        Server secondary = new Server(secondaryOutcomes);

        CircuitBreaker primaryBreaker = new CircuitBreaker(primary, 2, 2);
        CircuitBreaker secondaryBreaker = new CircuitBreaker(secondary, 2, 2);

        Gateway gateway = new Gateway(primaryBreaker, secondaryBreaker);

        System.out.println(gateway.routeRequests(7));
        // Expected: ["Primary", "Primary -> Secondary", "Primary -> Secondary",
        // "Secondary", "Rejected", "Primary", "Primary"]
    }

    private static void test2() {
        System.out.println("\n===== Test 2 =====");
        List<Boolean> primaryOutcomes = Arrays.asList(true, true, true);
        List<Boolean> secondaryOutcomes = Arrays.asList(false, false, false);

        Server primary = new Server(primaryOutcomes);
        Server secondary = new Server(secondaryOutcomes);

        CircuitBreaker primaryBreaker = new CircuitBreaker(primary, 1, 2);
        CircuitBreaker secondaryBreaker = new CircuitBreaker(secondary, 1, 2);

        Gateway gateway = new Gateway(primaryBreaker, secondaryBreaker);

        System.out.println(gateway.routeRequests(3));
        // Expected: ["Primary", "Primary", "Primary"]
    }

    private static void test3() {
        System.out.println("\n===== Test 3 =====");
        List<Boolean> primaryOutcomes = Arrays.asList(false, true, true, false, true, false, false);
        List<Boolean> secondaryOutcomes = Arrays.asList(true, false, false, false, true, false, true);

        Server primary = new Server(primaryOutcomes);
        Server secondary = new Server(secondaryOutcomes);

        CircuitBreaker primaryBreaker = new CircuitBreaker(primary, 3, 2);
        CircuitBreaker secondaryBreaker = new CircuitBreaker(secondary, 1, 2);
        Gateway gateway = new Gateway(primaryBreaker, secondaryBreaker);

        System.out.println(gateway.routeRequests(7));
        // Expected: ["Primary -> Secondary", "Primary", "Primary", "Primary ->
        // Secondary", "Primary", "Primary", "Primary"]
    }

    private static void test4() {
        System.out.println("\n===== Test 4 =====");
        List<Boolean> primaryOutcomes = Arrays.asList(true, false, false, true, true, false, false, true, true, true,
                false, true);
        List<Boolean> secondaryOutcomes = Arrays.asList(false, true, false, false, true, true, false, false, true,
                false, true, false);

        Server primary = new Server(primaryOutcomes);
        Server secondary = new Server(secondaryOutcomes);

        CircuitBreaker primaryBreaker = new CircuitBreaker(primary, 2, 2);
        CircuitBreaker secondaryBreaker = new CircuitBreaker(secondary, 2, 2);
        Gateway gateway = new Gateway(primaryBreaker, secondaryBreaker);

        System.out.println(gateway.routeRequests(12));
        // Expected: ["Primary", "Primary -> Secondary", "Primary -> Secondary",
        // "Secondary", "Rejected", "Primary", "Primary -> Secondary", "Secondary",
        // "Rejected", "Primary", "Primary", "Primary"]
    }
}
