import java.util.*;

public class RateLimiter {
    private final Queue<Long> requestTimestamps; // Queue to store timestamps of requests
    private final long ttl; // Time window in milliseconds
    private final long limit; // Maximum requests allowed in the window

    public RateLimiter(long ttl, long limit) {
        this.requestTimestamps = new LinkedList<>();
        this.ttl = ttl;
        this.limit = limit;
    }

    public synchronized boolean allowRequest() {
        long currentTime = System.currentTimeMillis();
        
        // Remove timestamps that are outside the sliding window
        while (!requestTimestamps.isEmpty() && requestTimestamps.peek() <= currentTime - ttl) {
            requestTimestamps.poll();
        }
        
        // Check if we can allow a new request
        if (requestTimestamps.size() < limit) {
            requestTimestamps.add(currentTime); // Add current timestamp to the queue
            return true;
        }
        
        return false;
    }

    public static void main(String[] args) throws InterruptedException {
        test1();
        test2();
    }

    private static void test1() throws InterruptedException {
        System.out.println("========= Test 1 =========");
        RateLimiter rateLimiter = new RateLimiter( 1000, 5);

        // Make 11 requests at a rate faster than the rate limiter allows
        for (int i = 0; i < 11; i++) {
            System.out.println("Request " + (i + 1) + " accepted (t=" + (i * 100) + "ms)? : " + rateLimiter.allowRequest());
            Thread.sleep(100); // Sleep for 100 milliseconds between requests
        }
    }

    private static void test2() throws InterruptedException {
        System.out.println("\n========= Test 2 =========");
        RateLimiter rateLimiter = new RateLimiter( 1000, 5);

        // Make 10 requests at a rate slower than the rate limiter allows
        for (int i = 0; i < 10; i++) {
            System.out.println("Request " + (i + 1) + " accepted (t=" + (i * 300) + "ms)? : " + rateLimiter.allowRequest());
            Thread.sleep(300); // Sleep for 300 milliseconds between requests
        }
    }
}
