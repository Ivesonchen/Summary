# Black Cell Covering Block List

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | EASY |
| Topics | MATRIX, ARRAY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68eabd453a3bb8f8354249a6/practice?questionId=68eabd503a3bb8f8354249a7 |

## Problem

*(This question is a variation of the LeetCode question [2768. Number of Black Blocks](https://leetcode.com/problems/number-of-black-blocks/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given two integers, `m` and `n`, representing the number of rows and columns of a grid. You are also given a 2D array `coordinates`, where each `coordinates[i] = [x, y]` marks a black cell at row `x`, column `y`. All other cells are white.

A **2x2 block** is any contiguous subgrid of size 2x2, with top-left coordinate `[x, y]` (where `0 ≤ x < m - 1` and `0 ≤ y < n - 1`).
A black cell may belong to **multiple** such blocks.

Certainly! Here's a polished rewording with clarity and conciseness:

For each black cell in `coordinates`, identify all **top-left** coordinates `[block_x, block_y]` of every **2 x 2 block** that contains that cell. Each coordinate should be formatted as `"<block_x>, <block_y>"`. For every black cell, return the list of all such eligible coordinates in any order.

**Constraints:**

- 2 ≤ `m`, `n` ≤ 10⁵
- 1 ≤ `coordinates.length` ≤ 10⁵
- 0 ≤ `coordinates[i][0]` < `m`
- 0 ≤ `coordinates[i][1]` < `n`
- All values in `coordinates` are unique

**Example 1:**
> **Input:** m = 3, n = 3, coordinates = [[0, 0], [0, 1], [1, 1]]
> **Output:** [["0, 0"], ["0, 0", "0, 1"], ["0, 0", "0, 1", "1, 0", "1, 1"]]
> **Explanation:** The grids look like this:
>
> <img src="https://res.cloudinary.com/algro/image/upload/v1761316025/production/post/68eabd453a3bb8f8354249a6/fvmyw4ncsamitnhgmkzp.png" alt="" />
>
> - For black cell [0, 0], it lies only in the block whose top-left is [0, 0].
> - For [0, 1], it lies in blocks [0, 0] and [0, 1].
> - For [1, 1], it lies in four blocks: [0, 0], [0, 1], [1, 0], and [1, 1].

**Example 2:**
> **Input:** m = 3, n = 3, coordinates = [[0, 0]]
> **Output:** [["0, 0"]]

**Example 3:**
> **Input:** m = 3, n = 3, coordinates = [[0, 1]]
> **Output:** [["0, 0", "0, 1"]]

## 推荐算法

**从每个黑格反推覆盖它的四个候选方块**

黑格只能在一个 2×2 方块的上排或下排，所以方块起始行只能是黑格行号或它减 1。列也只有两种选择。分别判断四个左上角是否合法就够了，不需要为整张大网格分配空间。

设有 b 个黑格。按题中坐标位数上界计，每格检查四次，时间 O(b)，除结果外的空间 O(1)，结果空间 O(b)。

## 伪代码

```text
按输入顺序取出每个黑格 (x,y)，为它建立一份空列表
    候选起始行取 x 或 x−1，候选起始列取 y 或 y−1
    对这四种组合 (r,c) 逐一检查
        只有 0 ≤ r < m−1 且 0 ≤ c < n−1 时，整个方块才在网格内
        把合法左上角写成「行号, 列号」加入当前列表
    把本格列表追加到结果，其他黑格可再次列出同一方块
返回每个黑格对应的列表
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<String>> findCoveringBlocks(int m, int n, int[][] coordinates) {
        List<List<String>> result = new ArrayList<>();

        for (int[] coord : coordinates) {
            int row = coord[0];
            int col = coord[1];
            List<String> blockTops = new ArrayList<>();

            // top-left
            if (row < m - 1 && col < n - 1) {
                blockTops.add(row + ", " + col);
            }

            // top-right
            if (row < m - 1 && col > 0) {
                blockTops.add(row + ", " + (col - 1));
            }

            // bottom-left
            if (row > 0 && col < n - 1) {
                blockTops.add((row - 1) + ", " + col);
            }

            // bottom-right
            if (row > 0 && col > 0) {
                blockTops.add((row - 1) + ", " + (col - 1));
            }

            result.add(blockTops);
        }

        return result;
    }
}
```

## Signature

```java
public List<List<String>> findCoveringBlocks(int m, int n, int[][] coordinates)
```

## Test cases

**Case 1**

```
Input:    m = 3
Input:    n = 3
Input:    coordinates = [[0, 0], [0, 1], [1, 1]]
Expected: [["0, 0"], ["0, 0", "0, 1"], ["0, 0", "0, 1", "1, 0", "1, 1"]]
```

**Case 2**

```
Input:    m = 3
Input:    n = 3
Input:    coordinates = [[0, 0]]
Expected: [["0, 0"]]
```

**Case 3**

```
Input:    m = 3
Input:    n = 3
Input:    coordinates = [[0, 1]]
Expected: [["0, 0", "0, 1"]]
```

**Case 4**

```
Input:    m = 4
Input:    n = 4
Input:    coordinates = [[2, 2]]
Expected: [["1, 1", "1, 2", "2, 1", "2, 2"]]
```

**Case 5**

```
Input:    m = 2
Input:    n = 2
Input:    coordinates = [[0, 0], [0, 1], [1, 0], [1, 1]]
Expected: [["0, 0"], ["0, 0"], ["0, 0"], ["0, 0"]]
```

**Case 6**

```
Input:    m = 4
Input:    n = 4
Input:    coordinates = [[3, 3]]
Expected: [["2, 2"]]
```

**Case 7**

```
Input:    m = 4
Input:    n = 4
Input:    coordinates = [[1, 3]]
Expected: [["0, 2", "1, 2"]]
```

**Case 8**

```
Input:    m = 5
Input:    n = 5
Input:    coordinates = [[0, 0], [2, 2], [4, 4], [0, 4]]
Expected: [["0, 0"], ["1, 1", "1, 2", "2, 1", "2, 2"], ["3, 3"], ["0, 3"]]
```
