# Split Stay Booking

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68baf382b5314dcd938cba01/practice?questionId=68baf390b5314dcd938cba02 |

## Problem

You are designing a booking planner for a vacation rental platform. There are `n` listings, each identified by an index from `0` to `n - 1`. Each listing provides a set of available days.

A user requests to book a **consecutive date** range from `start` to `end` (inclusive). Your task is to return **all possible ways** to fully cover the date range using either:

* **A single listing:** The entire range is covered by one listing.
* **A split stay between two different listings:** The user stays at listing `i` for a contiguous prefix segment and then switches once to listing `j` for the remaining contiguous suffix segment. The switch can happen **only once**, and the combined stays must cover the whole range, with no gaps or overlaps.

In addition, your platform should prioritize displaying a single listing option whenever possible. Only consider split-stay options if there is no single listing that covers the entire requested date range.

You may return the result in any order, but must in the format below:
- If there is a single-listing option, return each option as `[i]`.
- If a split-stay is required, return each option as `[i, j]`.

**Constraints:**

* 1 ≤ `listings.length` ≤ 1000
* For each listing, the available day is between 1 to 365.
* 1 ≤ `start` < ` end` ≤ 1000

**Example 1:**
> **Input:** listings = \[\[1, 2, 3, 6, 7, 10, 11], \[3, 4, 5, 6, 8, 9, 10, 13], \[7, 8, 9, 10, 11]], start = 3, end = 11
> **Output:** \[\[1, 2]]
> **Explanation:** No single listing covers all days from 3 to 11. However, listing 1 (0-indexed) covers days 3 to 6, and listing 2 covers days 7 to 11. The user can stay at listing 1 first, then switch to listing 2 for the reminder.

**Example 2:**

> **Input:** listings = \[\[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11], \[3, 4, 5, 6, 7, 8, 9, 10, 11], \[5, 6, 7, 8, 9, 10, 11]], start = 3, end = 11
> **Output:** \[\[0], \[1]]

**Example 3:**

> **Input:** listings = \[\[1, 2, 3, 4, 5], \[3, 4, 5, 6, 7], \[5, 6, 7, 8, 9], \[7, 8, 9, 10, 11]], start = 3, end = 9
> **Output:** \[\[1, 2], \[0, 2], \[1, 3]]

## 推荐算法

**用连续前缀与连续后缀判断能否只搬一次**

一套房必须从入住日连续覆盖，另一套房必须连续覆盖到最后一天。只要前者的最晚日期不早于后者最早日期的前一天，中间就没有空缺。若单套房能覆盖全程，按题意不再列出两套房的方案。

设房源数 n、可用日记录总数 A、结果数 P。平均时间 O(A + n log n + P)，最坏可能输出 O(n²) 对，空间 O(A + n + P)。

## 伪代码

