# Kth Greatest in Growing Prefix

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | EASY |
| Topics | HEAP, QUEUE |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/6a04f73a3141bbc31efdd6f0/practice?questionId=6a04f7473141bbc31efdd6f1 |

## Problem

*(This question is a variation of the LeetCode question [703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a permutation `arr` of the integers from `1` to `n` (each integer appears exactly once), and an integer `k`. For each prefix of `arr` of length `i`, where `i` ranges `[k, n]` inclusive, find the `$$k^{\text{th}}$$` greatest element among the first `i` elements.

The `$$k^{\text{th}}$$` greatest element is the element that would appear at position `k` when the prefix is sorted in **descending** order (1-indexed).

Return an array of length `n - k + 1`, containing the answers for prefix lengths from `k` to `n` in order.

**Constraints:**
- 1 ≤ `arr.length` ≤ 2 × 10<sup>5</sup>
- 1 ≤ `arr[i]` ≤ `arr.length`, all values distinct
- 1 ≤ `k` ≤ `arr.length`

**Example 1:**
> **Input:** arr = [4, 2, 1, 3], k = 2
> **Output:** [2, 2, 3]
> **Explanation:** For each prefix starting at length k = 2, find the 2nd greatest element:
> - Prefix [4, 2]: sorted descending [4, 2], 2nd greatest = 2.
> - Prefix [4, 2, 1]: sorted [4, 2, 1], 2nd greatest = 2.
> - Prefix [4, 2, 1, 3]: sorted [4, 3, 2, 1], 2nd greatest = 3.

**Example 2:**
> **Input:** arr = [3, 1, 4, 2, 5], k = 1
> **Output:** [3, 3, 4, 4, 5]

**Example 3:**
> **Input:** arr = [4, 2, 1, 3], k = 4
> **Output:** [1]

## 推荐算法

**用容量为 k 的小根堆维护当前前缀最大的 k 个数**

一个数一旦排在前 k 名之外，后面再加入新数也不会让它挤回前 k 名。每次加入新数后若多出一项，就删去最小值。留下的 k 个数中最小的那个正好排第 k。

设数组长 n。总时间 O(n log(k + 1))，堆空间 O(k)，结果空间 O(n − k + 1)。

## 伪代码

```text
建立空小根堆，准备长度 n − k + 1 的答案数组
从左到右把每个新元素加入堆
    若堆大小超过 k，弹出最小元素
    前缀不足 k 项就继续读，不写答案
    否则把堆顶记在下标「当前前缀长度减 k」处
返回依次对应长度 k 到 n 的答案
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] getGreatestElements(int[] arr, int k) {
        int n = arr.length;
        int[] result = new int[n - k + 1];

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            minHeap.offer(arr[i]);

            if (minHeap.size() > k) {
                minHeap.poll();
            }

            if (i + 1 >= k) {
                result[i + 1 - k] = minHeap.peek();
            }
        }

        return result;
    }
}
```

## Signature

```java
public int[] getGreatestElements(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [4, 2, 1, 3]
Input:    k = 2
Expected: [2, 2, 3]
```

**Case 2**

```
Input:    arr = [3, 1, 4, 2, 5]
Input:    k = 1
Expected: [3, 3, 4, 4, 5]
```

**Case 3**

```
Input:    arr = [4, 2, 1, 3]
Input:    k = 4
Expected: [1]
```

**Case 4**

```
Input:    arr = [1, 2, 3, 4, 5]
Input:    k = 2
Expected: [1, 2, 3, 4]
```

**Case 5**

```
Input:    arr = [5, 4, 3, 2, 1]
Input:    k = 2
Expected: [4, 4, 4, 4]
```

**Case 6**

```
Input:    arr = [1]
Input:    k = 1
Expected: [1]
```

**Case 7**

```
Input:    arr = [2, 5, 1, 4, 3]
Input:    k = 4
Expected: [1, 2]
```

**Case 8**

```
Input:    arr = [7, 3, 5, 1, 6, 2, 8, 4]
Input:    k = 3
Expected: [3, 3, 5, 5, 6, 6]
```
