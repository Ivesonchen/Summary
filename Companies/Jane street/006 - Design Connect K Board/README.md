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
