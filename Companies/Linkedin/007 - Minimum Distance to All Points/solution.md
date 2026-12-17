# Minimum Distance to All Points

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | DIVIDE_AND_CONQUER |
| Interview stage | ONSITE, SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688cdeffb6c09ad9a4fcc2cb/practice?questionId=688cdf12b6c09ad9a4fcc2cc |

## Problem

*(This question is a variation of the LeetCode question [296. Best Meeting Point](https://leetcode.com/problems/best-meeting-point/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A logistics company needs to choose a warehouse location along a straight highway to **minimize** total shipping distance. You are given an array of integers `nums`, where each element represents a candidate site's coordinate on this line. Implement the function that returns a two-element list `[x, totalDistance]`, where:

`x` is chosen from `nums` to **minimize** the total distance `totalDistance = Σ |x – nums[i]|` across all indices `i`.

**Constraints:**

* `$$1$$` ≤ `nums.length` ≤ `$$10^5$$`
* `$$–10^5$$` ≤ `nums[i]` ≤ `$$10^5$$`

**Example 1:**

> **Input:** nums = \[1, 3, 5, 2, 4]
> **Output:** \[3, 6]
> **Explanation:** Choosing x = 3 (the median of five points) yields |1 - 3| + |3 - 3| + |5 - 3| + |2 - 3| + |4 - 3| = 2 + 0 + 2 + 1 + 1 = 6, which is the smallest possible sum of distances.

**Example 2:**

> **Input:** nums = \[2, 2, 4, 4, 6, 6]
> **Output:** \[4, 8]

**Example 3:**

> **Input:** nums = \[42]
> **Output:** \[42, 0]

## 推荐算法

**排序取中位数，再用长整数累计绝对距离**

把最左和最右两点配成一对，仓库设在它们之间时这对的距离和最小。依次向内配对，所有这些区间都包含中位数。偶数个点时取靠右的中位数，它本身就是候选坐标。总距离可能超过 int 的范围。

有 n 个坐标。复制并排序需 O(n log n) 时间，求和需 O(n) 时间，副本及排序共占 O(n) 空间。

## 伪代码

```text
若没有坐标，按接口约定返回 [0, 0]
复制坐标数组并按升序排列
从下标零开始，取下标为 n 整除 2 的坐标 x
依次把每个原坐标与 x 之差的绝对值加到长整数总和中
用 findMinDistancePointLong 返回 [x, 总和]
原 int 数组接口做精确转换，若总和越界则抛出 ArithmeticException
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public long[] findMinDistancePointLong(int[] nums) {
        if (nums == null || nums.length == 0) return new long[]{0, 0};
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int median = sorted[sorted.length / 2];
        long distance = 0;
        for (int x : nums) distance += Math.abs((long) x - median);
        return new long[]{median, distance};
    }

    public int[] findMinDistancePoint(int[] nums) {
        long[] result = findMinDistancePointLong(nums);
        return new int[]{Math.toIntExact(result[0]), Math.toIntExact(result[1])};
    }
}
```

## Signature

```java
public int[] findMinDistancePoint(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 3, 5, 2, 4]
Expected: [3, 6]
```

**Case 2**

```
Input:    nums = [2, 2, 4, 4, 6, 6]
Expected: [4, 8]
```

**Case 3**

```
Input:    nums = [42]
Expected: [42, 0]
```

**Case 4**

```
Input:    nums = [-5, -3, 0, 2, 7]
Expected: [0, 17]
```

**Case 5**

```
Input:    nums = [1, 1, 1, 5, 5, 5, 10, 10, 10]
Expected: [5, 27]
```
