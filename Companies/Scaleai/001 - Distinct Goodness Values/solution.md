# Distinct Goodness Values

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | MEDIUM |
| Topics | BIT_MANIPULATION |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/68f56225577eec16d6b9c927/practice?questionId=68fd2b2247bea664c0bba304 |

## Problem

You are given an integer array `arr`. We define two concepts:

- The **goodness** of a sequence is the **bitwise-OR** of its elements. The goodness of an empty sequence is `0`.
- A **strictly increasing subsequence** is a subsequence where each element is strictly greater than the previous one.
    - An empty sequence is also considered to be strictly increasing.

Your task is to find all possible **distinct** goodness values that can be obtained from any strictly increasing subsequence of the given `arr`. The final result should be an array of these goodness values, sorted in non-decreasing order.

**Constraints:**
- 1 ≤ `arr.length` ≤ 10<sup>4</sup>
- 0 ≤ `arr[i]` < 1024

**Example 1:**
> **Input:** arr = [4, 2, 4, 1]
> **Output:** [0, 1, 2, 4, 6]
> **Explanation:** The distinct goodness values are derived from various strictly increasing subsequences:
> - [] → goodness = 0
> - [1] → goodness = 1
> - [2] → goodness = 2
> - [4] → goodness = 4
> - [2, 4] → goodness = 2 | 4 = 6, because 010 | 100 = 110.

**Example 2:**
> **Input:** arr = [3, 2, 4, 6]
> **Output:** [0, 2, 3, 4, 6, 7]

**Example 3:**
> **Input:** arr = [5]
> **Output:** [0, 5]

## 推荐算法

**按位或值做动态规划，每个值只留最小末项**

同一按位或结果可能来自多条递增子序列。末项越小，下一次能接的数就越多，所以只需保留最小末项。数组元素都小于 1024，按位或也不会超出这个范围。当前数写入的新末项等于它自身，严格小于的条件阻止重复使用它。

数组长 n，可能的按位或值数 U = 1024，实际结果数 r。时间 O(nU + r log(r + 1))，空间 O(U + r)。

## 伪代码

```text
把所有末项设为无穷，空序列的按位或为 0，末项特设为 −1
把 0 先加入结果集合
按原顺序读取每个数 x
    枚举 0 到 1023 中的每个按位或值 g
        仅当 g 的最小末项严格小于 x 时，计算新值 h = g 按位或 x
        用 x 尝试降低 h 的最小末项，并把 h 加入集合
将不同结果从小到大排序后返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> distinctGoodnessValues(List<Integer> arr) {
        int[] dp = new int[1024];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = -1;
        Set<Integer> allGoodness = new HashSet<>();
        allGoodness.add(0);

        for (int x : arr) {
            for (int g = 0; g < 1024; g++) {
                if (dp[g] < x) {
                    int newGoodness = g | x;
                    dp[newGoodness] = Math.min(dp[newGoodness], x);
                    allGoodness.add(newGoodness);
                }
            }
        }

        List<Integer> result = new ArrayList<>(allGoodness);
        Collections.sort(result);
        return result;
    }
}
```

## Signature

```java
public List<Integer> distinctGoodnessValues(List<Integer> arr)
```

## Test cases

**Case 1**

```
Input:    arr = [4, 2, 4, 1]
Expected: [0, 1, 2, 4, 6]
```

**Case 2**

```
Input:    arr = [3, 2, 4, 6]
Expected: [0, 2, 3, 4, 6, 7]
```

**Case 3**

```
Input:    arr = [5]
Expected: [0, 5]
```

**Case 4**

```
Input:    arr = [8, 6, 4, 2]
Expected: [0, 2, 4, 6, 8]
```

**Case 5**

```
Input:    arr = [1, 2, 4, 8]
Expected: [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]
```

**Case 6**

```
Input:    arr = [5, 5, 5]
Expected: [0, 5]
```

**Case 7**

```
Input:    arr = [0, 1, 2, 3]
Expected: [0, 1, 2, 3]
```

**Case 8**

```
Input:    arr = [7, 3, 5, 1, 6]
Expected: [0, 1, 3, 5, 6, 7]
```
