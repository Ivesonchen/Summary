# Snake Game

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | QUEUE, LINKED_LIST |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c48c41e558bc07a7541e30/practice?questionId=68c48c55e558bc07a7541e31 |

## Problem

You are tasked with designing a simplified version of the classic Snake Game on a 2D grid. In this version, the snake **starts at the top-left corner** of the board and grows automatically **every 5 moves**, there is no food to collect. The snake's movement and collision logic is similar to the original game: it ends if the snake hits the wall or itself.

Implement the `SnakeGame` class:

* `SnakeGame(int width, int height)`
  Initializes the game grid with the given `width` and `height`. The snake starts at position `(0, 0)` with **length 1**.
* `int move(String direction)`
  Moves the snake in the specified `direction`, where `direction` is one of `"W"` (up), `"S"` (down), `"A"` (left), or `"D"` (right).

  * After every **5th move** (i.e., 5th, 10th, 15th, ...), the snake's length **increases by 1**: its head advances in the specified direction, and the tail does **not** move.
  * On all other moves, the snake's head advances, and its tail moves forward by one cell (so length remains the same).
  * The game ends and returns `-1` if the snake's head moves out of bounds or into itself.
  * Otherwise, return the **current length** of the snake after the move.

**Constraints:**

* `$$1$$` ≤ `width`, `height` ≤ `$$10⁴$$`
* The initial snake length is 1.
* The total number of `move` calls will not exceed `$$10⁵$$`.

**Example:**
> **Input:**
> ["SnakeGame", "move", "move", "move", "move", "move", "move", "move", "move", "move", "move", "move"]
> [[3, 2], ["D"], ["S"], ["D"], ["W"], ["A"], ["A"], ["S"], ["D"], ["D"], ["W"], ["W"]]
>
> **Output:**
> [null, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, -1]
>
> **Explanation:**
>
> * `SnakeGame game = new SnakeGame(3, 2);`        // Initializes a 3x2 board, snake at (0, 0)
> * `game.move("D");` // Returns 1. Moves right to (0, 1), snake length is 1.
> * `game.move("S");` // Returns 1. Moves down to (1, 1), snake length is 1.
> * `game.move("D");` // Returns 1. Moves right to (1, 2), snake length is 1.
> * `game.move("W");` // Returns 1. Moves up to (0, 2), snake length is 1.
> * `game.move("A");` // Returns 2. 5th move: moves left to (0, 1), length increases to 2.
> * `game.move("A");` // Returns 2. Moves left to (0, 0), length remains 2.
> * `game.move("S");` // Returns 2. Moves down to (1, 0), length remains 2.
> * `game.move("D");` // Returns 2. Moves right to (1, 1), length remains 2.
> * `game.move("D");` // Returns 2. Moves right to (1, 2), length remains 2.
> * `game.move("W");` // Returns 3. 10th move: moves up to (0, 2), length increases to 3.
> * `game.move("W");` // Returns -1. Moves up to (-1, 2), which is outside the grid, so the game ends.

## Signature

```java
public int move(String direction)
```

## Test cases

**Case 1**

```
# SnakeGame
Input:    arg0 = 3
Input:    arg1 = 2
Expected: null
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "S"
Expected: 1
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "W"
Expected: 1
# move
Input:    direction = "A"
Expected: 2
# move
Input:    direction = "A"
Expected: 2
# move
Input:    direction = "S"
Expected: 2
# move
Input:    direction = "D"
Expected: 2
# move
Input:    direction = "D"
Expected: 2
# move
Input:    direction = "W"
Expected: 3
# move
Input:    direction = "W"
Expected: -1
```

**Case 2**

```
# SnakeGame
Input:    arg0 = 4
Input:    arg1 = 3
Expected: null
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "S"
Expected: 1
# move
Input:    direction = "S"
Expected: 2
# move
Input:    direction = "A"
Expected: 2
# move
Input:    direction = "A"
Expected: 2
# move
Input:    direction = "A"
Expected: 2
# move
Input:    direction = "W"
Expected: 2
# move
Input:    direction = "W"
Expected: 3
# move
Input:    direction = "D"
Expected: 3
# move
Input:    direction = "D"
Expected: 3
# move
Input:    direction = "D"
Expected: 3
# move
Input:    direction = "S"
Expected: 3
# move
Input:    direction = "S"
Expected: 4
# move
Input:    direction = "A"
Expected: 4
# move
Input:    direction = "A"
Expected: 4
# move
Input:    direction = "A"
Expected: 4
# move
Input:    direction = "A"
Expected: -1
```

**Case 3**

```
# SnakeGame
Input:    arg0 = 2
Input:    arg1 = 2
Expected: null
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "S"
Expected: 1
# move
Input:    direction = "A"
Expected: 1
# move
Input:    direction = "W"
Expected: 1
# move
Input:    direction = "D"
Expected: 2
# move
Input:    direction = "D"
Expected: -1
```

**Case 4**

```
# SnakeGame
Input:    arg0 = 3
Input:    arg1 = 3
Expected: null
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "D"
Expected: 1
# move
Input:    direction = "S"
Expected: 1
# move
Input:    direction = "S"
Expected: 1
# move
Input:    direction = "S"
Expected: -1
```

**Case 5**

```
# SnakeGame
Input:    arg0 = 1
Input:    arg1 = 1
Expected: null
# move
Input:    direction = "D"
Expected: -1
```
