# Four-in-a-row Game

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/680d8514286d3dbf97693ad4/practice?questionId=680d8976286d3dbf97693ad5 |

## Problem

Given a 2D array `board` filled with `"a"`, `"b"`, or `""`, determines whether a specified move `[x, y]` by player `"a"` or `"b"` will complete four consecutive pieces in a row, column, or either diagonal.

In another word, after placing the player's piece at the given coordinates `[x, y]`, return the player's name (`"a"` or `"b"`) if that move creates four in a line; otherwise return an empty string `""`.

**Constraints:**
- The board game has no winner before this move.
- Each cell is either `"a"`, `"b"`, or `""`.
- `[x, y]` is within bounds and currently empty.

**Example 1:**
> **Input:** board = [
&nbsp;&nbsp;["a", "", "b", ""],
&nbsp;&nbsp;["", "a", "b", ""],
&nbsp;&nbsp;["", "b", "a", ""],
&nbsp;&nbsp;["b", "",  "", ""]
], move = [3, 3], player = "a"
> **Output:** "a"
> **Explanation:** Placing `"a"` at (3, 3) completes a diagonal with four `"a"`s from (0, 0) → (1, 1) → (2, 2) → (3,3).

**Example 2:**
> **Input:** board = [
> &nbsp;&nbsp;["a","","b",""],
> &nbsp;&nbsp;["","a","b",""],
> &nbsp;&nbsp;["","a","b",""],
> &nbsp;&nbsp;["b","", "",""]
> ], move = [3, 3], player = "a"
> **Output:** ""

**Example 3:**
> **Input:** board = [
> &nbsp;&nbsp;["a","b","a","","","",""],
> &nbsp;&nbsp;["","b","b","b","","",""],
> &nbsp;&nbsp;["","a","b","a","","",""],
> &nbsp;&nbsp;["","b","a","b","","",""],
> &nbsp;&nbsp;["","a","b","a","","",""],
> &nbsp;&nbsp;["","b","a","b","","",""],
> &nbsp;&nbsp;["","a","b","a","","",""]
> ], move = [1, 4], player = "b"
> **Output:** "b"

## 推荐算法

**以新棋子为中心，沿四条直线向两端计数**

落子前没有赢家，新形成的四连一定穿过这次落点。落点可能在一段连线中间，所以同一条线的两个方向都要数，落点本身只能算一次。遇到空格或对手棋子时必须停止，不能隔空连接。

设棋盘有 m 行 n 列，按单格访问为常数计，四条线的扫描时间上界 O(m + n)，额外空间 O(1)。

## 伪代码

```text
把当前玩家的标记写入指定空格
分别检查穿过落点的横线、竖线和两条对角线
    将本条线的连续长度置为 1，代表刚落下的棋子
    向正反两个方向分别从相邻格开始走
        只要仍在棋盘内且标记与当前玩家相同，就累加长度并再走一格
    若这条线的总长度至少为 4，立即返回玩家名
四条线都不够长就返回空串
```

## Solution

```java
import java.util.List;

class Solution {
    public String gameWinner(List<List<String>> board, List<Integer> move, String player) {
        int m = board.size();
        int n = m > 0 ? board.get(0).size() : 0;
        int x = move.get(0);
        int y = move.get(1);
        board.get(x).set(y, player);

        // 2. Directions: (dx, dy) pairs for right, down, down-right, up-right
        int[][] directions = {
            {0, 1},
            {1, 0},
            {1, 1},
            {-1, 1}
        };

        // 3. For each direction, count consecutive pieces
        for (int[] dir : directions) {
            int dx = dir[0], dy = dir[1];
            int count = 1; // include the newly placed piece
            for (int sign : new int[]{1, -1}) {
                int i = x + dx * sign;
                int j = y + dy * sign;
                while (i >= 0 && i < m &&
                       j >= 0 && j < n &&
                       board.get(i).get(j).equals(player)) {
                    count++;
                    i += dx * sign;
                    j += dy * sign;
                }
            }
            if (count >= 4) {
                return player;
            }
        }

        return "";
    }
}
```

## Signature

```java
public String gameWinner(List<List<String>> board, List<Integer> move, String player)
```

## Test cases

**Case 1**

```
Input:    board = [["a", "", "b", ""], ["", "a", "b", ""], ["", "b", "a", ""], ["b", "", "", ""]]
Input:    move = [3, 3]
Input:    player = "a"
Expected: "a"
```

**Case 2**

```
Input:    board = [["a", "", "b", ""], ["", "a", "b", ""], ["", "a", "b", ""], ["b", "", "", ""]]
Input:    move = [3, 3]
Input:    player = "a"
Expected: ""
```

**Case 3**

```
Input:    board = [["a", "b", "a", "", "", "", ""], ["", "b", "b", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""]]
Input:    move = [1, 4]
Input:    player = "b"
Expected: "b"
```

**Case 4**

```
Input:    board = [["a", "", "", "", "", "", ""], ["a", "b", "", "", "", "", ""], ["a", "b", "a", "", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "b", "a", "b", "", "", ""]]
Input:    move = [3, 0]
Input:    player = "a"
Expected: "a"
```

**Case 5**

```
Input:    board = [["", "", "", "", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""]]
Input:    move = [0, 0]
Input:    player = "a"
Expected: "a"
```
