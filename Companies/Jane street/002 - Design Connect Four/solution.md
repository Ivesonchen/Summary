# Design Connect Four

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | HARD |
| Topics | SIMULATION |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/68b93a9883188776facc8ff5/practice?questionId=68b93d5483188776facc8ff6 |

## Problem

*(This question is a variation of the LeetCode question [348. Design Tic-Tac-Toe](https://leetcode.com/problems/design-tic-tac-toe/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design a [Connect Four game](https://en.wikipedia.org/wiki/Connect_Four) played on a 6 × 7 grid, where two players, `"A"` and `"B"`, take turns dropping discs into columns. Each disc will occupy the **lowest available cell** within the chosen column. The first player to form **four consecutive discs** of their own horizontally, vertically, or diagonally wins the game. If the board fills without a winner, the game ends in a draw.

Implement the `ConnectFour` class:

* `ConnectFour()`
  Initializes the game with an empty 6 × 7 board.

* `String move(int col, String player)`
  Drops a disc for `player` into column `col` (0-indexed). Returns:

  * `"A"` or `"B"` if the move results in that player winning by forming four consecutive discs.
  * `"DRAW"` if the board is full and neither player has won.
  * `"PENDING"` if the game is still ongoing.

* `String printBoard()`
  Returns a string representation of the current board:

  * Each cell displays `"A"`, `"B"`, or a single space `" "` if empty.
  * Each row is shown as `"|cell0|cell1|cell2|cell3|cell4|cell5|cell6|"`, with spaces representing empty cells.
  * Rows are listed from top (row 0) to bottom (row 5), separated by newline characters (`"\n"`).

You may **assume all moves are valid**, no move will attempt to place a disc in a full column, and no moves will occur after the game has ended.

**Constraints:**
* 1 ≤ `moves.length` ≤ 42
* 0 ≤ `col` ≤ 6
* `player` is either `"A"` or `"B"`

**Example 1:**
> **Input:**
> ["ConnectFour", "move", "move", "move", "move", "move", "move", "move", "printBoard"]
> [[], [0, "A"], [1, "B"], [0, "A"], [1, "B"], [0, "A"], [1, "B"], [0, "A"], []]
>
> **Output:**
> [null, "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "A", "| | | | | | | |\n| | | | | | | |\n|A| | | | | | |\n|A|B| | | | | |\n|A|B| | | | | |\n|A|B| | | | | |"]
>
> **Explanation:**
> The final board state is as follows:
> ```
>    0 1 2 3 4 5 6
> 0 | | | | | | | |
> 1 | | | | | | | |
> 2 |A| | | | | | |
> 3 |A|B| | | | | |
> 4 |A|B| | | | | |
> 5 |A|B| | | | | |
> ```
> - `ConnectFour game = new ConnectFour();`
> - `game.move(0, "A");` // Returns "PENDING". "A" is placed in column 0, bottom row.
> - `game.move(1, "B");` // Returns "PENDING". "B" is placed in column 1, bottom row.
> - `game.move(0, "A");` // Returns "PENDING". "A" is placed above the previous "A" in column 0.
> - `game.move(1, "B");` // Returns "PENDING". "B" is placed above the previous "B" in column 1.
> - `game.move(0, "A");` // Returns "PENDING". "A" is placed in column 0.
> - `game.move(1, "B");` // Returns "PENDING". "B" is placed in column 1.
> - `game.move(0, "A");` // Returns "A". "A" achieves four in a vertical line and wins.
> - `game.printBoard();` // Returns the string representation of the board as shown above.

**Example 2:**
> **Input:**
>
> ["ConnectFour", "move", "move", "move", "move", "move", "move", "move", "printBoard"]
> [[], [0, "A"], [0, "B"], [1, "A"], [1, "B"], [2, "A"], [2, "B"], [3, "A"], []]
>
> **Output:**
> [null, "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "A", "| | | | | | | |\n| | | | | | | |\n| | | | | | | |\n| | | | | | | |\n|B|B|B| | | | |\n|A|A|A|A| | | |"]
>
> **Explanation:**
> The final board state is as follows:
>
> ```
>    0 1 2 3 4 5 6
> 0 | | | | | | | |
> 1 | | | | | | | |
> 2 | | | | | | | |
> 3 | | | | | | | |
> 4 |B|B|B| | | | |
> 5 |A|A|A|A| | | |
>
> ```

**Example 3:**
> **Input:**
> ["ConnectFour", "move", "move", "move", "move", "move", "move", "move", "move", "move", "move", "printBoard"]
> [[], [0, "A"], [1, "B"], [1, "A"], [2, "B"], [2, "A"], [3, "B"], [2, "A"], [3, "B"], [3, "A"], [4, "B"], []]
>
> **Output:**
> [null, "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "PENDING", "B", "| | | | | | | |\n| | | | | | | |\n| | | | | | | |\n| | |A|A| | | |\n| |A|A|B| | | |\n|A|B|B|B|B| | |"]
>
> **Explanation:**
> The final board state is as follows:
>
> ```
>    0 1 2 3 4 5 6
> 0 | | | | | | | |
> 1 | | | | | | | |
> 2 | | | | | | | |
> 3 | | |A|A| | | |
> 4 | |A|A|B| | | |
> 5 |A|B|B|B|B| | |
> ```

## 推荐算法

**模拟落子，再检查穿过新棋子的四条直线**

在合法的一步之前棋局还没结束，所以新出现的四连一定经过刚落下的棋子。同一条直线要把正反两侧的连续同色棋子合并，新棋子只算一次。

固定 6 行 7 列时单步时间和空间均为 O(1)。推广到 R 行 C 列，单步时间 O(R + C)，棋盘空间 O(RC)，打印另需 O(RC)。

## 伪代码

```text
初始化空棋盘，合法落子从选定列的最底行向上找第一个空位
填入玩家标记，依次检查横线、竖线和两条斜线
    先计入新棋子，再沿直线两侧数连续的同色棋子
    遇到边界或不同颜色就停止该方向，合计达到四个则返回赢家
没有赢家时，若顶行已满，返回 DRAW，否则返回 PENDING
需要展示棋盘时，按行输出当前格子
```

## Solution

```java
import java.util.*;
import java.math.*;

class ConnectFour {
    private static final int ROWS = 6;
    private static final int COLS = 7;
    private String[][] board;

    public ConnectFour() {
        board = new String[ROWS][COLS];

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = " ";
            }
        }
    }

    public String move(int col, String player) {
        // Find the lowest available row in the column
        int row = -1;
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][col].equals(" ")) {
                row = i;
                break;
            }
        }

        board[row][col] = player;

        if (checkWin(row, col, player)) {
            return player;
        }

        if (row == 0 && isBoardFull()) {
            return "DRAW";
        }

        return "PENDING";
    }

    private boolean checkWin(int row, int col, String player) {
        return checkDirection(row, col, player, 0, 1) || // horizontal
                checkDirection(row, col, player, 1, 0) || // vertical
                checkDirection(row, col, player, 1, 1) || // diagonal
                checkDirection(row, col, player, 1, -1); // anti-diagonal
    }

    private boolean checkDirection(int row, int col, String player, int deltaRow, int deltaCol) {
        int count = 1;

        // Check in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c].equals(player)) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }

        // Check in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c].equals(player)) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }

        return count >= 4;
    }

    private boolean isBoardFull() {
        for (int j = 0; j < COLS; j++) {
            if (board[0][j].equals(" ")) {
                return false;
            }
        }
        return true;
    }

    public String printBoard() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROWS; i++) {
            sb.append("|");
            for (int j = 0; j < COLS; j++) {
                sb.append(board[i][j]).append("|");
            }
            if (i < ROWS - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
```

## Signature

```java
public String move(int col, String player)
public String printBoard()
```

## Test cases

**Case 1**

```
# ConnectFour
Expected: null
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "A"
# printBoard
Expected: "| | | | | | | |\n| | | | | | | |\n|A| | | | | | |\n|A|B| | | | | |\n|A|B| | | | | |\n|A|B| | | | | |"
```

**Case 2**

```
# ConnectFour
Expected: null
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "A"
Expected: "A"
# printBoard
Expected: "| | | | | | | |\n| | | | | | | |\n| | | | | | | |\n| | | | | | | |\n|B|B|B| | | | |\n|A|A|A|A| | | |"
```

**Case 3**

```
# ConnectFour
Expected: null
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "B"
Expected: "B"
# printBoard
Expected: "| | | | | | | |\n| | | | | | | |\n| | | | | | | |\n| | |A|A| | | |\n| |A|A|B| | | |\n|A|B|B|B|B| | |"
```

**Case 4**

```
# ConnectFour
Expected: null
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "A"
Expected: "A"
# printBoard
Expected: "|B| | | | | | |\n|A| | | | | | |\n|B| | | | | | |\n|A| | | | | | |\n|B| | | | | | |\n|A|A|A|A| | | |"
```

**Case 5**

```
# ConnectFour
Expected: null
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 5
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 6
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 5
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 6
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 5
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 6
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 5
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 6
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 5
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 6
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 0
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 1
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 2
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 3
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 4
Input:    player = "B"
Expected: "PENDING"
# move
Input:    col = 5
Input:    player = "A"
Expected: "PENDING"
# move
Input:    col = 6
Input:    player = "B"
Expected: "DRAW"
# printBoard
Expected: "|B|A|B|A|B|A|B|\n|B|A|B|A|B|A|B|\n|B|A|B|A|B|A|B|\n|A|B|A|B|A|B|A|\n|A|B|A|B|A|B|A|\n|A|B|A|B|A|B|A|"
```
