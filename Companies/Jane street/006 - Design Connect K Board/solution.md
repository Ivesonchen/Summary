# Design Connect K Board

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/69c19a7421f6ab4226964bf5/practice?questionId=69c19a8521f6ab4226964bf7 |

## Problem

Design a **Connect K** game board that supports two players, `'B'` and `'R'`, placing pieces on an infinitely extending grid. The board grows left, right, and upward as needed, with columns indexed by any integer (..., `-2`, `-1`, `0`, `1`, `2`, ...). Height `0` is the lowest row. The board never extends below it.

Each time a player places a piece in a column, the new piece is inserted at the **bottom** of that column, pushing every existing piece in that column **up by one height**.

Implement the `ConnectKGame` class:

- `ConnectKGame(int k)` Initializes the game with a win condition of `k` consecutive pieces.

- `String move(char player, int column)` Places `player`'s piece (`'B'` or `'R'`) at the bottom of `column`. After each placement, checks whether either player now has `k` consecutive pieces in a line horizontally, vertically, or diagonally.
  - Returns `"NO WINNER"` if this move does not result in a win.
  - Returns `"B WINS"` if player B wins.
  - Returns `"R WINS"` if player R wins.
  - Returns `"DRAW"` if both players **simultaneously** reach `k` consecutive pieces.

- `String printBoard()` Returns a string representing the current board state.
  - Rows are ordered from the **highest occupied height** down to height `0` (top to bottom).
  - Columns are ordered from the **leftmost** occupied column to the rightmost (left to right).
  - Each cell displays `'B'`, `'R'`, or `'.'` for an empty cell. Rows are separated by `'\n'`.
  - Returns `""` if the board is empty.

**Constraints:**
- 1 ≤ `k` ≤ 100
- -10<sup>4</sup> ≤ `column` ≤ 10<sup>4</sup>
- `player` is always `'B'` or `'R'`
- The number of `move` calls will not exceed 10<sup>4</sup>

**Example:**

