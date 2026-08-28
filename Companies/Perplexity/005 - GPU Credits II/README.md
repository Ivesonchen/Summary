# GPU Credits II

| Field | Value |
| --- | --- |
| Company | Perplexity |
| Difficulty | HARD |
| Topics | HEAP, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/perplexity/coding-questions/6913b4290ac116974ccedd12/practice?questionId=6913b4310ac116974ccedd13 |

## Problem

You are designing a system to manage GPU credits. Each credit grant has a unique ID and is valid during a specific time window. Credit grants may overlap in time.

Because of network delays, events such as adding or consuming credits may **arrive and be processed out of order** with respect to their `timestamp`. At any time, you may query the system for the total available credits at a particular timestamp or attempt to consume credits at a specified time.

Implement the `CreditSystem` class:

* `CreditSystem()` Initializes the credit system.

* `void grantCredit(String id, int amount, int startTime, int expirationTime)`
  Adds a new credit grant identified by `id`, with `amount` units. The grant is active during the interval `[startTime, expirationTime)`, meaning it is valid at `startTime` and no longer valid at `expirationTime`. Credit grants may overlap.

* `void subtract(int amount, int timestamp)`
  Records a credit usage event at `timestamp`. When replaying events in chronological order, this usage must be deducted from grants that are active at `timestamp`, starting from the grants that expire the soonest.

* `int getBalance(int timestamp)`
  Returns the total available credits at `timestamp` after replaying all currently known grants and subtracting events in chronological order.
  If any subtract event at time `t <= timestamp` cannot be fully covered by the grants active at time `t`, return `-1` instead.

**Constraints:**

* No two operations (`grantCredit` or `subtract`) share the same `timestamp`.
* All grants, usage events, and queries may arrive in any order.
* The result of `getBalance` is based on all events known so far and may change after later calls.
* All `amount`, `startTime`, and `expirationTime` are in the range [0, 1000].

**Example:**

> **Input:**
> ["CreditSystem", "grantCredit", "getBalance", "grantCredit", "subtract", "subtract", "getBalance", "getBalance", "getBalance", "getBalance", "getBalance", "getBalance"]
> [[], ["a", 3, 10, 60], [10], ["b", 2, 20, 40], [1, 30], [3, 50], [10], [20], [30], [35], [40], [50]]
>
> **Output:**
> [null, null, 3, null, null, null, 3, 5, 4, 4, 3, 0]
>
> **Explanation:**
> - `CreditSystem cs = new CreditSystem();`
> - `cs.grantCredit("a", 3, 10, 60);` // Grants 3 credits for time [10, 59].
> - `cs.getBalance(10);` // Returns 3. 
> - `cs.grantCredit("b", 2, 20, 40);` // Grants 2 credits for time [20, 39].
> - `cs.subtract(1, 30);` // Consumes 1 credit at t=30, deducted from the earliest-expiring grant ("b").
> - `cs.subtract(3, 50);` // Consumes 3 credits at t=50, only grant "a" is available.
> - `cs.getBalance(10);` // Returns 3. Only grant "a" active at t = 10.
> - `cs.getBalance(20);` // Returns 5. Both "a" and "b" are active at t = 20.
> - `cs.getBalance(30);` // Returns 4. Only 1 credit has been consumed at t = 30.
> - `cs.getBalance(35);` // Returns 4. 
> - `cs.getBalance(40);` // Returns 3. Only "a" is active at t = 40.
> - `cs.getBalance(50);` // Returns 0. The remaining 3 credits are consumed.

## Signature

```java
public void grantCredit(String id, int amount, int startTime, int expirationTime)
public void subtract(int amount, int timestamp)
public int getBalance(int timestamp)
```

## Test cases

**Case 1**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "a"
Input:    amount = 3
Input:    startTime = 10
Input:    expirationTime = 60
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 3
# grantCredit
Input:    id = "b"
Input:    amount = 2
Input:    startTime = 20
Input:    expirationTime = 40
Expected: null
# subtract
Input:    amount = 1
Input:    timestamp = 30
Expected: null
# subtract
Input:    amount = 3
Input:    timestamp = 50
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 3
# getBalance
Input:    timestamp = 20
Expected: 5
# getBalance
Input:    timestamp = 30
Expected: 4
# getBalance
Input:    timestamp = 35
Expected: 4
# getBalance
Input:    timestamp = 40
Expected: 3
# getBalance
Input:    timestamp = 50
Expected: 0
```

**Case 2**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 1
Input:    timestamp = 30
Expected: null
# getBalance
Input:    timestamp = 30
Expected: -1
# grantCredit
Input:    id = "a"
Input:    amount = 2
Input:    startTime = 10
Input:    expirationTime = 100
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 2
# getBalance
Input:    timestamp = 20
Expected: 2
# getBalance
Input:    timestamp = 30
Expected: 1
# getBalance
Input:    timestamp = 100
Expected: 0
```

