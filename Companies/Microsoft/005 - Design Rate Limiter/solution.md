# Design Rate Limiter

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | DESIGN, QUEUE |
| Interview stage | ONSITE, SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67ce44ae8f73eb6319edd1ed/practice?questionId=67ce4e968f73eb6319edd1f0 |

## Problem

Design a rate limiter system that begins with a specified capacity (`limit`)
indicating the maximum number of requests allowed within a certain time interval (`ttl`, unit: Millisecond).
When a new request arrives, return `true` if it is accepted under the current limit.
Otherwise, return `false`.

Implement the `RateLimiter` class:
- `RateLimiter(int ttl, int limit)`
  Initializes the rate limiter with a time-to-live window `ttl` in milliseconds
  and a maximum `limit` for the number of requests allowed in that time frame.

- `boolean allowRequest()`
  Checks if a new request can be served based on recent requests within the `ttl` window.

**Example 1:**
> **Input:**
> *(Assuming the interval for each request is **100ms**)*
>
> ["RateLimiter","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest"]
>
> [[1000,5],[],[],[],[],[],[],[],[],[],[],[]]
>
> **Output:**
> [null, true, true, true, true, true, false, false, false, false, false, true]
>
> **Explanation:**
> - `RateLimiter rateLimiter = new RateLimiter(1000, 5);` // Initialize with ttl = 1000 ms and limit = 5.
> - `rateLimiter.allowRequest();` // Returns true. (t = 0ms)
> - `rateLimiter.allowRequest();` // Returns true. (t = 100ms)
> - `rateLimiter.allowRequest();` // Returns true. (t = 200ms)
> - `rateLimiter.allowRequest();` // Returns true. (t = 300ms)
> - `rateLimiter.allowRequest();` // Returns true. (t = 400ms)
> - `rateLimiter.allowRequest();` // Returns false, as the limit of 5 is hit within the last 1000 ms. (t = 500ms)
> - `rateLimiter.allowRequest();` // Returns false. (t = 600ms)
> - `rateLimiter.allowRequest();` // Returns false. (t = 700ms)
> - `rateLimiter.allowRequest();` // Returns false. (t = 800ms)
> - `rateLimiter.allowRequest();` // Returns false. (t = 900ms)
> - `rateLimiter.allowRequest();` // Returns true, as the oldest request (t = 0ms) has expired. (t = 1000ms)

**Example 2:**
> **Input:**
> *(Assuming the interval for each request is **300ms**)*
>
> ["RateLimiter","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest","allowRequest"]
>
> [[1000,5],[],[],[],[],[],[],[],[],[],[],[]]
>
> **Output:**
> [null, true, true, true, true, true, true, true, true, true, true]
>
> **Explanation:**
>  Since all 10 requests were sent at a rate slower than the rate limiter, they should all be allowed.

## 推荐算法

**用时间戳队列维护滑动窗口内的已放行请求**

只记录放行时间，队首就是最早可能过期的请求。窗口左端不包含在内，刚好过了 ttl 毫秒就能释放名额。清理、检查和登记在同一次同步操作中完成，避免并发请求重复占用最后一个名额。

容量为 L，假设时钟不回退。初始化时间 O(1)，每次检查最坏时间 O(L + 1)，每个记录只进出队一次，均摊时间 O(1)，空间 O(L)。

## 伪代码

```text
初始化空队列，保存窗口长度 ttl 和容量 L
每次检查都在同一把锁内完成
    读取当前毫秒数 t
    只要队首时间不晚于 t−ttl，就丢弃队首
    若队列中已有 L 个请求，返回假，不记录本次请求
    否则把 t 加入队尾并返回真
```

## Solution

```java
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
```
