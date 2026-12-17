# Make Power Non-decreasing

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/678738d8e20f8f324213c299/practice?questionId=67873a44e20f8f324213c29a |

## Problem

A cloud provider uses *n* servers to run a scalable application. We need the servers’ computational powers to be arranged in non-decreasing order. To achieve this, we can repeatedly pick any **contiguous** range of servers and increase each one’s power by some amount *x*. The goal is to make their powers non-decreasing while minimizing the total sum of all *x* values used. Return the minimal sum of increased power for all servers.

**Constraints:**

-  1 ≤ n ≤ `$$10^5$$`
- 1 ≤ `power[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** power = [3, 4, 1, 6, 2]
> **Output:** 7
> **Explanation:** Add 3 units to the subarray from Index 2 to Index 4 and 4 units to the subarray from Index 4 to Index 4. The final computational power arrangement becomes [3, 4, 4, 9, 9]. The sum is 3 + 4 = 7.

**Example 2:**
> **Input:** power = [1, 2, 3]
> **Output:** 0
> **Explanation:** The array is already non-decreasing, so no increments are needed.

**Example 3:**
> **Input:** power = [5, 3, 3, 2]
> **Output:** 3

## 推荐算法

**对所有相邻位置的正下降量求和**

给一段区间加 x，只能在它的左边界弥补最多 x 的下降，区间内部的相邻差值不变。每个下降都要付费。遇到下降就把整个后缀抬高相应数值，恰好达到这个下界，不必真的改数组。

服务器数为 n，时间 O(n)，辅助空间 O(1)。用 long 累加，若结果超出原接口 int 的范围则抛出 ArithmeticException。

## 伪代码

```text
把总费用设为 0
从第二台服务器开始，逐对比较原数组中的相邻功率
    计算落差 = 前一台功率 − 当前功率
    仅当落差为正时，把它加到总费用中
检查总费用能用 int 表示后返回
```

## Solution

```java
class Solution {
    public int makePowerNonDecreasing(int[] power) {
        long cost = 0;
        for (int i = 1; i < power.length; i++) {
            long drop = (long) power[i - 1] - power[i];
            if (drop > 0) cost += drop;
        }
        return Math.toIntExact(cost);
    }
}
```

## Signature

```java
public int makePowerNonDecreasing(int[] power)
```

## Test cases

**Case 1**

```
Input:    power = [3, 4, 1, 6, 2]
Expected: 7
```

**Case 2**

```
Input:    power = [1, 2, 3]
Expected: 0
```

**Case 3**

```
Input:    power = [5, 3, 3, 2]
Expected: 3
```

**Case 4**

```
Input:    power = [1, 100, 1]
Expected: 99
```

**Case 5**

```
Input:    power = [3, 5, 2, 4, 6]
Expected: 3
```

**Case 6**

```
Input:    power = [10, 9, 8, 7]
Expected: 3
```

**Case 7**

```
Input:    power = [3, 5, 2, 6, 1]
Expected: 8
```
