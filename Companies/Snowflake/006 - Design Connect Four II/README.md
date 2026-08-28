# Design Connect Four II

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | MATRIX |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/69bdbad51cbff60a929beb22/practice?questionId=69bdbad91cbff60a929beb23 |

## Problem

Design and implement a *Connect Four* style game board that supports dropping colored pieces into columns. In this board game, pieces fall vertically under gravity and settle at the **lowest available** position in the chosen column.

Implement the `ConnectFourBoard` class:

- `ConnectFourBoard(int rows, int cols)` Initializes a game board with the specified number of `rows` (height) and `cols` (width). All cells start empty, represented by the character `'0'`.

- `char[][] drop(char color, int col)` Drops a piece of the specified `color` into column `col`. The piece falls to the lowest available row in that column. Returns an independent copy of the current board state as a 2D character array after the drop operation.
  - Empty cells are represented by `'0'`
  - Colored pieces are represented by their characters (e.g., `'R'` for red, `'Y'` for yellow, `'B'` for blue)
  - If the column is already full, the board remains unchanged

**Constraints:**
- 2 ≤ `rows` ≤ 100
- 2 ≤ `cols` ≤ 100
- 0 ≤ `col` < `cols`
- `color` can be any character except `'0'` (which represents empty cells)

**Example:**

> **Input:**
> ["ConnectFourBoard", "drop", "drop", "drop", "drop"]
> [[3, 3], ['Y', 1], ['Y', 1], ['Y', 1], ['Y', 1]]
>
> **Output:**
> [null, [["0", "0", "0"], ["0", "0", "0"], ["0", "Y", "0"]], [["0", "0", "0"], ["0", "Y", "0"], ["0", "Y", "0"]], [["0", "Y", "0"], ["0", "Y", "0"], ["0", "Y", "0"]], [["0", "Y", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]]
>
> **Explanation:** 
> <img src="https://assets.hack2hire.com/post/69bdbad51cbff60a929beb22/69b2645d-06a4-40f9-ae9e-481a67e85b47_20260331.png" alt="" height="100" width="500" />
>
>The board state changes are tracked as follows:
> - `ConnectFourBoard board = new ConnectFourBoard(3, 3);` // Initialize a 3 x 3 board.
> - `board.drop('Y', 1);` // Returns [["0", "0", "0"], ["0", "0", "0"], ["0", "Y", "0"]]. The yellow piece falls to the bottom row (row 2) of column 1.
> - `board.drop('Y', 1);` // Returns [["0", "0", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]. The yellow piece falls to row 1 of column 1.
> - `board.drop('Y', 1);` // Returns [["0", "Y", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]. The yellow piece fills the top row (row 0) of column 1.
> - `board.drop('Y', 1);` // Returns [["0", "Y", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]. Column 1 is full, so the board remains unchanged.

## Signature

```java
public char[][] drop(char color, int col)
```

## Test cases

**Case 1**

```
# ConnectFourBoard
Input:    arg0 = 3
Input:    arg1 = 3
Expected: null
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "0", "0"], ["0", "0", "0"], ["0", "Y", "0"]]
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "0", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "Y", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "Y", "0"], ["0", "Y", "0"], ["0", "Y", "0"]]
```

**Case 2**

```
# ConnectFourBoard
Input:    arg0 = 2
Input:    arg1 = 2
Expected: null
# drop
Input:    color = "R"
Input:    col = 0
Expected: [["0", "0"], ["R", "0"]]
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "0"], ["R", "Y"]]
```

**Case 3**

```
# ConnectFourBoard
Input:    arg0 = 3
Input:    arg1 = 4
Expected: null
# drop
Input:    color = "R"
Input:    col = 0
Expected: [["0", "0", "0", "0"], ["0", "0", "0", "0"], ["R", "0", "0", "0"]]
# drop
Input:    color = "Y"
Input:    col = 3
Expected: [["0", "0", "0", "0"], ["0", "0", "0", "0"], ["R", "0", "0", "Y"]]
# drop
Input:    color = "B"
Input:    col = 0
Expected: [["0", "0", "0", "0"], ["B", "0", "0", "0"], ["R", "0", "0", "Y"]]
# drop
Input:    color = "G"
Input:    col = 3
Expected: [["0", "0", "0", "0"], ["B", "0", "0", "G"], ["R", "0", "0", "Y"]]
```

**Case 4**

```
# ConnectFourBoard
Input:    arg0 = 2
Input:    arg1 = 3
Expected: null
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "0", "0"], ["0", "Y", "0"]]
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "Y", "0"], ["0", "Y", "0"]]
# drop
Input:    color = "Y"
Input:    col = 1
Expected: [["0", "Y", "0"], ["0", "Y", "0"]]
# drop
Input:    color = "R"
Input:    col = 2
Expected: [["0", "Y", "0"], ["0", "Y", "R"]]
```

**Case 5**

```
# ConnectFourBoard
Input:    arg0 = 4
Input:    arg1 = 3
Expected: null
# drop
Input:    color = "R"
Input:    col = 2
Expected: [["0", "0", "0"], ["0", "0", "0"], ["0", "0", "0"], ["0", "0", "R"]]
# drop
Input:    color = "B"
Input:    col = 2
Expected: [["0", "0", "0"], ["0", "0", "0"], ["0", "0", "B"], ["0", "0", "R"]]
# drop
Input:    color = "Y"
Input:    col = 2
Expected: [["0", "0", "0"], ["0", "0", "Y"], ["0", "0", "B"], ["0", "0", "R"]]
# drop
Input:    color = "G"
Input:    col = 2
Expected: [["0", "0", "G"], ["0", "0", "Y"], ["0", "0", "B"], ["0", "0", "R"]]
# drop
Input:    color = "P"
Input:    col = 2
Expected: [["0", "0", "G"], ["0", "0", "Y"], ["0", "0", "B"], ["0", "0", "R"]]
```
