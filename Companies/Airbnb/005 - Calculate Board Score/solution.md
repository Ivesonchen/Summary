# Calculate Board Score

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/6a0233312608e589a944a29c/practice?questionId=6a02333a2608e589a944a29d |

## Problem

You are given a game board as a 2D string array, `board`, where `board[r][c]` is the tile at row `r`, column `c`. Every tile is a 2-character string: the first character is an uppercase letter identifying its terrain type, and the second character is a digit from 0 to 9 representing its crown count.

An **area** is a maximal group of orthogonally adjacent tiles (sharing an edge, not a corner) that all share the same terrain type. The score for an area is its **size** (number of tiles) multiplied by its total crown count.

Return the total board score, which is the sum of scores across all areas.

**Constraints:**
- 1 ≤ `board.length` ≤ 100
- 1 ≤ number of tiles in each row ≤ 100
- Each tile is exactly 2 characters: one uppercase terrain letter followed by one crown digit (`0`-`9`)
- All rows contain the same number of tiles
- Adjacency is orthogonal only (up, down, left, right); diagonals do not count

**Example 1:**
> **Input:** board = [["L0","W1","W1","W0","F2"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["W0","W0","T0","T0","T0"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["W0","W1","T0","R2","R1"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["L0","K0","L1","L0","L0"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["R0","C2","C0","L1","T0"]]
> **Output:** 41
> **Explanation:**
> <img src="https://assets.hack2hire.com/post/6a0233312608e589a944a29c/582bcfe7-b327-4bf2-8600-e004bf1c6ebe_20260515.png" alt="" height="400" width="500" />
> The large W region spans 7 connected tiles with 3 total crowns, contributing 7 × 3 = 21. The L region at the bottom spans 4 tiles with 2 crowns (score 8). The F tile has 2 crowns (score 2), the R pair has 3 crowns (score 6), and the C pair has 2 crowns (score 4). All remaining areas have zero crowns.
>
> Total: 21 + 8 + 2 + 6 + 4 = 41.

**Example 2:**
> **Input:** board = [["W1","F0","F2"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["W0","W2","F1"]]
> **Output:** 18

**Example 3:**
> **Input:** board = [["G1","G2","W0","S1"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["G0","W0","W1","S0"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["S2","S1","W0","G0"]]
> **Output:** 21

## 推荐算法

**按地形做广度优先搜索，逐块计算面积与皇冠乘积**

得分取决于整片连通区域，而不是某个格子。只沿上下左右相同地形扩张，哪怕一格没有皇冠也会增加面积。整块搜索结束后再做乘法。

R 行 C 列的棋盘时间 O(RC)，地形、皇冠、访问标记和队列共需 O(RC) 空间。

## 伪代码

```text
把每格的地形字母和皇冠数拆开，总分置零
扫描棋盘，每遇到未访问的格子，就用它开启一个新区域
    将起点标记后入队，面积和皇冠数都从 0 开始
    每取出一格，面积加一，并累加该格的皇冠
    将四邻中同地形、未访问的格子标记并入队
    队列清空后，给总分加上本区面积乘皇冠总数
返回所有区域的总分
```

## Solution

```java
import java.util.*;

class Solution {
    public int calculateScore(String[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        char[][] terrain = new char[rows][cols];
        int[][] crowns = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                terrain[r][c] = board[r][c].charAt(0);
                crowns[r][c] = board[r][c].charAt(1) - '0';
            }
        }

        boolean[][] visited = new boolean[rows][cols];
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int totalScore = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c]) {
                    // BFS to collect one connected area
                    char type = terrain[r][c];
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[] {r, c});
                    visited[r][c] = true;
                    int areaSize = 0;
                    int areaCrowns = 0;

                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        int row = cell[0];
                        int col = cell[1];
                        areaSize = areaSize + 1;
                        areaCrowns = areaCrowns + crowns[row][col];

                        for (int[] dir : dirs) {
                            int nr = row + dir[0];
                            int nc = col + dir[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc]
                                    && terrain[nr][nc] == type) {
                                visited[nr][nc] = true;
                                queue.offer(new int[] {nr, nc});
                            }
                        }
                    }

                    totalScore = totalScore + areaSize * areaCrowns;
                }
            }
        }

        return totalScore;
    }
}
```

## Signature

```java
public int calculateScore(String[][] board)
```

## Test cases

**Case 1**

```
Input:    board = [["L0", "W1", "W1", "W0", "F2"], ["W0", "W0", "T0", "T0", "T0"], ["W0", "W1", "T0", "R2", "R1"], ["L0", "K0", "L1", "L0", "L0"], ["R0", "C2", "C0", "L1", "T0"]]
Expected: 41
```

**Case 2**

```
Input:    board = [["W1", "F0", "F2"], ["W0", "W2", "F1"]]
Expected: 18
```

**Case 3**

```
Input:    board = [["G1", "G2", "W0", "S1"], ["G0", "W0", "W1", "S0"], ["S2", "S1", "W0", "G0"]]
Expected: 21
```

**Case 4**

```
Input:    board = [["G1", "G2", "W0", "G1", "G2"], ["G0", "G1", "W0", "G0", "G1"], ["W0", "W0", "W1", "W0", "W0"], ["G2", "G1", "W0", "G2", "G1"], ["G1", "G0", "W0", "G1", "G0"]]
Expected: 73
```

**Case 5**

```
Input:    board = [["G1", "G2", "G0", "G1", "G2"], ["W0", "W1", "W2", "W0", "W1"], ["S2", "S1", "S0", "S2", "S1"], ["G2", "G1", "G0", "G2", "G1"], ["W1", "W0", "W2", "W1", "W0"]]
Expected: 130
```

**Case 6**

```
Input:    board = [["G1", "G2", "W0", "W1", "S1"], ["G2", "G3", "W0", "W1", "S1"], ["S2", "S3", "S1", "G1", "S1"], ["G1", "G2", "W0", "W1", "S1"], ["G1", "G2", "W0", "W1", "S1"]]
Expected: 116
```

**Case 7**

```
Input:    board = [["G5"]]
Expected: 5
```

**Case 8**

```
Input:    board = [["F0", "F0", "F0"], ["F0", "F0", "F0"]]
Expected: 0
```
