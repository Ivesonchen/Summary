# Design Retriable Function

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | DESIGN, SIMULATION |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68c62adc6211711bd990cc7f/practice?questionId=68c6b9866211711bd990ccd5 |

## Problem

In distributed systems, operations like network requests or database queries can fail due to transient issues such as temporary network outages or server unavailability. A common strategy to handle these failures is to retry the operation.

You are asked to design a **generic retry utility** that repeatedly attempts to execute a given function and returns its result if successful. If the function fails (throws an exception), it should retry according to specified rules, such as maximum attempts, delay between retries, increasing delay, or exponential backoff. If all retries fail, the utility should return or throw the last error.

You need to implement the following generic function:

- **Java:**
    ```java
    public <T> T withRetry(Supplier<T> func, int maxAttempts, long initialDelayMillis, RetryPolicy policy, Predicate<Throwable> retryOnException, Predicate<T> retryOnResult)
    ```

- **Python:**
    ```python
    def withRetry(func: Callable[[], T], maxAttempts: int, initialDelayMillis: int, policy: 'RetryPolicy', retryOnException: Callable[[BaseException], bool], retryOnResult: Callable[[T], bool]) -> T
    ```

**Parameter descriptions:**
* `func`: The function to execute, which may raise exceptions. If no exception is raised, the returned value is considered the execution result and will be evaluated by the retry policy.
* `maxAttempts`: Maximum number of times to try executing `func`.
* `initialDelayMillis`: The base delay (in milliseconds) to wait between retries.
* `policy`: Retry backoff strategy (`"FIXED"`, `"INCREMENTAL"`, or `"EXPONENTIAL"`).

* `retryOnException`: A predicate function that receives the error or exception thrown during the execution of `func`. Return `true` to indicate that the exception is retriable and a retry should be performed; otherwise, return `false`.
* `retryOnResult`: A predicate function that receives the result returned by `func`. Return `true` if the result should trigger a retry; otherwise, return `false`.

**Expected behavior:**
* Attempt to execute `func` up to `maxAttempts` times.
* On failure or a retry-triggering result, wait according to the selected `policy` before retrying.
* If `retryOnResult(result)` is `True` or `retryOnException(exception)` is `True`, a retry is performed (subject to `maxAttempts`).
* If all retries are exhausted, return or raise the last result or exception as appropriate.

**Retry policies:**
* `"FIXED"`: Wait exactly `initialDelayMillis` after each attempt.
* `"INCREMENTAL"`: Wait `initialDelayMillis`, then `2 × initialDelayMillis`, then `3 × initialDelayMillis`, and so on.
* `"EXPONENTIAL"`: Wait `initialDelayMillis`, `2 × initialDelayMillis`, `4 × initialDelayMillis`, `8 × initialDelayMillis`, etc.

Additionally, after all attempts (including retries), the function should return a `Result` object summarizing the execution process. Its definition is as follows:

```java
class Result<T> {
    private final T result;          // The execution result, if any
    private final int attempts;      // Total number of attempts made (including retries)
    private final String stopReason; // Reason the process ended (e.g., "Success" or "Max attempts reached")
    private final boolean succeeded; // Whether the operation ultimately succeeded after retries
    ...
}
```

**Example 1:**
> **Input:** func = () -> "Success", maxAttempts = 3, initialDelayMillis = 100, policy = "FIXED", retryOnException = (e) -> true, retryOnResult = (r) -> false
> **Output:** {"result": "Success", "attempts": 3, "stopReason": "Success", "succeeded": true}
> **Explanation:** The utility calls the function on the first attempt. The function returns "Success" without throwing an exception. Therefore, no retries are needed, and the utility terminates immediately.

**Example 2:**
> **Input:** func = () -> Execption("Always fail"), maxAttempts = 4, initialDelayMillis = 50, policy = "INCREMENTAL", retryOnException = (e) -> true, retryOnResult = (r) -> false
> **Output:** {"result": null, "attempts": 4, "stopReason": "Max attempts reached", "succeeded": false}
> **Explanation:** Every call to func results in an exception. Since retryOnException always returns true, the utility retries after each failure, waiting an increasing amount of time after each attempt (50 ms, then 100 ms, then 150 ms). After reaching the maximum number of attempts (4), the utility stops and reports failure.

## 推荐算法

**用实际调用次数驱动重试，分开判断返回值与异常**

每次调用只计数一次，只有下一次调用确实会发生时才等待。异常是否允许重试、返回值是否可以接受，是两个独立条件。按题目后半段要求返回 Result，首次成功的实际次数为 1，原例一写作 3 与其文字说明不一致。

最多尝试 m 次，重试控制时间 O(m)，实际耗时另加各次函数执行和等待时间，额外空间 O(1)。

## 伪代码

```text
从第 1 次到允许的最大次数，依次调用给定函数
    若抛出不可重试的异常，立即返回失败及异常信息
    若正常返回且结果不需要重试，立即返回成功、结果与本次编号
    若最后一次仍需重试，保留最后的结果或异常，返回次数耗尽
    否则按策略确定等待时间：固定、基础时间乘本次编号，或逐次翻倍
    等待期间若被中断，恢复中断标记并停止重试
```

## Solution

```java
import java.util.function.*;

enum RetryPolicy { FIXED, INCREMENTAL, EXPONENTIAL }

record Result<T>(T result, int attempts, String stopReason, boolean succeeded, String exception) {
    public T getResult() { return result; }
}

public class Retrier {
    public <T> Result<T> withRetry(Supplier<T> func, int maxAttempts,
            long initialDelayMillis, RetryPolicy policy,
            Predicate<Throwable> retryOnException, Predicate<T> retryOnResult) {
        if (maxAttempts < 1 || initialDelayMillis < 0) throw new IllegalArgumentException();
        long delay = initialDelayMillis;
        for (int attempt = 1; ; attempt++) {
            T value = null;
            RuntimeException error = null;
            try {
                value = func.get();
            } catch (RuntimeException e) {
                error = e;
                if (retryOnException == null || !retryOnException.test(e)) {
                    return new Result<>(null, attempt, "Exception not retryable", false, e.getMessage());
                }
            }
            if (error == null && (retryOnResult == null || !retryOnResult.test(value))) {
                return new Result<>(value, attempt, "Success", true, null);
            }
            if (attempt == maxAttempts) {
                return new Result<>(value, attempt, "Max attempts reached", false,
                        error == null ? null : error.getMessage());
            }
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new Result<>(value, attempt, "Interrupted", false, e.getMessage());
            }
            long increment = switch (policy) {
                case FIXED -> 0;
                case INCREMENTAL -> initialDelayMillis;
                case EXPONENTIAL -> delay;
            };
            delay = Math.min(Long.MAX_VALUE - increment, delay) + increment;
        }
    }
}
```
