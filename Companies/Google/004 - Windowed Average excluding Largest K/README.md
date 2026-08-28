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
