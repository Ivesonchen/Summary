# Subset Sum Target

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e870b380f69c7a0170688b/practice?questionId=68e870c780f69c7a0170688c |

## Problem

You are given a set of positive integers, `nums`, and a target integer, `target`.

Your task is to determine if there exists a **subset** of `nums` whose elements sum up to the given `target`. You may use each element in `nums` **at most once**.

Return `true` if such a subset exists, and `false` otherwise.

**Constraints:**

- 1 ≤ `nums.length` ≤ 1000
- 1 ≤ `nums[i]` ≤ 1000
- 1 ≤ `target` ≤ 1000
- All elements in `nums` are unique.

**Example 1:**
> **Input:** nums = [2, 5, 3, 11], target = 10
> **Output:** true
> **Explanation:** The subset {2, 5, 3} sums to 10.

**Example 2:**
> **Input:** nums = [3, 9, 4], target = 8
> **Output:** false

**Example 3:**
> **Input:** nums = [1, 2, 3, 7], target = 6
> **Output:** true

## 推荐算法

**用一维布尔背包倒序更新可达和**

处理数 x 时，凑出 s 有两种可能：原来就能凑出 s，或者在原有的 s − x 上加 x。按和从大到小更新，读取较小的 s − x 时它还没用过本轮的 x，因此不会重复选同一个数。

数的个数 n，目标和 T。时间 O(nT)，额外空间 O(T)。

## 伪代码

```text
建立下标从 0 到 T 的可达表，只把和为 0 的空集标为可达
逐个取出正整数 x
    从目标 T 向下枚举到 x
        对当前和 s，保留原有可达性
        若 s − x 已经可达，也把 s 标为可达
返回表中目标 T 对应的真假值
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean subsetSum(List<Integer> nums, int target) {
        boolean[] dpArray = new boolean[target + 1];
        dpArray[0] = true;

        for (int currentNum : nums) {
            // Iterate backwards to use each number at most once
            for (int currentSum = target; currentSum >= currentNum; currentSum--) {
                dpArray[currentSum] = dpArray[currentSum] || dpArray[currentSum - currentNum];
            }
        }

        return dpArray[target];
    }
}
```

## Signature

```java
public boolean subsetSum(List<Integer> nums, int target)
```

## Test cases

**Case 1**

```
Input:    nums = [2, 5, 3, 11]
Input:    target = 10
Expected: true
```

**Case 2**

```
Input:    nums = [3, 9, 4]
Input:    target = 8
Expected: false
```

**Case 3**

```
Input:    nums = [1, 2, 3, 7]
Input:    target = 6
Expected: true
```

**Case 4**

```
Input:    nums = [3, 34, 4, 12, 5, 2]
Input:    target = 30
Expected: false
```

**Case 5**

```
Input:    nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19]
Input:    target = 100
Expected: true
```

**Case 6**

```
Input:    nums = []
Input:    target = 5
Expected: false
```

**Case 7**

```
Input:    nums = [1, 2, 3]
Input:    target = 0
Expected: true
```

**Case 8**

```
Input:    nums = [1, 2, 3]
Input:    target = 7
Expected: false
```
