# Unequal Elements

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/686add4bf56e0403f35f23d1/practice?questionId=686b0a7af56e0403f35f23ee |

## Problem

You are given an integer array `elements`. You may select any subsequence (i.e., delete zero or more elements without changing the order of the remaining elements).

Return the **maximum** possible length of a subsequence such that there are **at most** `k` adjacent pairs with different values. In other words, for a subsequence `[x₀, x₁, …, xₘ₋₁]`, the number of indices `i` with `0 ≤ i < m - 1` and `xᵢ ≠ xᵢ₊₁` must be at most `k`.

**Constraints:**
* 1 ≤ elements.length ≤ 10³
* 1 ≤ `k` ≤ elements.length
* 1 ≤ elements[i] ≤ 10⁹

**Example 1:**
> **Input:** elements = [1, 1, 2, 3, 2, 1], k = 2
> **Output:** 5
> **Explanation:** The longest valid subsequence is [1, 1, 2, 2, 1] and it has exactly two unequal adjacencies: [1, 2] and [2, 1].

**Example 2:**
> **Input:** elements = [1, 2, 3, 3, 4, 3, 2, 2, 2, 1, 1], k = 2
> **Output:** 8

**Example 3:**
> **Input:** elements = [5, 5, 5, 5, 5], k = 0
> **Output:** 5

## 推荐算法

**按可用变化次数和末尾值分组，倒序更新最长子序列**

要判断再接一个数是否产生新的不等相邻对，只需知道原序列的末尾。末尾相同可以直接延长，末尾不同时需要多用一次变化额度。每个额度与末尾组合只保留最长候选，从大额度向下更新，避免当前元素接到自己后面。

设有 n 个数、u 个不同值、最多变化 k 次。每次跨值转移最多扫描 u 项，平均时间上界 O(n(k+1)u)，空间 O((k+1)u)。

## 伪代码

```text
为额度 0 到 k 各建一张「末尾值 → 最长候选长度」表
空输入返回 0，否则把首元素作为长度为 1 的候选放入零额度表
按原顺序处理其余元素 x
    从 k 倒推到 0，设当前额度为 t
        取本表中以 x 结尾的长度加 1，没找到就从单独的 x 开始
        若 t 大于 0，扫描 t−1 表中末尾不是 x 的候选，取最长者加 1
        用两种接法中可得的最大长度更新本表的 x 和该额度的最好成绩
返回所有额度中出现过的最大长度
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findMaxLength(List<Double> elements, int k) {
        if (elements == null || elements.isEmpty()) {
            return 0;
        }

        // For each transition count, maintain the best length ending with each element
        List<Map<Double, Integer>> dp = new ArrayList<>();
        for (int i = 0; i <= k; i++) {
            dp.add(new HashMap<>());
        }

        dp.get(0).put(elements.get(0), 1);

        // Track best lengths for quick access
        int[] bestLengths = new int[k + 1];
        Arrays.fill(bestLengths, 1);

        for (int i = 1; i < elements.size(); i++) {
            double currElement = elements.get(i);

            for (int t = k; t >= 0; t--) {
                // Extend existing sequence with same element
                int sameLength = dp.get(t).getOrDefault(currElement, 0) + 1;

                // Create transition from previous level
                int transitionLength;
                if (t == 0) {
                    transitionLength = 1;
                } else {
                    // Find best length from t-1 that doesn't end with currElement
                    int maxPrev = 0;
                    for (Map.Entry<Double, Integer> e : dp.get(t - 1).entrySet()) {
                        if (e.getKey() != currElement) {
                            maxPrev = Math.max(maxPrev, e.getValue());
                        }
                    }
                    transitionLength = maxPrev + 1;
                }

                int newLength = Math.max(sameLength, transitionLength);

                if (newLength > dp.get(t).getOrDefault(currElement, 0)) {
                    dp.get(t).put(currElement, newLength);
                    bestLengths[t] = Math.max(bestLengths[t], newLength);
                }
            }
        }

        // Return the best across all transition counts
        int result = 0;
        for (int len : bestLengths) {
            result = Math.max(result, len);
        }
        return result;
    }
}
```

## Signature

```java
public int findMaxLength(List<Double> elements, int k)
```

## Test cases

**Case 1**

```
Input:    elements = [1, 1, 2, 3, 2, 1]
Input:    k = 2
Expected: 5
```

**Case 2**

```
Input:    elements = [1, 2, 3, 3, 4, 3, 2, 2, 2, 1, 1]
Input:    k = 2
Expected: 8
```

**Case 3**

```
Input:    elements = [5, 5, 5, 5, 5]
Input:    k = 0
Expected: 5
```

**Case 4**

```
Input:    elements = [1, 2, 1, 2, 1, 2, 1]
Input:    k = 6
Expected: 7
```

**Case 5**

```
Input:    elements = [3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5]
Input:    k = 3
Expected: 6
```
