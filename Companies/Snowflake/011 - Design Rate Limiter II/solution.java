import java.util.*;
import java.util.concurrent.locks.*;

class Rule {
    private Deque<Long> requestTimestamps = new ArrayDeque<>();
    private long ttl;
    private int limit;

    public Rule(long ttl, int limit) {
        this.ttl = ttl;
        this.limit = limit;
    }

    public boolean checkRequest(long currentTime) {
        // Check if a new request can be allowed for this rule without modifying state
        while (!requestTimestamps.isEmpty() &&
               requestTimestamps.peekFirst() <= currentTime - ttl) {
            requestTimestamps.pollFirst();
        }
        return requestTimestamps.size() < limit;
    }

    public void recordRequest(long currentTime) {
        // Record a request timestamp (call only after checking all rules)
        requestTimestamps.addLast(currentTime);
    }
}

public class MultiRuleRateLimiter {
    private List<Rule> rules = new ArrayList<>();
    private final Lock lock = new ReentrantLock();

    public int registerRule(long ttl, int limit) {
        lock.lock();
        try {
            Rule rule = new Rule(ttl, limit);
            rules.add(rule);
            return rules.size() - 1;
        } finally {
            lock.unlock();
        }
    }

    public boolean allowRequest() {
        lock.lock();
        try {
            if (rules.isEmpty()) {
                return true;
            }
            long currentTime = System.currentTimeMillis();

            // First check all rules
            for (Rule rule : rules) {
                if (!rule.checkRequest(currentTime)) {
                    return false;
                }
            }

            // If all rules allow, record the request in all rules
            for (Rule rule : rules) {
                rule.recordRequest(currentTime);
            }

            return true;
        } finally {
            lock.unlock();
        }
    }

    // Test functions
    public static void test1() throws InterruptedException {
        System.out.println("========= Test 1: =========");
        MultiRuleRateLimiter multiLimiter = new MultiRuleRateLimiter();
        multiLimiter.registerRule(500, 2);
        multiLimiter.registerRule(1000, 3);
        for (int i = 0; i < 11; i++) {
            boolean accepted = multiLimiter.allowRequest();
            System.out.println("Request " + (i + 1) + " accepted? : " + accepted);
            Thread.sleep(100);
        }
    }

    public static void test2() throws InterruptedException {
        System.out.println("\n========= Test 2: =========");
        MultiRuleRateLimiter multiLimiter = new MultiRuleRateLimiter();
        multiLimiter.registerRule(100, 1);
        multiLimiter.registerRule(1000, 5);
        multiLimiter.registerRule(10000, 5);
        for (int i = 0; i < 11; i++) {
            boolean accepted = multiLimiter.allowRequest();
            System.out.println("Request " + (i + 1) + " accepted? : " + accepted);
            Thread.sleep(100);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        test1();
        test2();
    }
}
