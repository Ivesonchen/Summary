import java.util.function.*;

enum RetryPolicy {
    FIXED, INCREMENTAL, EXPONENTIAL
}

class Result<T> {
    private final T result;
    private final int attempts;
    private final String stopReason;
    private final boolean succeeded;
    private final String exception;

    public Result(T result, int attempts, String stopReason, boolean succeeded, String exception) {
        this.result = result;
        this.attempts = attempts;
        this.stopReason = stopReason;
        this.succeeded = succeeded;
        this.exception = exception;
    }

    public T getResult() {
        return result;
    }

    @Override
    public String toString() {
        return String.format("Result: {result=%s, attempts=%d, reason='%s', succeeded=%s, exception=%s}", result,
                attempts, stopReason, succeeded, exception);
    }
}

public class Retrier {
    public <T> Result<T> withRetry(Supplier<T> func, int maxAttempts, long initialDelayMillis, RetryPolicy policy,
            Predicate<Throwable> retryOnException, Predicate<T> retryOnResult) {
        int attempt = 0;
        long delay = initialDelayMillis;

        while (attempt < maxAttempts) {
            try {
                T result = func.get();
                if (retryOnResult != null && retryOnResult.test(result)) {
                    attempt++;
                    if (attempt < maxAttempts) {
                        System.out.printf("[Attempt %d] Retrying due to result, delay: %dms\n", attempt, delay);
                        sleep(delay);
                        delay = nextDelay(initialDelayMillis, policy, attempt);
                        continue;
                    }
                }
                // Success and not retriable
                return new Result<>(result, attempt + 1, "Success", true, null);
            } catch (Throwable e) {
                attempt++;
                if (retryOnException == null || !retryOnException.test(e)) {
                    return new Result<>(null, attempt, "Exception not retryable", false, e.getMessage());
                }
                if (attempt < maxAttempts) {
                    System.out.printf("[Attempt %d] Retrying due to exception: %s, delay: %dms\n", attempt,
                            e.getMessage(), delay);
                    sleep(delay);
                    delay = nextDelay(initialDelayMillis, policy, attempt);
                }
            }
        }

        System.out.printf("[Attempt %d] Retries exhausted.\n", attempt);
        return new Result<>(null, attempt, "Max attempts reached", false, null);
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignore) {
        }
    }

    private static long nextDelay(long initial, RetryPolicy policy, int attempt) {
        switch (policy) {
        case FIXED:
            return initial;
        case INCREMENTAL:
            return initial * (attempt + 1);
        case EXPONENTIAL:
            return initial * (1L << attempt);
        default:
            return initial;
        }
    }

    public static void main(String[] args) {
        System.out.println("======= Test 1: Success on first try ======");
        Result<String> result1 = (new Retrier()).withRetry(() -> "Success", 3, 100, RetryPolicy.FIXED, e -> true,
                r -> false);
        System.out.println(result1);

        System.out.println("\n======= Test 2: Always fails (incremental delay) ======");
        Result<String> result2 = (new Retrier()).withRetry(() -> {
            throw new RuntimeException("Always fail");
        }, 4, 50, RetryPolicy.INCREMENTAL, e -> true, r -> false);
        System.out.println(result2);

        System.out.println("\n======= Test 3: Succeeds on 5th attempt (exponential backoff) ======");
        final int[] cnt = {0};
        Result<String> result3 = (new Retrier()).withRetry(() -> {
            cnt[0]++;
            if (cnt[0] < 5) {
                throw new RuntimeException("Fail" + cnt[0]);
            }
            return "Ok at attempt " + cnt[0];
        }, 5, 50, RetryPolicy.EXPONENTIAL, e -> true, r -> false);
        System.out.println(result3);

        System.out.println("\n======= Test 4: Retry on result (fixed delay) ======");
        final int[] tries = {0};
        Result<Integer> result4 = (new Retrier()).withRetry(() -> ++tries[0], 10, 80, RetryPolicy.FIXED, e -> true,
                r -> r < 5);
        System.out.println(result4); // Should stop when tries equals to 5

        System.out.println("\n======= Test 5: No retry on exception  (fixed delay) ======");
        Result<String> result5 = (new Retrier()).withRetry(() -> {
            throw new RuntimeException("Fail on first attempt");
        }, 3, 100, RetryPolicy.FIXED, e -> false, r -> false);
        System.out.println(result5);
    }
}
