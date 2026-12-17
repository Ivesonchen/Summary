# Windowed Average excluding Largest K

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67886cfb402dc47b67a1493f/practice?questionId=67886e3c402dc47b67a14940 |

## Problem

Given an integer array `nums`, a window size `windowSize`, and an integer `k`, return a list of averages for each sliding window of size `windowSize` as the window moves from left to right across the array. When calculating the average for each window, ignore the largest `k` numbers within that window.

**Constraints:**
- 1 <= `windowSize` <= `nums.length` <= `$$10^5$$`
- 0 <= `k` < `windowSize`
- `$$-10^4$$` <= `nums[i]` <= `$$10^4$$`

**Example 1:**
> **Input:** nums = [10, 20, 30, 40, 50, 60], windowSize = 3, k = 1
**Output:** [15.0, 25.0, 35.0, 45.0]
**Explanation:**
> - Window [10, 20, 30]: Ignoring the largest number 30, the average is (10 + 20) / 2 = 15.0
> - Window [20, 30, 40]: Ignoring the largest number 40, the average is (20 + 30) / 2 = 25.0
> - Window [30, 40, 50]: Ignoring the largest number 50, the average is (30 + 40) / 2 = 35.0
> - Window [40, 50, 60]: Ignoring the largest number 60, the average is (40 + 50) / 2 = 45.0

**Example 2:**
> **Input:** nums = [5, 1, 3, 8, 7], windowSize = 2, k = 0
**Output:** [3.0, 2.0, 5.5, 7.5]

**Example 3:**
> **Input:** nums = [4, 4, 4, 4], windowSize = 2, k = 1
**Output:** [4.0, 4.0, 4.0]

## 推荐算法

**维护窗口总和和有序频次表，从大到小扣除 k 个元素**

要忽略的是最大的 k 个元素，不是 k 个不同数值。若当前最大值出现多次，只扣除它的出现次数和剩余名额中的较小者。窗口移动时只更新进出元素的频次与总和，但每个完整窗口都要重新计算扣除量。

设数组长 n、窗口宽 w，窗口中至多 d 个不同值。每次更新或按键取频次耗时 O(log(d + 1))，总时间上界 O((n + (n − w + 1) × min(k, d)) log(d + 1))，频次表空间 O(d)，结果空间 O(n − w + 1)。

## 伪代码

```text
准备按数值排序的频次表，窗口总和用 64 位整数保存
从左到右加入新数，更新它的频次并加到窗口总和
窗口凑满 w 项时，待扣个数设为 k，待扣总和置零
    从最大键开始，待扣个数为零就停止
        本次扣掉的个数取该值频次与剩余名额的较小值，累加对应数值之和并减少名额
    追加平均值 (窗口总和 − 待扣总和) ÷ (w − k)，用浮点除法
    从窗口总和扣掉最左项，减少它的频次，降到零则删键，左端前进一格
返回所有完整窗口的平均值，k 为零时就是普通滑动平均
```

## Solution

```java
import java.util.*;

class Solution {
        public List<Double> SlidingWindowAverage(int[] nums, int windowSize, int k) {
        List<Double> result = new ArrayList<>();
        if (nums == null || nums.length < windowSize || k < 0 || k >= windowSize) {
            return result;
        }

        int n = nums.length;
        long windowSum = 0L;

        // Multiset of values in the current window
        TreeMap<Integer, Integer> freq = new TreeMap<>();

        int left = 0;
        for (int right = 0; right < n; right++) {
            int x = nums[right];

            // Add new element into window
            windowSum += x;
            freq.put(x, freq.getOrDefault(x, 0) + 1);

            // When we have a full window [left, right]
            if (right - left + 1 == windowSize) {
                // Compute sum of largest k values in this window
                long sumLargestK = 0L;
                if (k > 0) {
                    int remaining = k;
                    for (int value : freq.descendingKeySet()) {
                        if (remaining == 0) {
                            break;
                        }
                        int count = freq.get(value);
                        int use = Math.min(remaining, count);
                        sumLargestK += (long) value * use;
                        remaining -= use;
                    }
                }

                double avg = (double) (windowSum - sumLargestK) / (windowSize - k);
                result.add(avg);

                // Remove outgoing element
                int outgoing = nums[left];
                windowSum -= outgoing;
                int cnt = freq.get(outgoing);
                if (cnt == 1) {
                    freq.remove(outgoing);
                } else {
                    freq.put(outgoing, cnt - 1);
                }
                left++;
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<Double> SlidingWindowAverage(int[] nums, int windowSize, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [10, 20, 30, 40, 50, 60]
Input:    windowSize = 3
Input:    k = 1
Expected: [15, 25, 35, 45]
```

**Case 2**

```
Input:    nums = [5, 1, 3, 8, 7]
Input:    windowSize = 2
Input:    k = 0
Expected: [3, 2, 5.5, 7.5]
```

**Case 3**

```
Input:    nums = [5, 5, 5, 5]
Input:    windowSize = 2
Input:    k = 1
Expected: [5, 5, 5]
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    windowSize = 3
Input:    k = 1
Expected: [1.5, 2.5, 3.5]
```

**Case 5**

```
Input:    nums = [5, 4, 3, 2]
Input:    windowSize = 3
Input:    k = 1
Expected: [3.5, 2.5]
```

**Case 6**

```
Input:    nums = [2, 0, -3, 6, -2]
Input:    windowSize = 2
Input:    k = 1
Expected: [0, -3, -3, -2]
```

**Case 7**

```
Input:    nums = [10, 10, -4, -3, -1, -5]
Input:    windowSize = 3
Input:    k = 1
Expected: [3, -3.5, -3.5, -4]
```

**Case 8**

```
Input:    nums = [-3, 7, 4, -4, 3, -2]
Input:    windowSize = 2
Input:    k = 1
Expected: [-3, 4, -4, -4, -2]
```

**Case 9**

```
Input:    nums = [0, 10, 3, 7, 1]
Input:    windowSize = 3
Input:    k = 2
Expected: [0, 3, 1]
```

**Case 10**

```
Input:    nums = [8, 9, -4, -5]
Input:    windowSize = 3
Input:    k = 2
Expected: [-4, -5]
```
