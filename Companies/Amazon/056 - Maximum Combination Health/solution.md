# Maximum Combination Health

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/676efae4b2c9d428b406a286/practice?questionId=676efc4fb2c9d428b406a287 |

## Problem

A futuristic research facility is racing to develop cutting-edge artificial intelligence, "AURA", which requires a carefully balanced ecosystem of computing power. The facility has acquired a collection of `n` advanced servers, each with a unique **health rating** and belonging to a specific **model series**. The AI core, however, can only harmonize with a limited diversity of server models at once due to compatibility constraints.

To stabilize AURA's neural matrix, your engineering team must choose a subset of servers for installation. Your goal is to select servers of **at most** `k` different model series to **maximize** the combined health rating of all active servers. Note that every server's health rating contributes to the system's reliability, but introducing too many models will destabilize AURA's learning algorithms.

Given two integer arrays `health` and `serverType`, and an integer `k`, return the maximum possible sum of health ratings for any group of servers using **no more than k distinct model series**.

**Constraints:**
- 1 <= `k` <= `n` <= `$$10^3$$`
- 1 <= `health[i]` <= `$$10^5$$`
- 1 <= `serverType[i]` <= `n`

**Example 1:**
> **Input:** health = [1, 3, 1, 5, 3, 2, 4], serverType = [1, 2, 1, 3, 1, 4, 5], k = 3
> **Output:** 14
> **Explanation:**
> - Type 1 total health: 1 + 1 + 3 = 5.
> - Type 2 total health: 3.
> - Type 3 total health: 5.
> - Type 4 total health: 2.
> - Type 5 total health: 4.
>
>  With k = 3, selecting type 1, type 3, and type 5 yields the maximum health sum of 5 + 5 + 4 = 14.

**Example 2:**
> **Input:** health = [1, 2, 3, 10, 10], serverType = [3, 3, 1, 2, 5], k = 2
**Output:** 20

**Example 3:**
> **Input:** health = [4, 5, 5, 6], serverType = [1, 2, 1, 2], k = 1
**Output:** 11

## 推荐算法

**按型号求和，再用大根堆取最大的 k 组**

限制的是型号数，不是机器数。所有健康值均为正，一旦选中某个型号，纳入它的全部机器只会更好。若有未选型号的总和高于已选型号，直接交换就能提高答案。

机器数 n，型号数 t，取出 r = min(k, t) 组。哈希分组平均用时 O(n)，逐项入堆并取出共需时间 O((t + r) log(t + 1))，空间 O(t)。

## 伪代码

```text
为每个型号建立健康值总和，初值为 0
依次把每台机器的健康值加到所属型号
把各型号的总和放入大根堆，答案设为 0
最多重复 k 次，若堆空就提前结束
    取出当前最大的型号总和并加到答案
返回累计健康值
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int getMaximumSum(int[] health, int[] serverType, int k) {
        // Create a map to hold the sum of health values for each server type
        Map<Integer, Integer> typeHealthMap = new HashMap<>();

        // Calculate the total health for each server type
        for (int i = 0; i < health.length; i++) {
            typeHealthMap.put(serverType[i], typeHealthMap.getOrDefault(serverType[i], 0) + health[i]);
        }

        // Use a priority queue to get the top k maximum sums
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(typeHealthMap.values());

        // Sum the top k health values
        int maxSum = 0;
        for (int i = 0; i < k && !maxHeap.isEmpty(); i++) {
            maxSum += maxHeap.poll();
        }

        return maxSum;

     }
}
```

## Signature

```java
public int getMaximumSum(int[] health, int[] serverType, int k)
```

## Test cases

**Case 1**

```
Input:    health = [1, 3, 1, 5, 3, 2, 4]
Input:    serverType = [1, 2, 1, 3, 1, 4, 5]
Input:    k = 3
Expected: 14
```

**Case 2**

```
Input:    health = [1, 2, 3, 10, 10]
Input:    serverType = [3, 3, 1, 2, 5]
Input:    k = 2
Expected: 20
```

**Case 3**

```
Input:    health = [4, 5, 5, 6]
Input:    serverType = [1, 2, 1, 2]
Input:    k = 1
Expected: 11
```

**Case 4**

```
Input:    health = [7, 8, 9, 10, 11]
Input:    serverType = [1, 1, 2, 2, 3]
Input:    k = 3
Expected: 45
```

**Case 5**

```
Input:    health = [5, 15, 10, 20, 25]
Input:    serverType = [1, 2, 1, 3, 3]
Input:    k = 2
Expected: 60
```
