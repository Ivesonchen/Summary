# Max Square from Mixed Tiles

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67a96c9b017965d66059a735/practice?questionId=67a96e45017965d66059a736 |

## Problem

Given `M` 1×1 tiles and `N` 2×2 tiles, your task is to find the largest possible square such that it is completely filled without any overlaps or empty spaces. Returns the side length of this **maximal** square or 0 if no square can be formed. 

**Constraints:**
- Assume `M` and `N` are integers in the range [0, 1000000000]. 

**Example 1:**
> **Input:** M = 4, N = 3 
> **Output:** 4 
> **Explanation:** You can obtain a 4×4 square by arranging four 1×1 tiles into a 2×2 square, and surrounding it by 2×2 tiles
<img src="https://res.cloudinary.com/algro/image/upload/v1739159858/preprod/post/67a96c9b017965d66059a735/drh2hulo5jw5mbd56sdu.jpg" alt="" height="200" width="200" />

**Example 2:**
> **Input:** M = 8, N = 0 
> **Output:** 2 
> **Explanation:** You can use four out of eight tiles to arrange them into a 2×2 square. There are not enough tiles to create a 3×3 square.

**Example 3:**
> **Input:** M = 0, N = 18 
> **Output:** 8

## Signature

```java
public int findTiles(int M, int N)
```

## Test cases

**Case 1**

```
Input:    M = 4
Input:    N = 3
Expected: 4
```

**Case 2**

```
Input:    M = 8
Input:    N = 0
Expected: 2
```

**Case 3**

```
Input:    M = 0
Input:    N = 18
Expected: 8
```

**Case 4**

```
Input:    M = 16
Input:    N = 4
Expected: 5
```

**Case 5**

```
Input:    M = 7
Input:    N = 2
Expected: 3
```
