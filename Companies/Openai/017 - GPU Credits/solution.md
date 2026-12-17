# GPU Credits

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69117144869dd6a56c434053/practice?questionId=69117148869dd6a56c434054 |

## Problem

You are designing a system to manage GPU credits. Each credit grant has a unique ID and is valid during a specific time window. Credit grants may overlap in time.

Because of network delays, events such as adding or consuming credits may **arrive and be processed out of order** with respect to their `timestamp`. At any time, you may query the system for the total available credits at a particular timestamp or attempt to revoke credits at a specified time.

Implement the `CreditSystem` class:

* `CreditSystem()` Initializes the credit system.

* `void grantCredit(String id, int amount, int startTime, int expirationTime)`   Adds a new credit grant identified by `id`, with `amount` units. The credit is active for **all times** in the interval `[startTime, expirationTime - 1]` inclusively.

* `void subtract(int amount, int timestamp)` Revoke `amount` credits from all currently available credits at the specified `timestamp` only.  This operation **does not** affect any available credit in the future timestamp.

* `int getBalance(int timestamp)`  Returns the number of credits available at the given `timestamp`. If usage at the given time exceeds the total available credits, return `-1`.

**Constraints:**

* No two operations (`grantCredit` or `subtract`) share the same `timestamp`.
* All grants, usage events, and queries may arrive in any order.
* All `amount`, `startTime`, and `expirationTime` are in the range [0, 1000].

**Example:**

> **Input:**
> ["CreditSystem", "grantCredit", "getBalance", "grantCredit", "subtract", "subtract", "getBalance", "getBalance", "getBalance", "getBalance", "getBalance", "getBalance"]
> [[], ["a", 3, 10, 60], [10], ["b", 2, 20, 40], [1, 30], [3, 50], [10], [20], [30], [35], [40], [50]]
>
> **Output:**
> [null, null, 3, null, null, null, 3, 5, 4, 5, 3, 0]
>
> **Explanation:**
> - `CreditSystem cs = new CreditSystem();`
> - `cs.grantCredit("a", 3, 10, 60);` // Grants 3 credits for time [10, 59].
> - `cs.getBalance(10);` // Returns 3.
> - `cs.grantCredit("b", 2, 20, 40);` // Grants 2 credits for time [20, 39].
> - `cs.subtract(1, 30);` // Revoke 1 credit at t = 30.
> - `cs.subtract(3, 50);` // Revoke 3 credits at t = 50.
> - `cs.getBalance(10);` // Returns 3. Only grant "a" active at t = 10.
> - `cs.getBalance(20);` // Returns 5. Both "a" and "b" are active at t = 20.
> - `cs.getBalance(30);` // Returns 4. Only 1 credit was revoked at t = 30.
> - `cs.getBalance(35);` // Returns 5. Both "a" and "b" are active at t = 35.
> - `cs.getBalance(40);` // Returns 3. Only "a" is active at t = 40.
> - `cs.getBalance(50);` // Returns 0. The remaining 3 credits are revoked.

## 推荐算法

**用时间差分记录有效额度，只扣查询时刻的用量**

每笔发放覆盖一个左闭右开的区间，起点加、到期点减，前缀和就等于当前有效总额。本题的扣款只作用于指定时刻，因此要单独存放，不能写进会影响后续时刻的差分表。

设不同的发放边界有 d 个，扣款时刻有 u 个。发放时间 O(log(d+2))，扣款平均时间 O(1)，查询遍历边界并逐键回查有序表，最坏时间 O(d log(d+2)+1)，空间 O(d+u)。

## 伪代码

```text
初始化有序的额度变化表和按时间查找的用量表
发放时，在开始时刻累加金额，在到期时刻减去同额
扣款时只增加该时刻的用量
查询 t 时遍历变化表，把时刻不大于 t 的变化量相加
    取 t 本身的用量，没有记录就取 0
    若用量超过有效总额，返回 −1，否则返回两者之差
```

## Solution

