# Minimal Board Length for Holes

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | OA, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67d33c395e44a1b0c201ee93/practice?questionId=67d33f6a488516fd8ad5a064 |

## Problem

You have `$$n$$` holes on the surface of an old table, each hole's position given in an integer array `arr`. You want to cover all these holes using exactly **two** boards of the same positive integer length. If a board of length `$$L$$` is placed at position `$$X$$`, it will cover any hole whose position is in the range `$$[X, X + L]$$` inclusively. 

Return the **minimum** possible board length `$$L$$` such that two boards cover all holes. You may assume that the position of every hole is unique.

 **Constraints:**
- 1 ≤ `$$n$$` ≤ 10<sup>5</sup> 
- 1 ≤ `arr[i]` ≤ 10<sup>9</sup>
- The minimum possible board length must be a positive integer.
- It is guaranteed that it is always possible to cover all the holes with exactly two boards.

**Example 1:**
> **Input:** arr = [11, 20, 15] 
> **Output:** 4 
> **Explanation:** One board (with length 4) can cover holes at 11 and 15, and another board covers the hole at 20.
> <img src="https://res.cloudinary.com/algro/image/upload/v1742436616/production/post/67d33c395e44a1b0c201ee93/rh2nmut5lrpwxako5qe4.jpg" alt="" height="150" width="600" />

**Example 2:**
> **Input:** arr = [15, 20, 9, 11] 
> **Output:** 5 

**Example 3:**
> **Input:** arr = [1, 5, 10, 15, 20] 
> **Output:** 9

## Signature

```java
public int minimumBoardLength(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [11, 20, 15]
Expected: 4
```

**Case 2**

```
Input:    arr = [15, 20, 9, 11]
Expected: 5
```

**Case 3**

```
Input:    arr = [1, 5, 10, 15, 20]
Expected: 9
```

**Case 4**

```
Input:    arr = [3, 8, 12, 18]
Expected: 6
```

**Case 5**

```
Input:    arr = [5, 10, 15, 25, 30]
Expected: 10
```