```text
把每套房的空闲日期放入集合
分别从首日向后、从末日向前，求每套房能连续覆盖的两段边界
若存在覆盖整个区间的房源，返回所有这样的单房方案
将能覆盖首日的房源按前缀终点从晚到早排列
对每套能覆盖末日的房源，按上述顺序找前段：
    前段终点早于后段起点减一时停止，后面的候选也接不上
    两套房不同就将较小编号放在前面，作为一对加入集合去重
返回所有可行的不同房源对
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> splitStayCombinations(List<List<Integer>> listings, int start, int end) {
        int n = listings.size();

        List<Set<Integer>> availableDays = new ArrayList<>();
        for (List<Integer> listing : listings) {
            availableDays.add(new HashSet<>(listing));
        }

        int[] prefixEnd = new int[n];
        int[] suffixStart = new int[n];
        for (int i = 0; i < n; i++) {
            prefixEnd[i] = computePrefixEnd(availableDays.get(i), start, end);
            suffixStart[i] = computeSuffixStart(availableDays.get(i), start, end);
        }

        // Check single listings first
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (prefixEnd[i] >= end) {
                result.add(Arrays.asList(i));
            }
        }

        if (!result.isEmpty()) {
            return result;
        }

        // Create list of (listingId, prefixEnd) and sort by prefixEnd descending
        List<int[]> prefixList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (prefixEnd[i] >= start) { // Valid prefix
                prefixList.add(new int[] {i, prefixEnd[i]});
            }
        }
        prefixList.sort((a, b) -> Integer.compare(b[1], a[1])); // Sort by prefixEnd descending

        Set<List<Integer>> splitOptions = new HashSet<>();

        for (int j = 0; j < n; j++) {
            if (suffixStart[j] <= end) {
                int threshold = suffixStart[j] - 1;

                for (int[] prefix : prefixList) {
                    int i = prefix[0];
                    int prefixEndVal = prefix[1];

                    if (prefixEndVal < threshold) {
                        break; // Since sorted descending, no more valid options
                    }

                    if (i != j) {
                        // Ensure indices are sorted in ascending order
                        List<Integer> option = Arrays.asList(Math.min(i, j), Math.max(i, j));
                        splitOptions.add(option);
                    }
                }
            }
        }

        result.addAll(splitOptions);
        return result;
    }

    // Find maximum x such that listing covers [requestStart, x] contiguously
    private int computePrefixEnd(Set<Integer> availableDays, int requestStart, int requestEnd) {
        if (!availableDays.contains(requestStart)) {
            return requestStart - 1; // Cannot cover requestStart
        }

        // Scan forward from requestStart until we find a gap or reach requestEnd
        int current = requestStart;
        while (current <= requestEnd && availableDays.contains(current)) {
            current++;
        }
        return current - 1; // Last day we could cover
    }

    // Find minimum y such that listing covers [y, requestEnd] contiguously
    private int computeSuffixStart(Set<Integer> availableDays, int requestStart, int requestEnd) {
        if (!availableDays.contains(requestEnd)) {
            return requestEnd + 1; // Cannot cover requestEnd
        }

        // Scan backward from requestEnd until we find a gap or reach requestStart
        int current = requestEnd;
        while (current >= requestStart && availableDays.contains(current)) {
            current--;
        }
        return current + 1; // First day we could cover
    }
}
```

## Signature

```java
public List<List<Integer>> splitStayCombinations(List<List<Integer>> listings, int start, int end)
```

## Test cases

**Case 1**

```
Input:    listings = [[1, 2, 3, 6, 7, 10, 11], [3, 4, 5, 6, 8, 9, 10, 13], [7, 8, 9, 10, 11]]
Input:    start = 3
Input:    end = 11
Expected: [[1, 2]]
```

**Case 2**

```
Input:    listings = [[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11], [3, 4, 5, 6, 7, 8, 9, 10, 11], [5, 6, 7, 8, 9, 10, 11]]
Input:    start = 3
Input:    end = 11
Expected: [[0], [1]]
```

**Case 3**

```
Input:    listings = [[1, 2, 3, 4, 5], [3, 4, 5, 6, 7], [5, 6, 7, 8, 9], [7, 8, 9, 10, 11]]
Input:    start = 3
Input:    end = 9
Expected: [[1, 2], [0, 2], [1, 3]]
```

**Case 4**

```
Input:    listings = [[1, 2, 3], [7, 8, 9], [12, 13, 14]]
Input:    start = 4
Input:    end = 6
Expected: []
```

**Case 5**

```
Input:    listings = [[1, 3, 5], [2, 3, 4], [3, 6, 7]]
Input:    start = 3
Input:    end = 3
Expected: [[0], [1], [2]]
```

**Case 6**

```
Input:    listings = [[1, 2, 3, 4, 5, 6], [4, 5, 6, 7, 8, 9], [1, 2, 3, 7, 8, 9, 10], [5, 6, 7, 8, 9, 10, 11]]
Input:    start = 2
Input:    end = 8
Expected: [[0, 1], [1, 2], [0, 2], [0, 3]]
```

**Case 7**

```
Input:    listings = [[1, 2, 3, 4, 5, 6, 7, 8, 9, 10], [11, 12, 13, 14, 15, 16, 17, 18, 19, 20]]
Input:    start = 5
Input:    end = 15
Expected: [[0, 1]]
```

**Case 8**

```
Input:    listings = [[1, 3, 5, 7, 9], [2, 4, 6, 8, 10], [1, 2, 3, 4, 5]]
Input:    start = 1
Input:    end = 5
Expected: [[2]]
```
