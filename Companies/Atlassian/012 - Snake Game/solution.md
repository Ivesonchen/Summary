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

## 推荐算法

**双端队列记蛇身顺序，集合判断占用**

关键是区分本步尾巴是否腾出。普通步可以进入旧尾格，增长步却会撞到它。确认移动合法后，普通步先删尾再加头，这样即使头尾落在同一格，占用集合也会保留新头。

当前蛇长为 L。初始化时间 O(1)，每步平均摊销时间 O(1)，队列和集合共占空间 O(L)。

## 伪代码

```text
把左上角同时放入队列和占用集合，队首为尾、队末为头
收到移动指令时，若游戏已经结束就返回 −1
    按 W、S、A、D 分别向上、下、左、右试走一格，越界就结束并返回 −1
    步数加 1，若步数是 5 的倍数，本步就增长
    若新头在已占用格中，只有普通步进入旧尾格才允许，否则结束并返回 −1
    普通步先从队首及集合中删除旧尾，增长步保留旧尾
    把新头加入队末和占用集合，返回队列长度
```

## Solution

```java
import java.util.*;

class SnakeGame {
    private final int width, height;
    private final Deque<Integer> snake = new ArrayDeque<>();
    private final Set<Integer> body = new HashSet<>();
    private int moveCount;
    private boolean ended;

    public SnakeGame(int width, int height) {
        this.width = width;
        this.height = height;
        snake.addLast(0);
        body.add(0);
    }

    public int move(String direction) {
        if (ended) return -1;
        int head = snake.getLast();
        int row = head / width, col = head % width;
        switch (direction) {
            case "W" -> row--;
            case "S" -> row++;
            case "A" -> col--;
            case "D" -> col++;
            default -> { return -1; }
        }
        if (row < 0 || row >= height || col < 0 || col >= width) {
            ended = true;
            return -1;
        }
        boolean grow = ++moveCount % 5 == 0;
        int next = row * width + col;
        if (body.contains(next) && (grow || next != snake.getFirst())) {
            ended = true;
            return -1;
        }
        if (!grow) body.remove(snake.removeFirst());
        snake.addLast(next);
        body.add(next);
        return snake.size();
    }
}
```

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