**Case 3**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 1
Input:    timestamp = 30
Expected: null
# getBalance
Input:    timestamp = 30
Expected: -1
# grantCredit
Input:    id = "a"
Input:    amount = 1
Input:    startTime = 10
Input:    expirationTime = 100
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 1
# getBalance
Input:    timestamp = 20
Expected: 1
# getBalance
Input:    timestamp = 30
Expected: 0
```

**Case 4**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "x"
Input:    amount = 10
Input:    startTime = 0
Input:    expirationTime = 50
Expected: null
# grantCredit
Input:    id = "y"
Input:    amount = 8
Input:    startTime = 10
Input:    expirationTime = 40
Expected: null
# subtract
Input:    amount = 3
Input:    timestamp = 15
Expected: null
# grantCredit
Input:    id = "z"
Input:    amount = 5
Input:    startTime = 20
Input:    expirationTime = 60
Expected: null
# subtract
Input:    amount = 7
Input:    timestamp = 25
Expected: null
# grantCredit
Input:    id = "w"
Input:    amount = 6
Input:    startTime = 5
Input:    expirationTime = 35
Expected: null
# subtract
Input:    amount = 4
Input:    timestamp = 30
Expected: null
# subtract
Input:    amount = 2
Input:    timestamp = 45
Expected: null
# getBalance
Input:    timestamp = 5
Expected: 16
# getBalance
Input:    timestamp = 15
Expected: 21
# getBalance
Input:    timestamp = 25
Expected: 19
# getBalance
Input:    timestamp = 30
Expected: 15
# getBalance
Input:    timestamp = 40
Expected: 15
# getBalance
Input:    timestamp = 45
Expected: 13
# getBalance
Input:    timestamp = 55
Expected: 5
```

**Case 5**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 8
Input:    timestamp = 25
Expected: null
# grantCredit
Input:    id = "X"
Input:    amount = 5
Input:    startTime = 10
Input:    expirationTime = 30
Expected: null
# grantCredit
Input:    id = "Y"
Input:    amount = 10
Input:    startTime = 20
Input:    expirationTime = 50
Expected: null
# getBalance
Input:    timestamp = 25
Expected: 7
# grantCredit
Input:    id = "Z"
Input:    amount = 4
Input:    startTime = 0
Input:    expirationTime = 60
Expected: null
# getBalance
Input:    timestamp = 25
Expected: 11
# subtract
Input:    amount = 6
Input:    timestamp = 30
Expected: null
# getBalance
Input:    timestamp = 30
Expected: 5
# getBalance
Input:    timestamp = 50
Expected: 4
```

**Case 6**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "S"
Input:    amount = 3
Input:    startTime = 5
Input:    expirationTime = 6
Expected: null
# subtract
Input:    amount = 2
Input:    timestamp = 5
Expected: null
# getBalance
Input:    timestamp = 4
Expected: 0
# getBalance
Input:    timestamp = 5
Expected: 1
# getBalance
Input:    timestamp = 6
Expected: 0
```

**Case 7**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "G1"
Input:    amount = 2
Input:    startTime = 0
Input:    expirationTime = 3
Expected: null
# grantCredit
Input:    id = "G2"
Input:    amount = 3
Input:    startTime = 1
Input:    expirationTime = 5
Expected: null
# grantCredit
Input:    id = "G3"
Input:    amount = 4
Input:    startTime = 2
Input:    expirationTime = 6
Expected: null
# subtract
Input:    amount = 5
Input:    timestamp = 2
Expected: null
# getBalance
Input:    timestamp = 2
Expected: 4
# subtract
Input:    amount = 3
Input:    timestamp = 4
Expected: null
# getBalance
Input:    timestamp = 4
Expected: 1
# getBalance
Input:    timestamp = 6
Expected: 0
```

**Case 8**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "a"
Input:    amount = 1
Input:    startTime = 1
Input:    expirationTime = 4
Expected: null
# subtract
Input:    amount = 2
Input:    timestamp = 2
Expected: null
# getBalance
Input:    timestamp = 2
Expected: -1
# grantCredit
Input:    id = "c"
Input:    amount = 3
Input:    startTime = 3
Input:    expirationTime = 5
Expected: null
# getBalance
Input:    timestamp = 3
Expected: -1
```
