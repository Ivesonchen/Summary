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
