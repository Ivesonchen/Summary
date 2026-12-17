# Design Token Limiter

| Field | Value |
| --- | --- |
| Company | Xai |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/xai/coding-questions/695d85ec9c1c1f40daea739f/practice?questionId=695d85f19c1c1f40daea73a0 |

## Problem

You are designing a per-user token rate limiter for an AI API provider. Each user is assigned a **custom policy** specifying the **maximum** number of tokens in their bucket, the number of tokens added at each refill, and the interval (in seconds) between refills. This system should enforce distinct rate limits for every user and handle refill logic efficiently, even when requests are not evenly spaced in time.

Implement the `TokenLimiter` class:

* `TokenLimiter(List<List<String>> policies)`
  Initializes the limiter with user policies, where each entry in `policies` is a 2D string list with each element in format `[<userName>, <capacity>, <refillAmount>, <refillInterval>]`, where

   * `userName` is the unique user name that the current policy applies to.
  * `capacity` is the **maximum** token count a user can have at any timestamp.
  * `refillAmount` is how many tokens are added at each refill.
  * `refillInterval` is the number of seconds between refills.

* `boolean allowRequest(String userName, int tokens, int timestamp)`
  Attempts to consume `tokens` from the specified user's bucket at the given `timestamp`.

  * A request is allowed if the current token count is **at least** `tokens`. If allowed, tokens are deducted and return `true`; otherwise, the count remains unchanged and return `false`.

You may assume that each user bucket starts at **full capacity**.

**Constraints:**

* `$$1$$` ≤ `policies.size()` ≤ `$$10^4$$`
* `$$1$$` ≤ `tokens` ≤ `$$10^9$$`
* `$$0$$` ≤ `timestamp` ≤ `$$10^9$$`
* All method calls for a given `userName` have non-decreasing `timestamp`.
* For a given timestamp, it's possible to have multiple calls to a single user.

**Example:**

