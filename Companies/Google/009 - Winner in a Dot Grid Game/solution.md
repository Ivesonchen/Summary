# Winner in a Dot Grid Game

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/69c81e3b21f6ab4226966b19/practice?questionId=69c81f4621f6ab4226966b28 |

## Problem

Two players are playing a stick-and-square game on a `9 x 9` grid of dots.

You are given `moves`, where `moves[i] = [r1, c1, r2, c2]` means a stick is placed between dot `(r1, c1)` and dot `(r2, c2)`.

Each move must connect two **adjacent** dots:
- horizontally adjacent dots, or
- vertically adjacent dots.

Two players make the moves alternatively. Specifically, Player 1 makes the 1st, 3rd, 5th, ... moves, and Player 2 makes the 2nd, 4th, 6th, ... moves.

The game ends immediately when **at least one** `1 x 1` square appears. A square is formed when all four of its sides have been placed.

Return the player number (`1` or `2`) who makes the winning move. If no move completes any `1 x 1` square, return `0`.

**Constraints:**
- 1 ≤ `moves.length` ≤ 100
- 1 ≤ `r1`, `c1`, `r2`, `c2` ≤ 9
- Each move connects two adjacent dots
- No duplicate stick is placed

**Example 1:**
> **Input:** moves = [[1, 1, 1, 2], [2, 1, 2, 2], [1, 1, 2, 1], [1, 2, 2, 2]]
> **Output:** 2
> **Explanation:** After the first three moves, the square in the top-left corner is still missing one side. The fourth move adds that last side, so Player 2 wins.
> ```
> Before the fourth move:
>     c1  c2
> r1  o---o
>     |   .
> r2  o---o
>
> After move 4:
>     c1  c2
> r1  o---o
>     |   |
> r2  o---o
> ```

**Example 2:**
> **Input:** moves = [[1, 1, 1, 2], [1, 2, 1, 3], [2, 1, 2, 2], [2, 2, 2, 3], [1, 1, 2, 1], [1, 3, 2, 3], [3, 1, 3, 2], [2, 2, 3, 2]]
> **Output:** 0
> **Explanation:** Final board state:
> ```
>     c1  c2  c3
> r1  o---o---o
>     |   .   |
> r2  o---o---o
>     .   |   .
> r3  o---o   o
> ```

**Example 3:**
> **Input:** moves = [[1, 1, 1, 2], [1, 2, 1, 3], [2, 1, 2, 2]]
> **Output:** 0
> **Explanation:** Final board state:
> ```
> Final board state:
>     c1  c2  c3
> r1  o---o---o
>     .   .   .
> r2  o---o   o
> ```

## 推荐算法

**按小方格的左上角记录已放好的边数**

新放的边最多属于两个单位方格，其他方格不可能在这一步闭合。题目保证边不重复，因此某个方格的计数第一次达到四时，当前玩家就赢了，无须区分四条边是谁放的。

走了 m 步。每步检查至多两个方格，时间 O(m)，固定的 9 行 9 列点阵只需 O(1) 空间。

## 伪代码

```text
将所有单位方格的边数清零，步数从 1 开始
按给定顺序放边
    横边取较小列号，找出它下方和上方的方格
    竖边取较小行号，找出它右侧和左侧的方格
    只保留左上角行列号都在 1 到 8 之间的方格
    给每个相邻方格加一条边
        若已集齐四边，奇数步立即返回 1，偶数步立即返回 2
所有边放完仍未闭合任何单位方格，返回 0
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findWinner(int[][] moves) {
        int[][] squareCounts = new int[9][9];

        for (int idx = 0; idx < moves.length; idx++) {
            int[] move = moves[idx];
            int r1 = move[0], c1 = move[1], r2 = move[2], c2 = move[3];
            List<int[]> squaresToUpdate = new ArrayList<>();

            if (r1 == r2) {
                // Horizontal edge
                int row = r1;
                int leftCol = Math.min(c1, c2);

                if (row <= 8) {
                    squaresToUpdate.add(new int[]{row, leftCol});  // Square below the edge
                }
                if (row - 1 >= 1) {
                    squaresToUpdate.add(new int[]{row - 1, leftCol});  // Square above the edge
                }
            } else {
                // Vertical edge
                int topRow = Math.min(r1, r2);
                int col = c1;

                if (col <= 8) {
                    squaresToUpdate.add(new int[]{topRow, col});  // Square right of the edge
                }
                if (col - 1 >= 1) {
                    squaresToUpdate.add(new int[]{topRow, col - 1});  // Square left of the edge
                }
            }

            for (int[] square : squaresToUpdate) {
                int r = square[0], c = square[1];
                squareCounts[r][c]++;
                if (squareCounts[r][c] == 4) {
                    return idx % 2 == 0 ? 1 : 2;
                }
            }
        }

        return 0;
    }
}
```

## Signature

```java
public int findWinner(int[][] moves)
```

## Test cases

**Case 1**

```
Input:    moves = [[1, 1, 1, 2], [2, 1, 2, 2], [1, 1, 2, 1], [1, 2, 2, 2]]
Expected: 2
```

**Case 2**

```
Input:    moves = [[1, 1, 1, 2], [1, 2, 1, 3], [2, 1, 2, 2], [2, 2, 2, 3], [1, 1, 2, 1], [1, 3, 2, 3], [3, 1, 3, 2], [2, 2, 3, 2]]
Expected: 0
```

**Case 3**

```
Input:    moves = [[1, 1, 1, 2], [1, 2, 1, 3], [2, 1, 2, 2]]
Expected: 0
```

**Case 4**

```
Input:    moves = [[4, 5, 4, 6], [4, 5, 5, 5], [5, 5, 5, 6], [4, 6, 5, 6]]
Expected: 2
```

**Case 5**

```
Input:    moves = [[2, 2, 2, 3], [1, 1, 1, 2], [2, 2, 3, 2], [1, 2, 1, 3], [3, 2, 3, 3], [2, 3, 3, 3]]
Expected: 2
```

**Case 6**

```
Input:    moves = [[1, 1, 1, 2], [3, 3, 3, 4], [2, 1, 2, 2], [3, 4, 4, 4], [1, 1, 2, 1], [1, 2, 1, 3], [2, 2, 2, 3], [1, 3, 2, 3], [1, 2, 2, 2]]
Expected: 1
```

**Case 7**

```
Input:    moves = [[8, 8, 8, 9], [8, 8, 9, 8], [9, 8, 9, 9], [8, 9, 9, 9]]
Expected: 2
```

**Case 8**

```
Input:    moves = []
Expected: 0
```
