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

## 推荐算法

**从面积上界倒推边长，核对大砖排布和小砖缺口**

总面积够不代表能铺满。边长为 k 时，每块大砖都覆盖一个行列编号同为偶数的格子，这种格子按 1 起编号只有 ⌊k/2⌋² 个。整齐排列正好能放这么多块。先尽量放大砖，再看小砖能否填满余下的格子。

设小砖 M 块，大砖 N 块，总面积 A=M+4N。最坏时间上界 O(√A+1)，额外空间 O(1)。

## 伪代码

```text
用长整数算出总面积，从其平方根向下取整得到候选边长
按边长 k 从大到小试到 1
    若 k² 不超过小砖数，直接返回 k
    最多能用的大砖数取 N 与 ⌊k/2⌋² 中较小的一个
    若这些大砖的面积至少为 k²−M，返回 k
没有可铺的正边长则返回 0
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findTiles(int M, int N) {
        // The maximum side length if we look only at total area
        long totalArea = (long) M + 4L * N;
        int maxK = (int) Math.floor(Math.sqrt(totalArea));

        // Go down from maxK until we find a feasible k
        for (int k = maxK; k >= 1; k--) {
            if (canFill(k, M, N)) {
                return k;
            }
        }
        // If even k=1 is not possible, answer is 0
        return 0;
    }

    private boolean canFill(int k, int M, int N) {
        long area = 1L * k * k;

        // If we can fill it entirely with 1×1 tiles
        if (area <= M) {
            return true;
        }

        // Otherwise, how many cells must 2×2 tiles fill?
        long leftover = area - M;
        long max2x2 = Math.min((long)N, (long)(k/2) * (k/2));

        // Each 2×2 covers 4 cells
        return 4L * max2x2 >= leftover;
    }
}
```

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