> **Input:**
> ["TokenLimiter", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest", "allowRequest"]
> [[["alice", "100", "100", "1"], ["bob", "50", "50", "2"]], ["alice", 100, 1], ["bob", 50, 1], ["alice", 50, 1], ["bob", 10, 2], ["alice", 100, 2], ["bob", 50, 3]]
>
> **Output:**
> [null, true, true, false, false, true, true]
>
> **Explanation:**
>
> * `TokenLimiter limiter = new TokenLimiter([["alice", "100", "100", "1"], ["bob", "50", "50", "2"]]);` // Initialize limiter policies with "alice" and "bob".
> * `limiter.allowRequest("alice", 100, 1);` // Returns true. "alice" starts with 100 tokens and consumes them all.
> * `limiter.allowRequest("bob", 50, 1);` // Returns true. "bob" starts with 50 tokens and consumes them all.
> * `limiter.allowRequest("alice", 50, 1);` // Returns false. "alice" has 0 tokens remaining after her previous request.
> * `limiter.allowRequest("bob", 10, 2);` // Returns false. "bob" has 0 tokens; no refill has occurred yet at t = 2.
> * `limiter.allowRequest("alice", 100, 2);` // Returns true. "alice"'s tokens are refilled at t = 2 (now 100 tokens).
> * `limiter.allowRequest("bob", 50, 3);` // Returns true. "bob"'s tokens are refilled at t = 3 (now 50 tokens).

## 推荐算法

**每个用户独立维护令牌桶，按完整间隔惰性补充**

只在请求到来时补充令牌，不必逐秒推进。以该用户首次请求为时间原点，每次只把补充时刻推进整数个周期，未满一周期的余秒留给下次。先按长整数算补充量再截到容量，避免长时间闲置导致溢出。

用户数 u，名称长度有界。初始化平均时间 O(u)，单次请求平均时间 O(1)，策略和桶的总空间 O(u)。

## 伪代码

```text
为每个用户保存容量、每次补充量和正的补充间隔，初始满桶且未设补充时刻
处理请求时，若用户无策略就返回假
    若首次请求，将上次补充时刻设为本次时间
    用经过秒数整除补充间隔，得到完整周期数 q
    桶内令牌改为容量与「原余额 + q × 每次补充量」的较小值
    将补充时刻向前推进 q 个周期，不丢弃余秒
    若补充后仍不足，保留余额并返回假
    否则扣掉所需令牌并返回真
```

## Solution

```java
import java.util.*;

record Policy(int capacity, int refillAmount, int refillInterval) {}

class State {
    long tokens;
    int lastRefillTs;

    State(int tokens, int lastRefillTs) {
        this.tokens = tokens;
        this.lastRefillTs = lastRefillTs;
    }
}

public class TokenLimiter {
    private final Map<String, Policy> policies = new HashMap<>();
    private final Map<String, State> buckets = new HashMap<>();

    public TokenLimiter(List<List<String>> policyInput) {
        for (List<String> row : policyInput) {
            Policy policy = new Policy(Integer.parseInt(row.get(1)), Integer.parseInt(row.get(2)),
                                       Integer.parseInt(row.get(3)));
            policies.put(row.get(0), policy);
            buckets.put(row.get(0), new State(policy.capacity(), -1));
        }
    }

    public boolean allowRequest(String userName, int tokens, int timestamp) {
        Policy policy = policies.get(userName);
        if (policy == null) return false;
        State bucket = buckets.get(userName);
        if (bucket.lastRefillTs < 0) bucket.lastRefillTs = timestamp;
        int steps = (timestamp - bucket.lastRefillTs) / policy.refillInterval();
        long supply = (long) steps * policy.refillAmount();
        bucket.tokens = Math.min(policy.capacity(), bucket.tokens + supply);
        bucket.lastRefillTs += steps * policy.refillInterval();
        if (bucket.tokens < tokens) return false;
        bucket.tokens -= tokens;
        return true;
    }
}
```

## Signature

```java
public boolean allowRequest(String userName, int tokens, int timestamp)
```

## Test cases

**Case 1**

```
# TokenLimiter
Input:    arg0 = [["alice", "100", "100", "1"], ["bob", "50", "50", "2"]]
Expected: null
# allowRequest
Input:    userName = "alice"
Input:    tokens = 100
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "bob"
Input:    tokens = 50
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "alice"
Input:    tokens = 50
Input:    timestamp = 1
Expected: false
# allowRequest
Input:    userName = "bob"
Input:    tokens = 10
Input:    timestamp = 2
Expected: false
# allowRequest
Input:    userName = "alice"
Input:    tokens = 100
Input:    timestamp = 2
Expected: true
# allowRequest
Input:    userName = "bob"
Input:    tokens = 50
Input:    timestamp = 3
Expected: true
```

**Case 2**

```
# TokenLimiter
Input:    arg0 = [["justin", "10000", "10000", "1"], ["normal", "100", "100", "1"], ["bursty", "1000", "1000", "10"], ["limited", "500", "100", "1"]]
Expected: null
# allowRequest
Input:    userName = "justin"
Input:    tokens = 1000
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "normal"
Input:    tokens = 100
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "bursty"
Input:    tokens = 1000
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "limited"
Input:    tokens = 300
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "justin"
Input:    tokens = 10000
Input:    timestamp = 2
Expected: true
# allowRequest
Input:    userName = "bursty"
Input:    tokens = 1
Input:    timestamp = 2
Expected: false
# allowRequest
Input:    userName = "limited"
Input:    tokens = 200
Input:    timestamp = 2
Expected: true
# allowRequest
Input:    userName = "limited"
Input:    tokens = 200
Input:    timestamp = 3
Expected: true
# allowRequest
Input:    userName = "bursty"
Input:    tokens = 1000
Input:    timestamp = 11
Expected: true
```

**Case 3**

```
# TokenLimiter
Input:    arg0 = [["user1", "1000", "100", "5"], ["user2", "200", "50", "3"]]
Expected: null
# allowRequest
Input:    userName = "user1"
Input:    tokens = 1000
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "user1"
Input:    tokens = 50
Input:    timestamp = 4
Expected: false
# allowRequest
Input:    userName = "user1"
Input:    tokens = 100
Input:    timestamp = 6
Expected: true
# allowRequest
Input:    userName = "user1"
Input:    tokens = 50
Input:    timestamp = 10
Expected: false
# allowRequest
Input:    userName = "user1"
Input:    tokens = 100
Input:    timestamp = 11
Expected: true
# allowRequest
Input:    userName = "user2"
Input:    tokens = 150
Input:    timestamp = 5
Expected: true
# allowRequest
Input:    userName = "user2"
Input:    tokens = 100
Input:    timestamp = 9
Expected: true
# allowRequest
Input:    userName = "user2"
Input:    tokens = 51
Input:    timestamp = 13
Expected: false
```

**Case 4**

```
# TokenLimiter
Input:    arg0 = [["registered", "100", "100", "1"]]
Expected: null
# allowRequest
Input:    userName = "unregistered"
Input:    tokens = 50
Input:    timestamp = 1
Expected: false
# allowRequest
Input:    userName = "registered"
Input:    tokens = 50
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "unknown"
Input:    tokens = 10
Input:    timestamp = 5
Expected: false
```

**Case 5**

```
# TokenLimiter
Input:    arg0 = [["user", "100", "100", "1"]]
Expected: null
# allowRequest
Input:    userName = "user"
Input:    tokens = 150
Input:    timestamp = 1
Expected: false
# allowRequest
Input:    userName = "user"
Input:    tokens = 100
Input:    timestamp = 1
Expected: true
# allowRequest
Input:    userName = "user"
Input:    tokens = 200
Input:    timestamp = 5
Expected: false
# allowRequest
Input:    userName = "user"
Input:    tokens = 100
Input:    timestamp = 5
Expected: true
```
