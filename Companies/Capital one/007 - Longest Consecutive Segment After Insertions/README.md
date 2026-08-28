# Longest Consecutive Segment After Insertions

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a351856e73e4abccc9bf80/practice?questionId=69a351986e73e4abccc9bf81 |

## Problem

You are monitoring the building density in a district of houses. The district is represented as a number line, where a house can be built at each integer point. Initially, there are no houses in the district.

You are given an array of integers `queries` representing the locations of new houses in the order in which they will be built. A house can only be built at a point if **at least** one of its neighboring points is **not** already occupied. After each house is built, find the **longest** segment of contiguous houses in the district.

Return an array of integers representing the longest segment of contiguous houses after each house from `queries` is built. It is guaranteed that all house locations in `queries` are **unique** and no house is built at a point where **both** left and right adjacent points are already occupied.

**Constraints:**
- 1 ≤ `queries.length` ≤ `$$10^5$$`
- `$$-10^9$$` ≤ `queries[i]` ≤ `$$10^9$$`
- All values in `queries` are unique

**Example 1:**
> **Input:** queries = [2, 1, 3]
> **Output:** [1, 2, 3]
> **Explanation:** 
> - After building at position 2, there is one house, so the longest segment is 1. 
> - After building at position 1, positions 1 and 2 are contiguous, giving a segment of length 2. 
> - After building at position 3, positions 1, 2, and 3 are all contiguous, giving a segment of length 3.

**Example 2:**
> **Input:** queries = [5]
> **Output:** [1]

**Example 3:**
> **Input:** queries = [1, 5, 10]
> **Output:** [1, 1, 1]

## Signature

```java
public int[] longestConsecutiveSegmentAfterInsertions(int[] queries)
```

## Test cases

**Case 1**

```
Input:    queries = [2, 1, 3]
Expected: [1, 2, 3]
```

**Case 2**

```
Input:    queries = [5]
Expected: [1]
```

**Case 3**

```
Input:    queries = [1, 5, 10]
Expected: [1, 1, 1]
```

**Case 4**

```
Input:    queries = [5, 6, 10, 11, 7, 12]
Expected: [1, 2, 2, 2, 3, 3]
```

**Case 5**

```
Input:    queries = [10, 12, 11, 5, 7, 6]
Expected: [1, 1, 3, 3, 3, 3]
```

**Case 6**

```
Input:    queries = [-1, 0, -2]
Expected: [1, 2, 3]
```

**Case 7**

```
Input:    queries = [100, 101, 102, 103, 104]
Expected: [1, 2, 3, 4, 5]
```
