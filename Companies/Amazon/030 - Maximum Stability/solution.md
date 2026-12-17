# Maximum Stability

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | SORTING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a5725db571d6ff0a4bd239/practice?questionId=67a574f4b571d6ff0a4bd23a |

## Problem

A company provides a range of servers to meet the deployment needs of its clients. A client wants to choose a set of servers to deploy their application. Each server is associated with an availability factor and a reliability factor.

The client defines the stability of a set of servers as **the minimum availability amongst the servers multiplied by the sum of reliabilities of all the servers**.

Given two arrays of integers: `availability`, and `reliability` where the `availability[i]` and `reliability[i]` represent the availability and reliability factors of the `$$i^{\text{th}}$$` server, find the maximum possible stability of any subset of servers.


**Constraints**
- `$$1 ≤ n ≤ 10^5$$`
- 1 ≤ `reliability[i]`, `availability[i]` ≤ `$$10^6$$`
- It is guaranteed that the lengths of reliability and availability are the same.

**Example 1:**
> **Input:** reliability = [1, 2, 2], availability = [1, 1, 3]
> **Output:** 6
> **Explanation:**
The possible subsets of servers are:
>| Indices  | Stability |
>|----------|----------|
>| [0]      | 1 * 1 = 1 |
>| [1]      | 1 * 2 = 2 |
>| [2]      | 3 * 2 = 6 |
>| [0, 1]   | min(1, 1) * (1 + 2) = 3 |
>| [0, 2]   | min(1, 3) * (1 + 2) = 3 |
>| [1, 2]   | min(1, 3) * (2 + 2) = 4 |
>| [0, 1, 2]| min(1, 1, 3) * (1 + 2 + 2) = 5 |
>
> So the answer is maximum stability for the set of index [2], answer = 6.

**Example 2:**
> **Input:** reliability = [5], availability = [10]
> **Output:** 50

**Example 3:**
> **Input:** reliability = [3, 6], availability = [4, 2]
> **Output:** 18

## 推荐算法

**按可用性降序扫描，枚举集合的最低可用性**

一旦规定最低可用性，满足门槛的每个正可靠性值都应该计入。按门槛从高到低依次加入设备，当前值就是这组中的最低可用性。相同门槛下最后一次更新自然涵盖所有并列项。

时间 O(n log n)，空间 O(n)。题目上限可能产生 10¹⁷ 量级的结果，用 long 计算，超出 int 时使用 maximumExact。

## 伪代码

```text
把每台设备的可靠性与可用性配对，按可用性降序排序
可靠性累计值和最大稳定性都从 0 开始
逐台加入设备，将其可靠性加到累计值
    当前候选 ← 当前可用性 × 已加入设备的可靠性总和
    若候选更大，就替换最大稳定性
返回扫描得到的最大值
```

## Solution

```java
import java.util.*;

class Solution {
    public int maximumStability(int[] reliability, int[] availability) {
        return Math.toIntExact(maximumExact(reliability, availability));
    }

    public long maximumExact(int[] reliability, int[] availability) {
        int n = reliability.length;
        int[][] nodes = new int[n][2];
        for (int i = 0; i < n; i++) {
            nodes[i][0] = reliability[i];
            nodes[i][1] = availability[i];
        }
        Arrays.sort(nodes, (a, b) -> Integer.compare(b[1], a[1]));
        long sum = 0, best = 0;
        for (int[] node : nodes) {
            sum += node[0];
            best = Math.max(best, sum * node[1]);
        }
        return best;
    }
}
```

## Signature

```java
public int maximumStability(int[] reliability, int[] availability)
```

## Test cases

**Case 1**

```
Input:    reliability = [1, 2, 2]
Input:    availability = [1, 1, 3]
Expected: 6
```

**Case 2**

```
Input:    reliability = [5]
Input:    availability = [10]
Expected: 50
```

**Case 3**

```
Input:    reliability = [3, 6]
Input:    availability = [4, 2]
Expected: 18
```

**Case 4**

```
Input:    reliability = [2, 3, 1, 4]
Input:    availability = [3, 2, 5, 1]
Expected: 12
```

**Case 5**

```
Input:    reliability = [10, 5, 7, 6, 12]
Input:    availability = [4, 8, 3, 9, 5]
Expected: 132
```

**Case 6**

```
Input:    reliability = [5, 3, 9, 10, 2, 8]
Input:    availability = [6, 7, 4, 2, 11, 5]
Expected: 108
```

**Case 7**

```
Input:    reliability = [4, 7, 6, 8, 10, 3, 9]
Input:    availability = [8, 5, 7, 6, 4, 9, 3]
Expected: 152
```
