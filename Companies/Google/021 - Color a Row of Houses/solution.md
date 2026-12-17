# Color a Row of Houses

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/6818cc0233adaac2299bc9f0/practice?questionId=6818d209aa9eb23a3dba07f0 |

## Problem

A builder has a project to repaint a row of houses on a street. Determine the number of ways to paint a row of `n` houses using `k` available colors (represented by integers `0` to `k - 1`). The painting must follow two rules:

- No two adjacent houses can have the same color.
- The color of the first house (`firstHouseColor`) and the color of the last house (`lastHouseColor`) are fixed and provided as input.

Calculate the total number of **distinct** ways to color the houses from index `1` to `n - 2` (the intermediate houses) while adhering to these rules. Return `0` if no valid coloring exists.

**Constraints:**
- 1 <= `n` <= 10
- 1 <= `k` <= 10
- `k` <= `n`

**Example 1:**
> **Input:** n = 4, k = 3, firstHouseColor = 0, lastHouseColor = 2
> **Output:** 3
> **Explanation:** Given houses H₀, H₁, H₂, H₃ and available colors [0, 1, 2], where H₀ is fixed as color 0 and H₃ is fixed as color 2, the valid ways to paint the houses are [0, 1, 0, 2], [0, 2, 0, 2], and [0, 2, 1, 2].

**Example 2:**
> **Input:** n = 5, k = 3, firstHouseColor = 1, lastHouseColor= 1
> **Output:** 6

**Example 3:**
> **Input:** n = 3, k = 2, firstHouseColor = 0, lastHouseColor= 1
> **Output:** 0

## 推荐算法

**用首色相同的方案数和颜色对称性做动态规划**

暂时只固定第一栋的颜色。下一栋要涂首色，前一栋就必须不同色，所以可行数是前缀总数减去末栋为首色的方案数。其余颜色互换不影响相邻限制，因而每个指定的非首色分得相同数量的方案。

有 n 栋房、k 种颜色。每栋只更新一次总数和同色数，时间 O(n)，同色数数组占 O(n) 空间。

## 伪代码

```text
只有一栋时，首尾同色返回 1，否则返回 0
只有两栋时，首尾异色返回 1，否则返回 0
从前两栋开始，总数为 k − 1，第二栋为首色的方案数为 0
从第三栋遍历到第 n 栋
    本栋为首色的方案数 = 旧总数 − 上一栋为首色的方案数
    将总数乘以 k − 1，表示每种前缀可接的颜色数
若指定末色就是首色，返回最后的同色数
否则返回「总数减同色数」除以 k − 1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int countColorings(int n, int k, int firstColor, int lastColor) {
        if (n == 1) return firstColor == lastColor ? 1 : 0;
        if (n == 2) return firstColor == lastColor ? 0 : 1;

        int[] dp = new int[n];
        int total = k - 1;
        for (int i = 2; i < n; i++) {
            dp[i] = total - dp[i - 1];
            total *= (k - 1);
        }

        if (firstColor == lastColor) {
            return dp[n - 1];  // same color at both ends
        } else {
            return (total - dp[n - 1]) / (k - 1);  // different color at ends
        }
    }
}
```

## Signature

```java
public int countColorings(int n, int k, int firstHouseColor, int lastHouseColor)
```

## Test cases

**Case 1**

```
Input:    n = 4
Input:    k = 3
Input:    firstHouseColor = 0
Input:    lastHouseColor = 2
Expected: 3
```

**Case 2**

```
Input:    n = 5
Input:    k = 3
Input:    firstHouseColor = 1
Input:    lastHouseColor = 1
Expected: 6
```

**Case 3**

```
Input:    n = 3
Input:    k = 2
Input:    firstHouseColor = 0
Input:    lastHouseColor = 1
Expected: 0
```

**Case 4**

```
Input:    n = 6
Input:    k = 3
Input:    firstHouseColor = 0
Input:    lastHouseColor = 1
Expected: 11
```

**Case 5**

```
Input:    n = 5
Input:    k = 3
Input:    firstHouseColor = 1
Input:    lastHouseColor = 1
Expected: 6
```
