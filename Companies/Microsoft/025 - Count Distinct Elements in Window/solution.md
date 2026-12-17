# Count Distinct Elements in Window

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67e08f3ea59c3d249d3625df/practice?questionId=67e08fffa59c3d249d3625e0 |

## Problem

Given an array of integers `nums` and an integer `k`, compute the number of distinct numbers in every contiguous subarray (window) of size `k`. For each window, determine how many unique elements it contains and return these counts as an array.

**Constraints:**
- 1 ≤ `k` ≤ `nums.length`
- The array may include any integers (positive, negative, or zero).

**Example 1:**
> **Input:** arr = [1, 2, 1, 3, 4, 2, 3], k = 4
> **Output:** [3, 4, 4, 3]
> **Explanation:** Below is the calculation of the result for a fixed window size of 4:
> - Window  [1, 2, 1, 3] → Unique elements: {1, 2, 3} → Count = 3
> - Window [2, 1, 3, 4] → Unique elements: {1, 2, 3, 4} → Count = 4
> - Window [1, 3, 4, 2] → Unique elements: {1, 2, 3, 4} → Count = 4
> - Window [3, 4, 2, 3] → Unique elements: {2, 3, 4} → Count = 3

**Example 2:**
> **Input:** nums = [1, 2, 4, 4], k = 2
**Output:** [2, 2, 1]

**Example 3:**
> **Input:** [1, 2, 4, 4], k = 3
**Output:** [3, 2]

## 推荐算法

**用定长滑动窗口统计不同整数的个数**

相邻窗口只换掉一对端点。移走某个值的一份时，窗口里可能还有其他副本，只有最后一份离开才减少种类。让表里始终只有次数为正的键，就能直接用表大小作答。

数组长 n，窗口长 k。平均时间 O(n)，频次表占 O(k) 空间，输出占 O(n − k + 1) 空间。

## 伪代码

```text
先把前 k − 1 个整数计入频次表，结果从下标 0 开始填
从第 k 个数起，每次把右端的新数计入表中
    此时窗口恰好有 k 个数，把键的个数写入对应起点的结果
    将窗口最左边那个数的次数减一，若为零就删掉它
    起点向右移动一格
返回所有窗口的种类数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int[] countWindowDistinct(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < k - 1; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (int i = k - 1, j = 0; i < nums.length; i++, j++) {
            int n = nums[i]; // Element to add to the window
            map.put(n, map.getOrDefault(n, 0) + 1);
            res[j] = map.size();

            int m = nums[j]; // Element to remove from the window
            map.put(m, map.get(m) - 1);
            if(map.get(m) == 0){
                map.remove(m);
            }
        }

        return res;
    }
}
```

## Signature

```java
public int[] countWindowDistinct(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 2, 1, 3, 4, 2, 3]
Input:    k = 4
Expected: [3, 4, 4, 3]
```

**Case 2**

```
Input:    nums = [1, 2, 4, 4]
Input:    k = 2
Expected: [2, 2, 1]
```

**Case 3**

```
Input:    nums = [1, 2, 4, 4]
Input:    k = 3
Expected: [3, 2]
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Input:    k = 4
Expected: [4, 4, 4, 4, 4, 4, 4]
```

**Case 5**

```
Input:    nums = [5, 5, 5, 5, 5, 5]
Input:    k = 3
Expected: [1, 1, 1, 1]
```

**Case 6**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    k = 5
Expected: [5]
```
