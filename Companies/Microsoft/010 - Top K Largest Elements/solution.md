# Top K Largest Elements

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4813c83588ba8acc693029/practice?questionId=6a4813cd3588ba8acc69302a |

## Problem

*(This question is a variation of the LeetCode question [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an integer array `nums` and an integer `k`, return the `k` **largest** elements from `nums`. The result may be returned in any order.

If duplicate values fall within the top `k` elements, include each occurrence separately.

**Constraints:**
- 1 ≤ `k` ≤ `nums.length`
- 1 ≤ `nums.length` ≤ `$$10^6$$`
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [3, 1, 5, 12, 2, 11], k = 3
> **Output:** [12, 11, 5]
> **Explanation:** The three largest values in the array are 12, 11, and 5. The result may be returned in any order.

**Example 2:**
> **Input:** nums = [-3, -1, -7, -2], k = 2
> **Output:** [-1, -2]

**Example 3:**
> **Input:** nums = [4, 4, 4, 4], k = 3
> **Output:** [4, 4, 4]

## 推荐算法

**用容量为 k 的小根堆保留最大的 k 个元素**

堆满以后，堆顶就是当前入选的最小值。新数只有比它大时才能改善结果，等于堆顶时换掉一份也不会改变答案。按出现次数入堆，不把相同的值合并成一个。

数组长 n。维护堆时间 O(n log(k + 1))，最后排序时间 O(k log(k + 1))，堆和结果共占 O(k) 空间。

## 伪代码

```text
从空小根堆开始，逐个读取数组中的值
    若尚未收满 k 个，就直接加入，包括重复值
    若已经收满且新值大于堆顶，先移除堆顶再加入新值
    其余情况不改变堆
把堆中全部元素复制到列表，按降序排列后返回
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> topKLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Keep only the best k candidates seen so far
        for (int value : nums) {
            if (minHeap.size() < k) {
                minHeap.offer(value);
            } else if (value > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(value);
            }
        }

        // Sort the retained values only to make test output deterministic
        List<Integer> result = new ArrayList<>(minHeap);
        Collections.sort(result, Collections.reverseOrder());

        return result;
    }
}
```

## Signature

```java
public List<Integer> topKLargest(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 1, 5, 12, 2, 11]
Input:    k = 3
Expected: [12, 11, 5]
```

**Case 2**

```
Input:    nums = [5, 1, 5, 3, 5, 2, 4]
Input:    k = 4
Expected: [5, 5, 5, 4]
```

**Case 3**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    k = 2
Expected: [5, 4]
```

**Case 4**

```
Input:    nums = [-10, 0, 7, -3, 7, 2, 9, -1]
Input:    k = 5
Expected: [9, 7, 7, 2, 0]
```

**Case 5**

```
Input:    nums = [9, 8, 7, 6, 5]
Input:    k = 3
Expected: [9, 8, 7]
```

**Case 6**

```
Input:    nums = [1, 2, 3, 100, 99, 98, 97, 96]
Input:    k = 4
Expected: [100, 99, 98, 97]
```

**Case 7**

```
Input:    nums = [1000000000, -1000000000, 0]
Input:    k = 3
Expected: [1000000000, 0, -1000000000]
```

**Case 8**

```
Input:    nums = [42]
Input:    k = 1
Expected: [42]
```
