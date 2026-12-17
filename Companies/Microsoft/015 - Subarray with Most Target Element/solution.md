# Subarray with Most Target Element

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/68ac3bca1bf7d2097f647eeb/practice?questionId=68ac3bd61bf7d2097f647eec |

## Problem

You are given an integer array `nums`, an integer `targetIndex`, and an integer `windowSize`. Assuming the target value is the value at position `targetIndex` in `nums`.

Find the starting index of a contiguous subarray of length `windowSize` that contains the **maximum** number of occurrences of the target value. If there are multiple such subarrays, return the one with the minimum starting index.

**Constraints:**

* 1 ≤ `nums.length` ≤ 10⁵
* 0 ≤ `targetIndex` < `nums.length`
* 1 ≤ `windowSize` ≤ `nums.length`

**Example 1:**

> **Input:** nums = \[1, 2, 3, 2, 2, 1, 2], targetIndex = 1, windowSize = 3
> **Output:** 1
> **Explanation:** The target value is 2. All subarrays of length 3 are:
> - \[1, 2, 3] (1 occurrence),
> - \[2, 3, 2] (2 occurrences),
> - \[3, 2, 2] (2 occurrences),
> - \[2, 2, 1] (2 occurrences),
> - \[2, 1, 2] (2 occurrences).
>
> Maximum number of occurrences is 2, achieved by multiple subarrays. The one with the smallest starting index is 1.

**Example 2:**

> **Input:** nums = \[5, 5, 5, 1], targetIndex = 0, windowSize = 2
> **Output:** 0

**Example 3:**

> **Input:** nums = \[1, 2, 1, 2, 1, 2], targetIndex = 0, windowSize = 2
> **Output:** 0

## 推荐算法

**滑动定长窗口，只在命中数严格增多时更换起点**

指定下标只用来确定目标值，窗口不必包含该下标。相邻窗口的中间部分相同，只需扣掉离开的元素再计入新元素。按起点从小到大检查，平局时保留旧答案就能选到最早的窗口。

设数组长度为 n，窗口长 k。首窗时间 O(k)，移动时间 O(n−k)，总时间 O(n)，额外空间 O(1)。

## 伪代码

```text
取指定下标处的值为目标，数出前 k 个元素里的目标个数
把这个个数记为最高值，最佳起点设为 0
将起点逐个右移，直到 n−k
    移出的元素等于目标就减 1，移入的元素等于目标就加 1
    当前个数大于最高值时，更新最高值和最佳起点
返回最佳起点
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findBestStartingIndex(int[] nums, int targetIndex, int windowSize) {
        int n = nums.length;
        int target = nums[targetIndex];
        int count = 0;

        // Count target in the first window
        for (int i = 0; i < windowSize; i++) {
            if (nums[i] == target)
                count++;
        }

        int maxCount = count;
        int bestIdx = 0;

        // Slide the window
        for (int i = 1; i <= n - windowSize; i++) {
            if (nums[i - 1] == target)
                count--;
            if (nums[i + windowSize - 1] == target)
                count++;
            if (count > maxCount) {
                maxCount = count;
                bestIdx = i;
            }
        }
        return bestIdx;
    }
}
```

## Signature

```java
public int findBestStartingIndex(int[] nums, int targetIndex, int windowSize)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 2, 3, 2, 2, 1, 2]
Input:    targetIndex = 1
Input:    windowSize = 3
Expected: 1
```

**Case 2**

```
Input:    nums = [5, 5, 5, 1]
Input:    targetIndex = 0
Input:    windowSize = 2
Expected: 0
```

**Case 3**

```
Input:    nums = [1, 2, 1, 2, 1, 2]
Input:    targetIndex = 0
Input:    windowSize = 2
Expected: 0
```

**Case 4**

```
Input:    nums = [3, 1, 2, 2, 3, 1, 2]
Input:    targetIndex = 2
Input:    windowSize = 3
Expected: 1
```

**Case 5**

```
Input:    nums = [4, 4, 1, 4]
Input:    targetIndex = 0
Input:    windowSize = 4
Expected: 0
```

**Case 6**

```
Input:    nums = [7, 3, 7, 2, 7]
Input:    targetIndex = 2
Input:    windowSize = 1
Expected: 0
```

**Case 7**

```
Input:    nums = [1, 3, 3, 1, 3, 1, 1, 3, 3, 1]
Input:    targetIndex = 1
Input:    windowSize = 4
Expected: 1
```

**Case 8**

```
Input:    nums = [9]
Input:    targetIndex = 0
Input:    windowSize = 1
Expected: 0
```
