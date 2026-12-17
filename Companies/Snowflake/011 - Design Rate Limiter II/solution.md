# Design Rate Limiter II

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | HARD |
| Topics | DESIGN, QUEUE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/685b6cdd8515b8a3b59d197b/practice?questionId=685df8f70807241a1a2453fb |

## Problem

*(This question is a variation of the Hack2Hire question [Design Rate Limiter](https://www.hack2hire.com/coding/67ce44ae8f73eb6319edd1ed?questionId=67ce4e968f73eb6319edd1f0). If you haven't completed that question yet, it is recommended to solve it first.)*

Design a rate limiter system that controls the number of requests allowed within specified time windows. The system should support multiple rate-limiting rules simultaneously and determine if a new request should be accepted or rejected based on all active rules.

A rate-limiting rule consists of:
- A time window (`ttl`) in milliseconds
- A maximum number of requests (`limit`) allowed within that window

Implement the `MultiRuleRateLimiter` class:
- `MultiRuleRateLimiter()` Initializes an empty rate limiter with no rules.
- `int registerRule(int ttl, int limit)` Adds a new rate limiting rule with the specified `ttl` and `limit`. Returns the rule ID (index) for future reference.
- `boolean allowRequest()` Checks if a new request can be served based on all active rules. Returns `true` only if the request passes all active rules. If no rules are registered, returns `true`.

**Constraints:**
- 1 ≤ `ttl` ≤ `$$10^9$$` milliseconds.
- 1 ≤ `limit` ≤ `$$10^6$$` requests.
- The system must be thread-safe.
- Assume the rule ID starts from 0.

**Example:**
> **Input:**
> *(Assuming the interval for each request is 100ms)*
>
> ["MultiRuleRateLimiter", "registerRule", "registerRule", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest"]
>
> [[], [500, 2], [1000, 3], [], [], [], [], [], [], [], [], [], [], []]
>
> **Output:**
> [null, 0, 1, true, true, false, false, false, true, false, false, false, false, true]
>
> **Explanation:**
> - `MultiRuleRateLimiter limiter = new MultiRuleRateLimiter();`
> - `limiter.registerRule(500, 2);` // Returns 0, registers rule 0: Allow 5 requests per 500ms.
> - `limiter.registerRule(1000, 3);` // Returns 1, registers rule 1: Allow 2 requests per second.
> - `limiter.allowRequest();` // Returns true. (t = 0ms)
> - `limiter.allowRequest();` // Returns true. (t = 100ms)
> - `limiter.allowRequest();` // Returns false, request is rejected by rule 0. (t = 200ms)
> - `limiter.allowRequest();` // Returns false, request is rejected by rule 0. (t = 300ms)
> - `limiter.allowRequest();`  // Returns false, request is rejected by rule 0. (t = 400ms)
> - `limiter.allowRequest();` // Returns true. (t = 500ms)
> - `limiter.allowRequest();` // Returns false, request is rejected by rule 1. (t = 600ms)
> - `limiter.allowRequest();` // Returns false, request is rejected by rule 1. (t = 700ms)
> - `limiter.allowRequest();` // Returns false, request is rejected by rule 1. (t = 800ms)
> - `limiter.allowRequest();` // Returns false, request is rejected by rule 1. (t = 900ms)
> - `limiter.allowRequest();`// Returns true. (t = 1000ms)

## 推荐算法

**在同一把锁内先检查所有窗口，全部通过才统一记账**

每条规则有自己的窗口和队列。同一请求必须用同一个时刻检查所有规则，若先给一条规则记账、再被另一条拒绝，就会消耗本不该占用的额度。注册和检查共用一把锁，避免并发请求同时用掉最后一个名额。

设有 r 条规则，各自限额为 cᵢ。不计锁等待，注册均摊时间 O(1)，一次检查若清出 e 项则时间 O(1 + r + e)，每项只清一次，均摊 O(1 + r)。空间 O(r + Σ cᵢ)。

## 伪代码

```text
初始化空规则表和一把互斥锁
注册时持锁追加带空队列的新规则，返回其从 0 开始的下标
请求到来后持同一把锁，若没有规则就允许
    只读取一次当前毫秒数 t
    逐条规则移走队首所有不晚于 t−该规则时长的记录
        若剩余条数达到该规则限额，直接拒绝，不把本次请求写入任何队列
    全部通过后，向每条规则的队尾追加 t，返回允许
注册和请求检查在所有返回路径上都释放锁
```

## Solution

```java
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
```
