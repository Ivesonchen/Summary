# Largest K Elements in Sliding Window

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/6907c9e9e1919109b6df11b7/practice?questionId=6910e7e971ea59cda5a81ac4 |

## Problem

*(This question is a variation of the LeetCode question [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array of integers `nums` of size `n`, an integer `k`, and a window size `w`, find the **k largest** elements in each sliding window of size `w` as the window moves from left to right across the array.

A sliding window of size `w` starts at position `0` and moves one position at a time until it reaches the end of the array.

Return a 2D list where each inner list contains the `k` largest elements found in the corresponding window. The order of elements within each inner list should be sorted in **descending** order.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `w` ≤ `n`
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [9, 8, 7, 6], k = 1, w = 2
> **Output:** [[9], [8], [7]]
> **Explanation:**
> - Window 1 covers positions [0, 1]: elements [9, 8]. The largest element is 9.
> - Window 2 covers positions [1, 2]: elements [8, 7]. The largest element is 8.
> - Window 3 covers positions [2, 3]: elements [7, 6]. The largest element is 7.

**Example 2:**
> **Input:** nums = [1, 3, -1, -3], k = 2, w = 3
> **Output:** [[3, 1], [3, -1]]

**Example 3:**
> **Input:** nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 2, w = 3
> **Output:** [[3, 1], [3, -1], [5, -1], [5, 3], [6, 5], [7, 6]]

## 推荐算法

**堆中保留下标，取前 k 项时清理过期元素**

堆按值从大到小取元素，附带下标才能判断它还在不在当前窗口。过期元素到达堆顶时永久丢弃即可。有效的前 k 项可能还属于下一个窗口，先暂存，整行取完后再放回。相同值的不同位置分别计数。

数组长 n，窗口宽 w，完整窗口数 t = n−w+1。按下标访问为常数时间计，总时间 O((n + tk) log(n + 1))，过期项可能滞留，辅助空间 O(n + k)，输出空间 O(tk)。

## 伪代码

```text
从左向右扫描，把每个数的相反数和下标放入小根堆
窗口尚不足 w 个数时继续扫描
每形成一个完整窗口，算出左边界并准备空的本行和暂存表
    反复弹出堆顶，直到本行有 k 项
        下标在左边界之前就丢弃
        否则恢复原值追加到本行，把这条堆记录暂存起来
    将暂存记录全部放回堆，保存这一行降序结果
返回按窗口顺序排列的各行
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> findTopKInSlidingWindow(List<Integer> nums, int k, int w) {
        int n = nums.size();
        List<List<Integer>> resultList = new ArrayList<>();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // stores (-value, index)

        for (int i = 0; i < n; i++) {
            maxHeap.offer(new int[]{-nums.get(i), i});

            if (i < w - 1) {
                continue;
            }

            int windowStart = i - w + 1;
            List<int[]> tempItems = new ArrayList<>();
            List<Integer> topK = new ArrayList<>();

            // Extract top k valid elements
            while (topK.size() < k) {
                int[] item = maxHeap.poll();
                int val = item[0];
                int idx = item[1];

                // Skip elements outside the window
                if (idx < windowStart) {
                    continue;
                }

                topK.add(-val);
                tempItems.add(new int[]{val, idx});
            }

            // Restore heap
            for (int[] item : tempItems) {
                maxHeap.offer(item);
            }

            resultList.add(topK);
        }

        return resultList;
    }
}
```

## Signature

```java
public List<List<Integer>> findTopKInSlidingWindow(List<Integer> nums, int k, int w)
```

## Test cases

**Case 1**

```
Input:    nums = [9, 8, 7, 6]
Input:    k = 1
Input:    w = 2
Expected: [[9], [8], [7]]
```

**Case 2**

```
Input:    nums = [1, 3, -1, -3]
Input:    k = 2
Input:    w = 3
Expected: [[3, 1], [3, -1]]
```

**Case 3**

```
Input:    nums = [1, 3, -1, -3, 5, 3, 6, 7]
Input:    k = 2
Input:    w = 3
Expected: [[3, 1], [3, -1], [5, -1], [5, 3], [6, 5], [7, 6]]
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    k = 3
Input:    w = 3
Expected: [[3, 2, 1], [4, 3, 2], [5, 4, 3]]
```

**Case 5**

```
Input:    nums = [5, 5, 5, 5, 1, 1, 2, 5]
Input:    k = 3
Input:    w = 4
Expected: [[5, 5, 5], [5, 5, 5], [5, 5, 1], [5, 2, 1], [5, 2, 1]]
```

**Case 6**

```
Input:    nums = [5, 4, 3, 2, 1]
Input:    k = 5
Input:    w = 5
Expected: [[5, 4, 3, 2, 1]]
```

**Case 7**

```
Input:    nums = [5, 1, 10, 3, 7]
Input:    k = 1
Input:    w = 5
Expected: [[10]]
```

**Case 8**

```
Input:    nums = [1, 2, 3, 4]
Input:    k = 1
Input:    w = 1
Expected: [[1], [2], [3], [4]]
```
