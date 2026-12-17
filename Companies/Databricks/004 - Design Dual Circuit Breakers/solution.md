# Design Dual Circuit Breakers

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/6946090c2c048134ada83558/practice?questionId=694609632c048134ada83559 |

## Problem

In distributed computing, a **circuit breaker** mechanism is used to prevent backend servers from being overwhelmed by repeated errors. When a primary server encounters several consecutive failures, the circuit "opens", causing all further requests to be automatically blocked or rerouted. After a cooldown period, the circuit attempts to reset and allow traffic again, ensuring reliability and quick recovery when stability is detected.

You are to simulate this behavior for a distributed system gateway that manages traffic to a primary and a secondary server, each protected by its own circuit breaker. If the primary circuit is closed, requests go to the primary server; otherwise, they are sent to the secondary. Circuits monitor their own failure and reset thresholds to determine when to block requests or recover.

The overall request flow looks like:

<img src="https://res.cloudinary.com/algro/image/upload/v1766608978/production/post/6946090c2c048134ada83558/bl1yzhwdef0gqkcjiapk.png" alt="" height="200" width="700" />

A circuit breaker can be in one of two states:

* **Closed**: Requests pass through to the server as usual.
* **Open**: All incoming requests are blocked until a reset condition is met.

Each server's response is determined by a fixed list of outcomes (`true` for success, `false` for failure), provided by a black-box `handle` method:

```java
class Server {
    /**
    * Black-box server returns deterministic boolean outcomes for each request
    */
    public boolean handle(int requestId) {...}
}
```

You are also given the skeleton for the `CircuitBreaker`:

```java
class CircuitBreaker {
    Server server;
    int failureThreshold;
    int resetThreshold;
    ...
}
```

* `server`: The backend server connected to this circuit breaker.
* `failureThreshold`: Number of **consecutive** failures before the circuit opens.
* `resetThreshold`: Number of **consecutive** blocked requests (while open) before the circuit resets to closed.

Your task is to implement a `Gateway` class and simulate the flow of requests:

* `Gateway(CircuitBreaker primaryBreaker, CircuitBreaker secondaryBreaker)`
  Initializes the gateway with both primary and secondary circuit breakers.

* `List<String> routeRequests(int totalRequests)` Simulates requests with IDs from `0` to `totalRequests - 1`. Returns a list of strings where each element indicates how the request was routed **(regardless of request success or failure)**:

  * `"Primary -> Secondary"` if both servers handled the request,
  * `"Primary"` or `"Secondary"` if only one server handled it,
  * `"Rejected"` if neither server could handle the request.

**Routing and Circuit Breaker Behavior**
* When both circuit breakers are **closed**, requests first go to the primary server. If the primary server fails, the request is then sent to the secondary server.
* A server's circuit breaker will **open** automatically after `failureThreshold` consecutive failures.
* If a circuit breaker is **open**, the server is skipped. After being skipped for `resetThreshold` consecutive requests, the breaker resets to **closed**.



**Constraints**

* 1 ≤ `failureThreshold`, `resetThreshold` ≤ 100
* 1 ≤ `totalRequests` ≤ 100
* For each request, the predetermined outcomes are defined for both primary and secondary servers.

**Example**

> **Input:**
> ["Gateway", "routeRequests"]
> [[], [7]]
>
> **Output:**
> [[], ["Primary", "Primary -> Secondary", "Primary -> Secondary", "Secondary", "Rejected", "Primary", "Primary"]]
>
> **Explanation:**
> - `Server primary = new Server([true, false, false, true, true, false, true]);`
> - `Server secondary = new Server([false, true, false, false, true, true, true]);`
> - `CircuitBreaker primaryBreaker = new CircuitBreaker(primary, 2, 2);`
> - `CircuitBreaker secondaryBreaker = new CircuitBreaker(secondary, 2, 2);`
> - `Gateway gateway= new Gateway(primaryBreaker, secondaryBreaker);`
> - `router.routeRequests(7);` // Returns ["Primary", "Primary -> Secondary", "Primary -> Secondary", "Secondary", "Rejected", "Primary", "Primary"].
>
> The overall flow is as follows:
> | Request id | Primary attempted? | Primary result | Secondary attempted? | Secondary result | Routing result |
> | ---------- | ------------------ | -------------- | -------------------- | ---------------- | -------------- |
> | 0 | Yes | **Success (`true`)** | No| - | "Primary" |
> | 1 | Yes | **Fail (`false`)** (failures = 1) | Yes | **Success (`true`)**  | "Primary -> Secondary" |
> | 2 | Yes | **Fail (`false`)** (failures = 2 → sets to **open**) | Yes | **Fail (`false`)** (failures = 1) | "Primary -> Secondary" |
> | 3 | No (**open**) | **Skipped** (rej = 1) | Yes | **Fail (false)** (failures = 2 → sets to **open**) | "Secondary" |
> | 4 | No (**open**) | **Skipped** (rej = 2 → resets to **closed**) | No (**open**) | **Skipped** (rej = 1) | "Rejected" |
> | 5 | Yes | **Fail (`false`)** (failures = 1) | No (**open**) | **Skipped** (rej = 2 → resets to **closed**) | "Primary" |
> | 6 | Yes | **Success (`true`)** | No  | - | "Primary" |
>

## 推荐算法

**分别维护主备熔断器，区分处理失败和未处理**

一次尝试有成功、失败和被拦截三种结果。失败仍算服务器处理过，被拦截则不算。主服务成功时不触碰备用熔断器。每个熔断器只在自己被调用时计数，达到恢复阈值的这次仍然被拦截。

设模拟 n 个请求。每次最多尝试两台服务器，单次时间 O(1)，总时间 O(n)。不计给定响应表，状态空间 O(1)，路由结果占 O(n) 空间。

## 伪代码

```text
主备各自从闭合状态开始，连续失败数和拦截数均为零
尝试一台服务器时，若熔断器已打开
    拦截数加一，到恢复阈值则闭合并清零两项计数，本次仍返回未处理
否则按请求编号取该服务器的结果
    成功则连续失败数归零；失败则加一，到失败阈值便打开熔断器并清零拦截数
按编号从 0 开始逐个请求，先尝试主服务，主服务未成功才尝试备用服务
    两台都处理过则记 Primary -> Secondary，只有一台处理过则记 Primary 或 Secondary
    两台都没处理则记 Rejected
返回按请求顺序记录的路由列表
```

## Solution

```java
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
```
