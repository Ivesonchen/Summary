# Dual Car Destinations

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67eaea5f4c9bb801bfd0ef4c/practice?questionId=67eaec184c9bb801bfd0ef4d |

## Problem

Given an `N x M` grid representing a map with two cars, `"a"` and `"b"`. Each car can move up, down, left, right, or stay in place at each step. The grid contains the following symbols:

- `"."`: Road (movable).  
- `"#"`: Wall (impassable).  
- `"a"`: Starting position of car `a`.  
- `"b"`: Starting position of car `b`.  
- `"A"`: Destination for car `a`.  
- `"B"`: Destination for car `b`.  

Your task is to determine whether both cars can reach their respective destinations (`A` for `a`, and `B` for `b`) at the same time, **without colliding or blocking** each other’s path during their movements.

**Constraints:**  
- Cars cannot occupy the same cell at the same time.  
- Cars cannot swap positions in one move (e.g., car `a` moves into car `b`’s position while `b` moves into `a`’s).  
- `$$1 ≤ N, M ≤ 20$$`.  

**Example 1:**  
> **Input:** N = 1, M = 4, grid = [["a","B","A","b"]]
><img src="https://res.cloudinary.com/algro/image/upload/v1744050411/production/post/67eaea5f4c9bb801bfd0ef4c/mu7cy8nu1llv7b8e8oyx.png" alt="" height="100" width="300" />
> **Output:** false
> **Explanation:** Cars "a" and "b" block each other’s paths.  

**Example 2:**  
> **Input:** N = 3, M = 3, grid = [["b",".","A"],[".","a","."],[".",".","B"]]
><img src="https://res.cloudinary.com/algro/image/upload/v1744050596/production/post/67eaea5f4c9bb801bfd0ef4c/ieucezqkdzjw1jbo0c3x.png" alt="" height="300" width="300" />
> **Output:** true

**Example 3:**  
> **Input:** N = 3, M = 3, grid = [["a","#","B"],["#","b","#"],["A","#","."]]
><img src="https://res.cloudinary.com/algro/image/upload/v1744050770/production/post/67eaea5f4c9bb801bfd0ef4c/pmj4u83pg3kool1cm4my.png" alt="" height="300" width="300" />
> **Output:** false

## Signature

```java
public boolean canBothReachDestinations(int N, int M, char[][] grid)
```

## Test cases

**Case 1**

```
Input:    N = 1
Input:    M = 4
Input:    grid = [["a", "B", "A", "b"]]
Expected: false
```

**Case 2**

```
Input:    N = 3
Input:    M = 3
Input:    grid = [["b", ".", "A"], [".", "a", "."], [".", ".", "B"]]
Expected: true
```

**Case 3**

```
Input:    N = 3
Input:    M = 3
Input:    grid = [["a", "#", "B"], ["#", "b", "#"], ["A", "#", "."]]
Expected: false
```
