# Minimum Starting Battery Level

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67d887151989183df53824ff/practice?questionId=67d88d261989183df5382503 |

## Problem

A data center needs to process a queue of computational tasks sequentially. The energy consumption for these tasks is strictly defined. The rules for the processing sequence are as follows:

  * The system consumes `usage[i]` units of energy to complete task `i`.
  * The system's battery level must remain strictly greater than `0` at all times to prevent a shutdown.
  * The system is equipped with a single **smart backup generator**. You can choose to activate this generator for **exactly one task**.
  * When activated for a task, the generator mitigates the drain by `usage[i]` or `maxRecovery`, whichever is smaller. (It effectively reduces the cost of that one task).
Determine the **minimum** starting battery capacity required to complete all tasks without the system shutting down.

**Constraints:**
- 1 ≤ `usage.length` ≤ `$$10^5$$`
- 1 ≤ `maxRecovery ` ≤ `$${10^9}$$`
- 1 ≤ `usage[i]` ≤ `$$10^9$$`

**Example 1:**

> **Input:** usage = [1, 2, 3], maxRecovery = 4
> **Output:** 4
> **Explanation:**
> The optimal strategy is to use the backup generator on the third task (cost 3).
>
> 1.  Start with 4 units of battery.
> 2.  Task 1 (cost 1): 4 - 1 = 3 remaining.
> 3.  Task 2 (cost 2): 3 - 2 = 1 remaining.
> 4.  Task 3 (cost 3): The generator covers min(3, 4) = 3. Remaining: 1.
>
> Using the backup generator in any other round results in a higher initial battery level required.

**Example 2:**

> **Input:** usage = [1, 2, 3], maxRecovery = 1
> **Output:** 6

**Example 3:**

> **Input:** usage = [5, 5, 5], maxRecovery = 5
> **Output:** 11

## 推荐算法

**把唯一一次减免用在消耗最大的任务上**

减免不会超过该任务的消耗，所以电量一路只会下降，最后的余额就是最低值。只需让总消耗尽可能小，再额外保留一格电量，才能满足严格大于零的要求。

时间 O(n)，额外空间 O(1)，总消耗用 long 累计。

## 伪代码

```text
从第一个任务到最后一个任务，累计全部消耗
同时记住遇到的最大单次消耗
能节省的电量 ← 最大单次消耗和恢复上限中较小者
最低起始电量 ← 总消耗 − 节省量 + 1
返回最低起始电量
```

## Solution

```java
import java.util.*;

class Solution {
    public long minimumStartingLevel(int[] usage, int maxRecovery) {
        long totalUsage = 0;
        int maxTaskCost = 0;

        for (int cost : usage) {
            totalUsage += cost;
            maxTaskCost = Math.max(maxTaskCost, cost);
        }

        // The generator is most effective on the task with the highest cost.
        long savedEnergy = Math.min(maxTaskCost, maxRecovery);

        // Minimum Battery = Total Energy Needed - Energy Saved + 1 (to keep battery > 0)
        return totalUsage - savedEnergy + 1;
    }
}
```

## Signature

```java
public int minimumStartingLevel(int[] power, int armor)
```

## Test cases

**Case 1**

```
Input:    power = [1, 2, 3]
Input:    armor = 4
Expected: 4
```

**Case 2**

```
Input:    power = [1, 2, 3]
Input:    armor = 1
Expected: 6
```

**Case 3**

```
Input:    power = [5, 5, 5]
Input:    armor = 5
Expected: 11
```

**Case 4**

```
Input:    power = [10]
Input:    armor = 5
Expected: 6
```

**Case 5**

```
Input:    power = [3, 4, 2]
Input:    armor = 10
Expected: 6
```

**Case 6**

```
Input:    power = [8, 5, 3, 10, 5, 4, 1]
Input:    armor = 7
Expected: 30
```

**Case 7**

```
Input:    power = [1000000000, 500000000]
Input:    armor = 750000000
Expected: 750000001
```

**Case 8**

```
Input:    power = [2, 3, 4]
Input:    armor = 0
Expected: 10
```

**Case 9**

```
Input:    power = [3, 6, 2, 1]
Input:    armor = 6
Expected: 7
```

**Case 10**

```
Input:    power = [5, 5, 5, 10, 5]
Input:    armor = 8
Expected: 23
```

**Case 11**

```
Input:    power = [1, 2, 6, 7]
Input:    armor = 5
Expected: 12
```

**Case 12**

```
Input:    power = [1, 2, 3]
Input:    armor = 1
Expected: 6
```
