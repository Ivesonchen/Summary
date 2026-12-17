# Subset Sum Equals K

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, MEMOIZATION |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677c87c55cbaff553b53b06d/practice?questionId=677c8aba5cbaff553b53b06e |

## Problem

*(This question is a variation of the LeetCode question [39. Combination Sum](https://leetcode.com/problems/combination-sum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of **positive** integers and a target number `k`, write a function that returns `true` if there exists a subset of `nums` that adds up to `k`, and `false` otherwise. Note that numbers can appear more than once in the list.

**Constraints:**
- 1 <= nums.length <= 1000
- 1 <= nums[i] <= `$$10^6$$`
- 1 <= k <= `$$10^9$$`

**Example 1:**
> **Input:** nums = [12, 1, 61, 5, 9, 2], k = 24
**Output:** true
**Explanation:** There exists a subset [12, 9, 2, 1] that sums up to 24.

**Example 2:**
> **Input:** nums = [3, 34, 4, 12, 5, 2, 2], k = 9
**Output:** true
**Explanation:** There exists a subset [4, 5] that sums up to 9.

**Example 3:**
> **Input:** nums = [5, 3, 9, 2, 7], k = 6
**Output:** false

## 推荐算法

**按下标决定选或不选，记住每种剩余目标能否凑出**

已经选过哪些数不影响后面的选择，只需知道还能从哪个下标开始、目标还差多少。两条分支都把下标向后移一位，同一个位置不能重复选，相同数值的不同位置则可以分别选。

设数组长 n、目标为 k，实际缓存 S 个状态，S 不超过 n × k。按定长整数键和平均哈希开销计，时间 O(S + 1)，缓存和递归栈空间 O(S + n)。k 很大时可达状态也可能很多。

## 伪代码

```text
从下标 0 和剩余目标 k 开始，准备空缓存
判断从某下标能否凑出剩余目标时，先查这对参数的缓存
    剩余目标为零就成功；若已到末尾或剩余目标为负就失败
    先试选当前数，从下一位凑出剩余目标减去当前数的值
    若不成功，再试不选当前数，从下一位凑出原剩余目标
    缓存并返回两种选择中是否至少一种成功
返回初始状态的判断结果
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean findSubsetSum(int[] nums, int k) {
        Map<String, Boolean> memo = new HashMap<>();
        return helper(0, nums, k, memo);
    }

    private boolean helper(int index, int[] nums, int k, Map<String, Boolean> memo) {
        // Create a unique key for memoization
        String key = k + ":" + index;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Base case: if k is 0, we found a subset
        if (k == 0) {
            return true;
        }

        // If we reach the end of the list or k becomes negative, return false
        if (index == nums.length || k < 0) {
            return false;
        }

        // Include the current element in the subset
        if (helper(index + 1, nums, k - nums[index], memo)) {
            memo.put(key, true);
            return true;
        }

        // Exclude the current element from the subset
        if (helper(index + 1, nums, k, memo)) {
            memo.put(key, true);
            return true;
        }

        // Store the result in the memoization map
        memo.put(key, false);
        return false;
    }
}
```

## Signature

```java
public boolean findSubsetSum(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [12, 1, 61, 5, 9, 2]
Input:    k = 24
Expected: true
```

**Case 2**

```
Input:    nums = [3, 34, 4, 12, 5, 2, 2]
Input:    k = 9
Expected: true
```

**Case 3**

```
Input:    nums = [5, 3, 9, 2, 7]
Input:    k = 6
Expected: false
```

**Case 4**

```
Input:    nums = [7, 3, 2, 5, 8]
Input:    k = 14
Expected: true
```

**Case 5**

```
Input:    nums = [10, 20, 15, 5, 25]
Input:    k = 53
Expected: false
```