> **Input:**
> ["ConnectKGame", "move", "move", "move", "move", "move", "move", "move", "move", "move", "move", "move", "printBoard"]
> [[3], ["B", 0], ["R", 2], ["B", 1], ["R", 2], ["B", 3], ["R", -1], ["B", 1], ["R", 1], ["B", 3], ["B", 4], ["R", 2], []]
>
> **Output:**
> [null, "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "NO WINNER", "R WINS", "..BR..\n..BRB.\nRBRRBB"]
>
> **Explanation:**
> The final board state is as follows:
> ```
>  . . B R . .
>  . . B R B .
>  R B R R B B
> -------------
> -1 0 1 2 3 4
> ```
> - `ConnectKGame game = new ConnectKGame(3);`
> - `game.move('B', 0);` // Returns "NO WINNER". 'B' is placed at the bottom of column 0.
> - `game.move('R', 2);` // Returns "NO WINNER". 'R' is placed at the bottom of column 2.
> - `game.move('B', 1);` // Returns "NO WINNER". 'B' is placed at the bottom of column 1.
> - `game.move('R', 2);` // Returns "NO WINNER". 'R' is inserted at the bottom of column 2, pushing the existing R up to height 1.
> - `game.move('B', 3);` // Returns "NO WINNER".
> - `game.move('R', -1);` // Returns "NO WINNER". 'R' is placed in column -1 (the board extends to the left).
> - `game.move('B', 1);` // Returns "NO WINNER". 'B' is inserted at the bottom of column 1, pushing the existing 'B' up.
> - `game.move('R', 1);` // Returns "NO WINNER". 'R' is inserted at the bottom of column 1.
> - `game.move('B', 3);` // Returns "NO WINNER". 'B' is inserted at the bottom of column 3.
> - `game.move('B', 4);` // Returns "NO WINNER".
> - `game.move('R', 2);` // Returns "R WINS". 'R' is inserted at the bottom of column 2, pushing both existing R pieces up. Column 2 now contains three consecutive 'R' pieces (heights 0, 1, 2), forming a vertical line of length k = 3.
> - `game.printBoard();` // Returns "..BR..\n..BRB.\nRBRRBB".

## 推荐算法

**按列存放棋子，检查穿过变动列的所有横线和斜线**

棋子从底部插入，整列原有棋子都上移，可能让对手连线。按用例在首次判胜或平局后结束，因此新连线一定经过这一列。列内原有的上下邻接关系不变，新增竖线只可能从最底下这枚棋子开始。

已有 n 枚棋，变动列插入后高 h，打印范围高 H、宽 W。初始化时间 O(1)，落子平均时间 O(hk)，打印时间 O(HW)。棋盘空间 O(n)，打印结果占 O(HW) 空间。

## 伪代码

```text
初始化空的列映射，列号可以是负数，每列从下往上存
落子时把新棋子插到指定列的第 0 位，原棋子整体上移
    检查该列最下面 k 枚是否全为当前玩家的颜色
    对两种颜色，逐个检查本列每个高度所在的横线和两条斜线
        沿每条线向两侧各看至多 k − 1 格，空格、异色或低于地面都会打断连续计数
    双方都达到 k 连返回 DRAW，一方达到就返回 B WINS 或 R WINS，否则返回 NO WINNER
打印空棋盘返回空串，否则从最高行到地面，每行从最左列写到最右列
    空格写成点号，行间加换行符，返回整幅棋盘
```

## Solution

```java
import java.util.*;

class ConnectKGame {
    private final int k;
    private final Map<Integer, List<Character>> columns;

    public ConnectKGame(int k) {
        this.k = k;
        this.columns = new HashMap<>();
    }

    public String move(char player, int column) {
        if (!columns.containsKey(column)) {
            columns.put(column, new ArrayList<>());
        }
        columns.get(column).add(0, player); // index 0 = height 0; existing pieces shift up

        char opponent = (player == 'B') ? 'R' : 'B';

        boolean playerWins = checkVertical(player, column) || checkAnyHorizontal(player, column)
                || checkAnyDiagonal(player, column);

        // Vertical omitted: shifting can't newly form a vertical run for the opponent.
        boolean opponentWins = checkAnyHorizontal(opponent, column) || checkAnyDiagonal(opponent, column);

        if (playerWins && opponentWins) {
            return "DRAW";
        }
        if (playerWins) {
            return player + " WINS";
        }
        if (opponentWins) {
            return opponent + " WINS";
        }
        return "NO WINNER";
    }

    public String printBoard() {
        if (columns.isEmpty()) {
            return "";
        }
        int minCol = Collections.min(columns.keySet());
        int maxCol = Collections.max(columns.keySet());
        int maxHeight = 0;
        for (List<Character> colPieces : columns.values()) {
            maxHeight = Math.max(maxHeight, colPieces.size() - 1);
        }

        StringBuilder sb = new StringBuilder();
        for (int h = maxHeight; h >= 0; h--) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            for (int col = minCol; col <= maxCol; col++) {
                sb.append(getPiece(col, h));
            }
        }
        return sb.toString();
    }

    private boolean checkVertical(char player, int col) {
        List<Character> colPieces = columns.get(col);
        if (colPieces.size() < k) {
            return false;
        }
        for (int h = 0; h < k; h++) {
            if (colPieces.get(h) != player) {
                return false;
            }
        }
        return true;
    }

    private boolean checkAnyHorizontal(char player, int col) {
        int colHeight = columns.get(col).size();
        for (int h = 0; h < colHeight; h++) {
            if (checkHorizontal(player, col, h)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkHorizontal(char player, int centerCol, int height) {
        int count = 0;
        for (int col = centerCol - k + 1; col <= centerCol + k - 1; col++) {
            if (getPiece(col, height) == player) {
                count++;
                if (count >= k) {
                    return true;
                }
            } else {
                count = 0;
            }
        }
        return false;
    }

    private boolean checkAnyDiagonal(char player, int col) {
        int colHeight = columns.get(col).size();
        for (int h = 0; h < colHeight; h++) {
            if (checkDiagonalLine(player, col, h, 1)) {
                return true;
            }
            if (checkDiagonalLine(player, col, h, -1)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDiagonalLine(char player, int centerCol, int height, int dh) {
        int count = 0;
        for (int i = -(k - 1); i <= k - 1; i++) {
            int h = height + i * dh;
            if (h < 0) {
                count = 0;
                continue;
            }
            if (getPiece(centerCol + i, h) == player) {
                count++;
                if (count >= k)
                    return true;
            } else {
                count = 0;
            }
        }
        return false;
    }

    private char getPiece(int col, int height) {
        List<Character> colPieces = columns.get(col);
        if (colPieces == null || height >= colPieces.size()) {
            return '.';
        }
        return colPieces.get(height);
    }
}
```

## Signature

```java
public String move(char player, int column)
public String printBoard()
```

## Test cases

**Case 1**

```
# ConnectKGame
Input:    arg0 = 3
Expected: null
# move
Input:    player = "B"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 3
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = -1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 3
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 4
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "R WINS"
# printBoard
Expected: "..BR..\n..BRB.\nRBRRBB"
```

**Case 2**

```
# ConnectKGame
Input:    arg0 = 4
Expected: null
# move
Input:    player = "R"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 5
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 6
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 7
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 3
Expected: "R WINS"
# printBoard
Expected: "RRRR.BBB"
```

**Case 3**

```
# ConnectKGame
Input:    arg0 = 3
Expected: null
# move
Input:    player = "R"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "R WINS"
# printBoard
Expected: "R..\nBR.\nBBR"
```

**Case 4**

```
# ConnectKGame
Input:    arg0 = 3
Expected: null
# move
Input:    player = "R"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "R WINS"
# printBoard
Expected: ".R.\n.B.\n.B.\nRRR"
```

**Case 5**

```
# ConnectKGame
Input:    arg0 = 3
Expected: null
# move
Input:    player = "R"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 0
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 2
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 2
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 2
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "R"
Input:    column = 1
Expected: "NO WINNER"
# move
Input:    player = "B"
Input:    column = 1
Expected: "DRAW"
# printBoard
Expected: "RRR\nBRB\nBBB"
```
