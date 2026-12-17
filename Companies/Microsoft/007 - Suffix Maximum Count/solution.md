# Suffix Maximum Count

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a5143de665efda9311f60bf/practice?questionId=6a51443a665efda9311f60c6 |

## Problem

You are given an array of integers `nums` and an array of indices `query`. For each index in `query`, consider the suffix of `nums` that starts at that index and continues to the end of the array, and determine how many times the **largest** value in that suffix occurs. Return an array of these counts, in the **same order** as `query`.

**Constraints:**
- 1 ≤ `nums.length`, `query.length` ≤ `$$10^5$$`
- 0 ≤ `query[i]` ≤ `nums.length` - 1
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [7, 5, 7, 2, 7], query = [0, 1, 2, 3, 4]
> **Output:** [3, 2, 2, 1, 1]
> **Explanation:**
> - For query index 0, the suffix is the entire array [7, 5, 7, 2, 7], whose largest value is 7, appearing 3 times.
> - For query index 1, the suffix is [5, 7, 2, 7], whose largest value is 7, appearing 2 times.
> - The remaining suffixes are handled the same way: [7, 2, 7] has 7 appearing twice, [2, 7] has 7 appearing once, and [7] has 7 appearing once.

**Example 2:**
> **Input:** nums = [4, 9, 1, 9, 3, 10, 10, 2], query = [0, 1, 2, 3, 4, 5, 6, 7]
> **Output:** [2, 2, 2, 2, 2, 2, 1, 1]

**Example 3:**
> **Input:** nums = [2, 6, 1, 4], query = [1, 3]
> **Output:** [1, 1]

## 推荐算法

**从右向左维护后缀最大值及其出现次数**

后缀向左扩展时只增加一个数。新数比最大值大，原来的计数全部失效。相等时多一次，更小时完全不变。把每个起点的次数存下来，就能按提问顺序直接回答，包括重复查询。

数组长 n，有 q 次查询。预处理时间 O(n)，单次查询时间 O(1)，总时间 O(n + q)，预处理空间 O(n)，结果空间 O(q)。

## 伪代码

```text
用最后一个数初始化最大值，将它的次数和最后一个位置的答案设为 1
从倒数第二个数向左逐个处理
    若新数更大，就改用它作为最大值，并把次数重置为 1
    若新数相等，次数加一，新数较小则保持原状
    将当前次数写入这个起点的后缀答案
依次读取查询下标，取出对应答案，按查询原序返回
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] countMaxInSuffix(int[] nums, int[] query) {
        int n = nums.length;
        int[] maxCounts = new int[n];

        int currentMax = nums[n - 1];
        int currentCount = 1;
        maxCounts[n - 1] = 1;

        // Precompute each suffix's maximum occurrence count
        for (int i = n - 2; i >= 0; i = i - 1) {
            if (nums[i] > currentMax) {
                currentMax = nums[i];
                currentCount = 1;
            } else if (nums[i] == currentMax) {
                currentCount = currentCount + 1;
            }

            maxCounts[i] = currentCount;
        }

        int[] answer = new int[query.length];

        // Each query can now read the precomputed suffix count directly
        for (int i = 0; i < query.length; i = i + 1) {
            answer[i] = maxCounts[query[i]];
        }

        return answer;
    }
}
```

## Signature

```java
public int[] countMaxInSuffix(int[] nums, int[] query)
```

## Test cases

**Case 1**

```
Input:    nums = [7, 5, 7, 2, 7]
Input:    query = [0, 1, 2, 3, 4]
Expected: [3, 2, 2, 1, 1]
```

**Case 2**

```
Input:    nums = [4, 9, 1, 9, 3, 10, 10, 2]
Input:    query = [0, 1, 2, 3, 4, 5, 6, 7]
Expected: [2, 2, 2, 2, 2, 2, 1, 1]
```

**Case 3**

```
Input:    nums = [2, 6, 1, 4]
Input:    query = [1, 3]
Expected: [1, 1]
```

**Case 4**

```
Input:    nums = [-5, 0, -1, 0, -2, 0]
Input:    query = [0, 1, 2, 3, 4, 5]
Expected: [3, 3, 2, 2, 1, 1]
```

**Case 5**

```
Input:    nums = [1, 3, 3, 2, 5, 1, 5, 5]
Input:    query = [6, 4, 0, 2, 7, 5]
Expected: [2, 3, 3, 3, 1, 2]
```

**Case 6**

```
Input:    nums = [-1000000000]
Input:    query = [0, 0]
Expected: [1, 1]
```
