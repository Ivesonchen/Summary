# Max Fly Distance

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67fd53c9d2adf72ba62b0ec7/practice?questionId=67fd5511d2adf72ba62b0ec8 |

## Problem

Given an array `arr`, where each element represents the distance you can fly on the `$$i^{\text{th}}$$` day. You start with `k` units of energy, which is also your maximum energy capacity. Each day, you can either:
- **Fly**: Use 1 unit of energy to fly `arr[i]` distance.
- **Rest**: Recover 1 unit of energy, up to the maximum of `k`.

Determine the **maximum** total distance you can fly over all days.

**Constraints:**
- 1 <= `arr.length` <= 1000
- 1 <=  `arr[i]` <= 1000
- 1 <= `k` <= 100

**Example 1:**
> **Input:** arr = [5, 2, 8, 4, 3], k = 2
> **Output:** 17
> **Explanation:** The maximum fly distance is achieved by:
> - Day 0: Fly (energy 2 → 1, distance = 5)
> - Day 1: Rest (energy 1 → 2, distance = 5)
> - Day 2: Fly (energy 2 → 1, distance = 5 + 8 = 13)
> - Day 3: Fly (energy 1 → 0, distance = 13 + 4 = 17)
> - Day 4: Rest (energy 0 → 1, distance = 17)

**Example 2:**
> **Input:** arr = [1, 2, 3, 4, 5], k = 3
> **Output:** 13

**Example 3:**
> **Input:** arr = [[10,1,1,10],2], k = 2
> **Output:** 21

## 推荐算法

**按天和剩余能量做飞行与休息的动态规划**

同一天结束后，如果能量相同，之前飞得更远的方案一定不差。满能量 k 出发可以执行任意较低初始能量能完成的动作，因此表里其余位置用零作初值也不会抬高最终答案。最后不要求用完能量。

有 n 天，能量上限为 k。时间 O(nk)，保存各天各能量的最远距离需 O(nk) 空间。

## 伪代码

```text
把第 0 天的距离都置零，满能量起点对应第 k 列
按天读取当天可飞的距离
    对每个剩余能量 e，取出此前的最远距离
        若休息，距离不变，用它更新下一天能量为 min(k, e + 1) 的格子
        若 e 大于零，还可加上今天的航程，更新下一天能量为 e − 1 的格子
        多条路径到达同一格，只保留较大的距离
返回最后一行中的最大值
```

## Solution

```java
public class Solution {

  public int maxFlyDistance(int[] arr, int k) {
    int n = arr.length;
    int[][] dp = new int[n + 1][k + 1];

    // dp[i][e]: max distance on day i with e energy
    for (int day = 0; day < n; day++) {
      for (int energy = 0; energy <= k; energy++) {
        // Case 1: Rest
        int restEnergy = Math.min(k, energy + 1);
        dp[day + 1][restEnergy] = Math.max(dp[day + 1][restEnergy], dp[day][energy]);

        // Case 2: Fly
        if (energy > 0) {
          int flyEnergy = energy - 1;
          dp[day + 1][flyEnergy] = Math.max(dp[day + 1][flyEnergy], dp[day][energy] + arr[day]);
        }
      }
    }

    // Get max distance on final day across all energy levels
    int max = 0;
    for (int e = 0; e <= k; e++) {
      max = Math.max(max, dp[n][e]);
    }

    return max;
  }
}
```

## Signature

```java
public int maxFlyDistance(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [5, 2, 8, 4, 3]
Input:    k = 2
Expected: 17
```

**Case 2**

```
Input:    arr = [1, 2, 3, 4, 5]
Input:    k = 3
Expected: 13
```

**Case 3**

```
Input:    arr = [10, 1, 1, 10]
Input:    k = 2
Expected: 21
```

**Case 4**

```
Input:    arr = [10, 1, 1, 10, 1, 1, 10]
Input:    k = 2
Expected: 31
```

**Case 5**

```
Input:    arr = [5, 0, 10, 5]
Input:    k = 1
Expected: 15
```
