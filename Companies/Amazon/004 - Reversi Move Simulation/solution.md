# Reversi Move Simulation

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/69c0a16521f6ab42269647a7/practice?questionId=69c3477921f6ab42269655fa |

## Problem

*(This question is a variation of the LeetCode question [1958. Check if Move is Legal
](https://leetcode.com/problems/check-if-move-is-legal/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are simulating a single move in the board game [Reversi](https://en.wikipedia.org/wiki/Reversi) on an `n x n` board.

Each cell in `board` contains `'B'`, `'W'`, or `'.'`, where `'B'` represents a black piece, `'W'` represents a white piece, and `'.'` represents an **empty** cell. You are also given `row`, `col`, and `player`, and you need to return the board after trying to place `player` at position `(row, col)`.

After the new piece is placed, opponent pieces may be flipped. A flip happens when there is a sequence of **one or more** consecutive opponent pieces in a single straight line starting from the new piece, and another piece of the current player immediately follows that sequence. This can happen in any of the **8 directions**: horizontal, vertical, or diagonal. Every opponent piece in each valid bounded sequence must be flipped to the current player's color.

Your task is to return the new `board` after the potential movement. If the move is **out of bounds**, the target cell is not empty, or the move flips no pieces, return `board` unchanged.

**Constraints:**
- 1 ≤ `n` ≤ 100
- `board.length` = `board[i].length` = `n`
- `board[i][j]` is `'B'`, `'W'`, or `'.'`
- `player` is either `'B'` or `'W'`

**Example 1:**
> **Input:** board = ["....", ".WB.", ".BW.", "...."], row = 1, col = 0, player = "B"
> **Output:** ["....", "BBB.", ".BW.", "...."]
> **Explanation:**
> <img src="https://assets.hack2hire.com/post/69c0a16521f6ab42269647a7/80d05a4f-70c6-48e2-bc9d-dfb4e642b2df_20260423.png" alt="" height="300" width="580" />
> Placing a black piece at (1, 0) creates a horizontal line where the white piece at (1, 1) is directly between two black pieces, so it is flipped. No other direction forms a valid bounded sequence.

**Example 2:**
> **Input:** board = ["...", ".W.", ".B."], row = 0, col = 1, player = "B"
> **Output:** [".B.", ".B.", ".B."]

**Example 3:**
> **Input:** board = ["...", ".W.", "..B"], row = 0, col = 0, player = "B"
> **Output:** ["B..", ".B.", "..B"]

## 推荐算法

**从落点向八方试探，确认夹住后再统一翻转**

连续相邻的对方棋子只有在远端遇到己方棋子时才会翻转。先收集每个方向的候选，不要一边走一边改棋盘，否则遇到空格或边界时就无法取消错误的翻转。

边长为 n 时，八向检查时间 O(n)，复制与输出棋盘后总时间和空间均为 O(n²)。

## 伪代码

```text
检查玩家、边界和落点是否为空，非法时返回未改变的棋盘
对八个方向各建一条临时路径，沿直线收集连续的对方棋子
    只有路径非空且下一个格子是己方棋子，才加入待翻转清单
若没有任何方向能夹住棋子，保持原棋盘
否则放下新棋子，把清单里的位置全部改成己方颜色
逐行生成并返回新的棋盘
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String[] simulateMove(String[] board, int row, int col, String player) {
        int size = board.length;
        if (size == 0) {
            return new String[0];
        }
        if (!player.equals("B") && !player.equals("W")) {
            return board.clone();
        }
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return board.clone();
        }
        if (board[row].charAt(col) != '.') {
            return board.clone();
        }

        String foe = player.equals("B") ? "W" : "B";
        char[][] grid = new char[size][];
        for (int i = 0; i < size; i++) {
            grid[i] = board[i].toCharArray();
        }

        int[][] dirs = {
            {-1, -1},
            {-1, 0},
            {-1, 1},
            {0, -1},
            {0, 1},
            {1, -1},
            {1, 0},
            {1, 1}
        };
        List<int[]> flips = new ArrayList<>();

        for (int[] dir : dirs) {
            int dr = dir[0];
            int dc = dir[1];
            int nr = row + dr;
            int nc = col + dc;
            List<int[]> path = new ArrayList<>();

            // Only bounded runs of opponent pieces can be captured.
            while (nr >= 0 && nr < size && nc >= 0 && nc < size && grid[nr][nc] == foe.charAt(0)) {
                path.add(new int[]{nr, nc});
                nr += dr;
                nc += dc;
            }

            if (!path.isEmpty() && nr >= 0 && nr < size && nc >= 0 && nc < size && grid[nr][nc] == player.charAt(0)) {
                flips.addAll(path);
            }
        }

        if (flips.isEmpty()) {
            return board.clone();
        }

        grid[row][col] = player.charAt(0);
        for (int[] flip : flips) {
            int nr = flip[0];
            int nc = flip[1];
            grid[nr][nc] = player.charAt(0);
        }

        String[] result = new String[size];
        for (int i = 0; i < size; i++) {
            result[i] = new String(grid[i]);
        }
        return result;
    }
}
```

## Signature

```java
public String[] simulateMove(String[] board, int row, int col, String player)
```

## Test cases

**Case 1**

```
Input:    board = ["....", ".WB.", ".BW.", "...."]
Input:    row = 1
Input:    col = 0
Input:    player = "B"
Expected: ["....", "BBB.", ".BW.", "...."]
```

**Case 2**

```
Input:    board = ["...", ".W.", ".B."]
Input:    row = 0
Input:    col = 1
Input:    player = "B"
Expected: [".B.", ".B.", ".B."]
```

**Case 3**

```
Input:    board = ["...", ".W.", "..B"]
Input:    row = 0
Input:    col = 0
Input:    player = "B"
Expected: ["B..", ".B.", "..B"]
```

**Case 4**

```
Input:    board = ["B.B.B", ".WWW.", "BW.WB", ".WWW.", "B.B.B"]
Input:    row = 2
Input:    col = 2
Input:    player = "B"
Expected: ["B.B.B", ".BBB.", "BBBBB", ".BBB.", "B.B.B"]
```

**Case 5**

```
Input:    board = ["BW", ".."]
Input:    row = 0
Input:    col = 0
Input:    player = "W"
Expected: ["BW", ".."]
```

**Case 6**

```
Input:    board = ["...", ".W.", "..."]
Input:    row = 0
Input:    col = 1
Input:    player = "B"
Expected: ["...", ".W.", "..."]
```

**Case 7**

```
Input:    board = [".WWB", "W.W.", "W..B", "B..B"]
Input:    row = 0
Input:    col = 0
Input:    player = "B"
Expected: ["BBBB", "B.W.", "B..B", "B..B"]
```

**Case 8**

```
Input:    board = ["."]
Input:    row = 0
Input:    col = 0
Input:    player = "B"
Expected: ["."]
```
