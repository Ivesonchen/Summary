# Reduce The Maximum To Even K Times

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/688fb248b3f942cc1004c00d/practice?questionId=688fb256b3f942cc1004c00e |

## Problem

You are given an array of **non-negative** integers `nums` and two integers `k` and `m`.  You must perform **exactly** `k` operations on `nums`.  In each operation:

1. Identify the current maximum value `N` in `nums`.
2. Replace that value with `N - (N % 2)`

After all exactly `k` operations, return any list containing the `m` largest values remaining in `nums`.  The order of those `m` values does not matter.

**Constraints:**

* 1 ≤ `nums.length` ≤ `$$10^5$$`
* 0 ≤ `nums[i]` ≤ `$$10^9$$`
* 0 ≤ `k` ≤ `$$10^5$$`
* 1 ≤ `m` ≤ `nums.length`

**Example 1:**

> **Input:** nums = \[5, 3, 8, 1], k = 2, m = 3
> **Output:** \[8, 5, 3]
> **Explanation:**
> - Operation 1: max = 8 (even), remains 8
> - Operation 2: max = 8 (even), remains 8
> - The three largest values are 8, 5, and 3.

**Example 2:**

> **Input:** nums = \[7, 5, 3], k = 1, m = 2
> **Output:** \[6, 5]

**Example 3:**

> **Input:** nums = \[2, 3, 4, 5], k = 3, m = 4
> **Output:** \[4, 4, 3, 2]

## 推荐算法

**用最大堆模拟每轮只把当前最大值向下调成偶数**

操作对象取决于上一轮后的最大值，不能预先指定要改哪些下标。奇数减 1，偶数不变，偶数即使连续被选中也算操作。最大堆保留相同值的每个副本，最后仍可按次序取出最大的 m 项。

设数组长度为 n。逐项入堆、执行 k 轮、取出 m 项的时间 O((n+k+m) log(n+1))，堆空间 O(n)，返回列表空间 O(m)。

## 伪代码

```text
将数组中每个数都放入最大堆
恰好执行 k 轮
    取出最大值 N，用 N 减去 N 除以 2 的余数
    将得到的偶数放回堆，即使没有改变也算一轮
从堆顶依次取出 m 个值，按取出顺序返回列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> largestAfterOperations(int[] nums, int k, int m) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : nums) {
            maxHeap.offer(num);
        }

        for (int i = 0; i < k; i++) {
            int N = maxHeap.poll();
            int reduced = N - (N % 2);
            maxHeap.offer(reduced);
        }

        List<Integer> result = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            if (maxHeap.isEmpty()) break;
            result.add(maxHeap.poll());
        }
        return result;
    }
}
```

## Signature

```java
public List<Integer> largestAfterOperations(int[] nums, int k, int m)
```

## Test cases

**Case 1**

```
Input:    nums = [5, 3, 8, 1]
Input:    k = 2
Input:    m = 3
Expected: [8, 5, 3]
```

**Case 2**

```
Input:    nums = [7, 5, 3]
Input:    k = 1
Input:    m = 2
Expected: [6, 5]
```

**Case 3**

```
Input:    nums = [2, 3, 4, 5]
Input:    k = 3
Input:    m = 4
Expected: [4, 4, 3, 2]
```

**Case 4**

```
Input:    nums = [1, 3, 5]
Input:    k = 5
Input:    m = 3
Expected: [4, 3, 1]
```

**Case 5**

```
Input:    nums = [9, 8, 7, 6, 5]
Input:    k = 4
Input:    m = 2
Expected: [8, 8]
```
