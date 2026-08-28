# Minimum Flips for Grid Symmetry

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67a92f3eea201244f8fae262/practice?questionId=67a93084ea201244f8fae263 |

## Problem

You are given a grid with *N* rows and *M* columns, where each cell is painted either black (**"B"**) or white (**"W"**). A row or column is *symmetric* if it reads the same from left to right and right to left. Your goal is to flip the color of certain cells (with each flip changing one cell from **"B"** to **"W"** or vice versa) so that all rows and all columns become symmetric. 

Find the **minimum** number of flips required to make the grid symmetric.

**Constraints:**
- 1 ≤ *N*, *M* ≤ 1000
- Each entry of `grid` is either "B" or "W".
- The size of the `grid` array is *N*, and each string has length *M*.

**Example 1:**
> **Input:** grid = ["BBWWB", "WWWBW", "BWWWW"] 
> **Output:** 3 
> **Explanation:** 
>  After flipping 3 mismatched cells, each row and each column will read the same forward and backward: ["B**W**WWB", "W**B**WBW", "BWWW**B**"] 

**Example 2:**
> **Input:** grid = ["BWB", "WBW", "BWB"]
> **Output:** 0  

**Example 3:**
> **Input:** grid = ["BBW", "WBW", "BWB", "WBB"]
> **Output:** 5

## Signature

```java
public int minimumNumberOfMoves(String[] grid)
```

## Test cases

**Case 1**

```
Input:    grid = ["BBWWB", "WWWBW", "BWWWW"]
Expected: 3
```

**Case 2**

```
Input:    grid = ["BWB", "WBW", "BWB"]
Expected: 0
```

**Case 3**

```
Input:    grid = ["BBW", "WBW", "BWB", "WBB"]
Expected: 5
```

**Case 4**

```
Input:    grid = ["BBW", "WWW", "BWB"]
Expected: 2
```

**Case 5**

```
Input:    grid = ["BBBB", "BBBB"]
Expected: 0
```
