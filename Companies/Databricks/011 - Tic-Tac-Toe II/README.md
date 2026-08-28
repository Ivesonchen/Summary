# Tic-Tac-Toe II

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/684c9251cab8e9bb7ea93aeb/practice?questionId=684cd590cab8e9bb7ea93b11 |

## Problem

*(This question is a variation of the LeetCode question [348. Design Tic-Tac-Toe](https://leetcode.com/problems/design-tic-tac-toe/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design a generalized Tic-Tac-Toe game on an `n × m` board for two players, where a player wins by placing `k` of their marks consecutively in a **horizontal**, **vertical**, or **diagonal** line:

1. A move is guaranteed to be valid and is placed on an empty block.
2. Once a winning condition is reached, no more moves are allowed.
3. A player who succeeds in placing `k` of their marks in a horizontal, vertical, or diagonal row wins the game.

Implement the `TicTacToe` class:

* `TicTacToe(int n, int m, int k)`
  Initializes an `n × m` empty board and sets the win condition to `k` in a row.
* `int move(int row, int col, int player)` Indicates that the player with id `player` plays at the cell `(row, col)` of the board. The move is guaranteed to be a valid move, and the two players alternate in making moves. Return
  - `0` if there is no winner after the move,
  - `1` if player 1 is the winner after the move, or
  - `2` if player 2 is the winner after the move.

**Constraints:**

* 1 ≤ `n`, `m` ≤ `$$10^4$$`
*  1 ≤ `k` ≤ `$$10^4$$`
* At most `$$10^5$$` calls to `move`

**Example:**

> **Input:**
> ["TicTacToe", "move", "move", "move", "move", "move", "move", "move"]
> [[4, 6, 4], [0, 2, 1], [0, 3, 2], [1, 2, 1], [1, 3, 2], [2, 2, 1], [2, 3, 2], [3, 2, 1]]
>
> **Output:**
> [null, 0, 0, 0, 0, 0, 0, 1]
>
> **Explanation:**
> `TicTacToe game = new TicTacToe(4, 6, 4);` // Initializes a 4 × 6 board with win length k = 4.
>
> `game.move(0, 2, 1);` // return 0 (no one wins)
> | | |X| | | |
> | | | | | | |    // Player 1 makes a move at (0,2).
> | | | | | | |
> | | | | | | |
> 
> `game.move(0, 3, 2);` // return 0 (no one wins)
> | | |X|O| | |
> | | | | | | |    // Player 2 makes a move at (0,3).
> | | | | | | |
> | | | | | | |
> 
> `game.move(1, 2, 1);` // return 0 (no one wins)
> | | |X|O| | |
> | | |X| | | |    // Player 1 makes a move at (1,2).
> | | | | | | |
> | | | | | | |
> 
> `game.move(1, 3, 2);` // return 0 (no one wins)
> | | |X|O| | |
> | | |X|O| | |    // Player 2 makes a move at (1,3).
> | | | | | | |
> | | | | | | |
> 
> `game.move(2, 2, 1);` // return 0 (no one wins)
> | | |X|O| | |
> | | |X|O| | |     // Player 1 makes a move at (2,2).
> | | |X| | | |
> | | | | | | |
> 
> `game.move(2, 3, 2);` // return 0 (no one wins)
> | | |X|O| | |
> | | |X|O| | |    // Player 2 makes a move at (2,3).
> | | |X|O| | |
> | | | | | | |
> 
> `game.move(3, 2, 1);` // return 1 (player 1 wins)
> | | |X|O| | |
> | | |X|O| | |    // Player 1 makes a move at (3,2) and now has 4 in a column.
> | | |X|O| | |
> | | |X| | | |

## Signature

```java
public int move(int row, int col, int player)
```

## Test cases

**Case 1**

```
# TicTacToe
Input:    arg0 = 4
Input:    arg1 = 6
Input:    arg2 = 4
Expected: null
# move
Input:    row = 0
Input:    col = 2
Input:    player = 1
Expected: 0
# move
Input:    row = 0
Input:    col = 3
Input:    player = 2
Expected: 0
# move
Input:    row = 1
Input:    col = 2
Input:    player = 1
Expected: 0
# move
Input:    row = 1
Input:    col = 3
Input:    player = 2
Expected: 0
# move
Input:    row = 2
Input:    col = 2
Input:    player = 1
Expected: 0
# move
Input:    row = 2
Input:    col = 3
Input:    player = 2
Expected: 0
# move
Input:    row = 3
Input:    col = 2
Input:    player = 1
Expected: 1
```

**Case 2**

```
# TicTacToe
Input:    arg0 = 3
Input:    arg1 = 3
Input:    arg2 = 3
Expected: null
# move
Input:    row = 0
Input:    col = 0
Input:    player = 1
Expected: 0
# move
Input:    row = 1
Input:    col = 0
Input:    player = 2
Expected: 0
# move
Input:    row = 0
Input:    col = 1
Input:    player = 1
Expected: 0
# move
Input:    row = 1
Input:    col = 1
Input:    player = 2
Expected: 0
# move
Input:    row = 0
Input:    col = 2
Input:    player = 1
Expected: 1
```

**Case 3**

```
# TicTacToe
Input:    arg0 = 5
Input:    arg1 = 10
Input:    arg2 = 4
Expected: null
# move
Input:    row = 0
Input:    col = 2
Input:    player = 1
Expected: 0
# move
Input:    row = 0
Input:    col = 0
Input:    player = 2
Expected: 0
# move
Input:    row = 1
Input:    col = 3
Input:    player = 1
Expected: 0
# move
Input:    row = 0
Input:    col = 1
Input:    player = 2
Expected: 0
# move
Input:    row = 2
Input:    col = 4
Input:    player = 1
Expected: 0
# move
Input:    row = 1
Input:    col = 0
Input:    player = 2
Expected: 0
# move
Input:    row = 3
Input:    col = 5
Input:    player = 1
Expected: 1
```