```java
import java.util.*;
import java.math.*;

class CreditSystem {
    private TreeMap<Integer, Integer> diffMap;
    private Map<Integer, Integer> subMap;

    public CreditSystem() {
        this.diffMap = new TreeMap<>();
        this.subMap = new HashMap<>();
    }

    public void grantCredit(String id, int amount, int startTime, int expirationTime) {
        diffAdd(startTime, amount);
        diffAdd(expirationTime, -amount);
    }

    public void subtract(int amount, int timestamp) {
        int current = subMap.get(timestamp) == null ? 0 : subMap.get(timestamp);
        subMap.put(timestamp, current + amount);
    }

    public int getBalance(int timestamp) {
        int grants = prefixSum(timestamp);
        int usageAtTime = subMap.getOrDefault(timestamp, 0);

        if (usageAtTime > grants) {
            return -1;
        }

        return grants - usageAtTime;

    }

    private void diffAdd(int time, int delta) {
        int current = diffMap.get(time) == null ? 0 : diffMap.get(time);
        diffMap.put(time, current + delta);
    }

    private int prefixSum(int time) {
        int sum = 0;

        // Sum all deltas at times <= time
        for (int t : diffMap.keySet()) {
            if (t <= time) {
                sum += diffMap.get(t);
            }
        }
        return sum;
    }
}
```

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
Expected: 5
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
Expected: 22
# getBalance
Input:    timestamp = 30
Expected: 25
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
# grantCredit
Input:    id = "a"
Input:    amount = 15
Input:    startTime = 0
Input:    expirationTime = 100
Expected: null
# subtract
Input:    amount = 5
Input:    timestamp = 20
Expected: null
# grantCredit
Input:    id = "b"
Input:    amount = 12
Input:    startTime = 10
Input:    expirationTime = 80
Expected: null
# subtract
Input:    amount = 8
Input:    timestamp = 35
Expected: null
# grantCredit
Input:    id = "c"
Input:    amount = 7
Input:    startTime = 25
Input:    expirationTime = 70
Expected: null
# subtract
Input:    amount = 6
Input:    timestamp = 50
Expected: null
# grantCredit
Input:    id = "d"
Input:    amount = 9
Input:    startTime = 15
Input:    expirationTime = 55
Expected: null
# subtract
Input:    amount = 10
Input:    timestamp = 40
Expected: null
# subtract
Input:    amount = 3
Input:    timestamp = 65
Expected: null
# grantCredit
Input:    id = "e"
Input:    amount = 4
Input:    startTime = 30
Input:    expirationTime = 90
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 27
# getBalance
Input:    timestamp = 20
Expected: 31
# getBalance
Input:    timestamp = 35
Expected: 39
# getBalance
Input:    timestamp = 40
Expected: 37
# getBalance
Input:    timestamp = 50
Expected: 41
# getBalance
Input:    timestamp = 65
Expected: 35
# getBalance
Input:    timestamp = 85
Expected: 19
```

**Case 6**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 7
Input:    timestamp = 5
Expected: null
# getBalance
Input:    timestamp = 5
Expected: -1
# grantCredit
Input:    id = "a"
Input:    amount = 10
Input:    startTime = 0
Input:    expirationTime = 5
Expected: null
# getBalance
Input:    timestamp = 5
Expected: -1
# grantCredit
Input:    id = "b"
Input:    amount = 3
Input:    startTime = 6
Input:    expirationTime = 10
Expected: null
# getBalance
Input:    timestamp = 5
Expected: -1
# grantCredit
Input:    id = "c"
Input:    amount = 7
Input:    startTime = 5
Input:    expirationTime = 6
Expected: null
# getBalance
Input:    timestamp = 5
Expected: 0
```

**Case 7**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "a"
Input:    amount = 2
Input:    startTime = 0
Input:    expirationTime = 10
Expected: null
# subtract
Input:    amount = 5
Input:    timestamp = 3
Expected: null
# getBalance
Input:    timestamp = 3
Expected: -1
# getBalance
Input:    timestamp = 9
Expected: 2
# grantCredit
Input:    id = "b"
Input:    amount = 10
Input:    startTime = 10
Input:    expirationTime = 20
Expected: null
# getBalance
Input:    timestamp = 3
Expected: -1
```
