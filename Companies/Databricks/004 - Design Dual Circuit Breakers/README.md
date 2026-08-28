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
