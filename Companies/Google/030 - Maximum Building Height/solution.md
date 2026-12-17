# Maximum Building Height

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67c763516c89e288437c3025/practice?questionId=67c766dc6c89e288437c3026 |

## Problem

The city plans to allocate land for buildings and parking lots on a grid of equal-sized tiles. Each tile is either fixed as a parking lot ('P') or available for building ('-'). Some tiles may be marked as unusable (represented by 'X').

The planning rule requires that the height difference between any two adjacent tiles (up, down, left, or right) does not exceed one unit.
Consequently, a building tile can be constructed taller if it is further from any parking lot—the building's maximum height is determined by the minimum number of moves needed to reach a parking lot.

Your task is to determine the **maximum** building height that can be planned, which is the greatest number of steps (or moves) required to reach any building tile from the nearest parking lot.

**Constraints:**
- Adjacency includes only up, down, left, and right (diagonals are not considered).
- The parking lot locations are fixed.
- Unusable tiles ('X') cannot be used for buildings.

**Example 1:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1743438433/production/post/67c763516c89e288437c3025/qri0db264mfaxr4nicex.jpg" alt="" height="100" width="180"/>
>
> **Input:** [["P","-","-","X","-","-","-"],["-","X","-","-","-","X","-"],["-","-","X","-","-","-","-"],["X","-","-","-","X","-","P"]]
> **Output:** 5
> **Explanation:** The answer is 5 because it represents the maximum distance from any buildable tile ('-') such as (3,2), (3,3), or (0,4) to the nearest parking lot ('P'), and this is the highest height that the building can be built to meet all requirements.

**Example 2:**
>  **Input:** [[["P","X","-","-","-"],["-","X","X","X","-"],["-","-","X","-","-"],["-","X","X","X","-"],["-","-","-","X","P"]]]
> **Output:** 6

**Example 3:**
> **Input:** [[["P","-","-","X","-","-","-","-"],["-","X","-","X","-","X","-","-"],["-","-","-","-","X","-","-","-"],["-","X","X","-","-","X","X","-"],["-","-","-","-","-","-","-","-"],["-","X","-","X","-","-","X","-"],["-","-","-","-","X","-","-","-"],["-","-","-","-","-","-","-","P"]]]
> **Output:** 11

## 推荐算法

**从所有停车场同时出发，按最短距离逐层扩展**

从高度为零的停车场走到一格，每走一步最多升高一层，所以最近停车场的距离就是高度上界。把每格定为这个距离时，相邻两格的高度差至多一，恰好能达到上界。只考虑绕开 X 后能到达的地块。

网格有 m 行 n 列。每格最多入队一次，时间 O(mn)，在网格上标记访问状态，队列最坏占 O(mn) 空间。

## 伪代码

```text
扫描网格，把所有 P 同时放入队列，当前高度为 0
每轮先记下队列长度，只处理这一层的格子
    查看每格的四个正交邻格，略过越界处和所有不是减号的格子
    把新到达的建筑地块标成已访问，再加入下一层队列
    整层处理完，若下一层非空就将高度加一
队列清空时返回高度，没有可达建筑地块时返回 0
```

## Solution

```java
import java.util.*;

public class Solution {
    public int bfs(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 'P') queue.add(new int[]{r, c});
            }
        }
        int[] dir = {-1, 0, 1, 0, -1};
        int height = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.remove();
                for (int d = 0; d < 4; d++) {
                    int r = cell[0] + dir[d], c = cell[1] + dir[d + 1];
                    if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] != '-') continue;
                    grid[r][c] = 'V';
                    queue.add(new int[]{r, c});
                }
            }
            if (!queue.isEmpty()) height++;
        }
        return height;
    }
}
```

## Signature

```java
public int bfs(char[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [["P", "-", "-", "X", "-", "-", "-"], ["-", "X", "-", "-", "-", "X", "-"], ["-", "-", "X", "-", "-", "-", "-"], ["X", "-", "-", "-", "X", "-", "P"]]
Expected: 5
```

**Case 2**

```
Input:    grid = [["P", "X", "-", "-", "-"], ["-", "X", "X", "X", "-"], ["-", "-", "X", "-", "-"], ["-", "X", "X", "X", "-"], ["-", "-", "-", "X", "P"]]
Expected: 6
```

**Case 3**

```
Input:    grid = [["P", "-", "-", "X", "-", "-", "-", "-"], ["-", "X", "-", "X", "-", "X", "-", "-"], ["-", "-", "-", "-", "X", "-", "-", "-"], ["-", "X", "X", "-", "-", "X", "X", "-"], ["-", "-", "-", "-", "-", "-", "-", "-"], ["-", "X", "-", "X", "-", "-", "X", "-"], ["-", "-", "-", "-", "X", "-", "-", "-"], ["-", "-", "-", "-", "-", "-", "-", "P"]]
Expected: 11
```
