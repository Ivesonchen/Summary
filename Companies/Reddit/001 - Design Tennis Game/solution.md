# Design Tennis Game

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | EASY |
| Topics | SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/6941be40b9d646bec48c68cb/practice?questionId=6941be52b9d646bec48c68cc |

## Problem

A tennis scoring system is needed to track a single game played between two players, `A` and `B`. Points are awarded one at a time to a player, and the score must be tracked according to real tennis rules, including "deuce", "advantage", and game-winning logic. Scores must be accessible in both numeric and standard tennis notation.

Implement the `TennisGame` class:

* `TennisGame()` Initializes a new game. Both players start at `0` points, and there is no winner.
* `void pointTo(char player)` Awards **one point** to the given `player` (`'A'` or `'B'`).  If the game has already finished (i.e., there is a winner), further calls to this method must have **no effect**.

* `String getScore()` Returns the current **numeric score** as a string in the format `"A:B"`, representing player A and B's points.
  * When both players have at least `3` points, and their scores are equal, the output must be **clamped** to `"3:3"` regardless of the actual internal points. For example, internal scores of `4:4` or `5:5` must be reported as `"3:3"`.

* `char getWinner()` Returns `'A'` or `'B'` if that player has won the game, or `'#'` if no winner yet.

A player wins if they have **at least 4 points** and lead the opponent by **at least 2 points**.

**Constraints:**

* All calls to `pointTo` use valid `player` values (`'A'` or `'B'`).
* The game state is guaranteed to be valid per tennis rules.
* 0 ≤ both players' point totals throughout the game.

**Example**

> **Input:**
> ["TennisGame", "getScore", "pointTo", "getScore", "pointTo", "getScore", "pointTo", "getScore", "pointTo", "getScore", "getWinner", "pointTo", "getScore", "getWinner"]
> [[], [], ['A'], [], ['B'], [], ['A'], [], ['A'], [], [], ['A'], [], []]
>
> **Output:**
> [null, "0:0", null, "1:0", null, "1:1", null, "2:1", null, "3:1", "#", null, "4:1", "A"]
>
> **Explanation:**
> - `TennisGame game = new TennisGame();`
> - `game.getScore();` // Return "0:0".
> - `game.pointTo('A');`
> - `game.getScore();` // Return "1:0".
> - `game.pointTo('B');`
> - `game.getScore();` // Return "1:1".
> - `game.pointTo('A');`
> - `game.getScore();` // Return "2:1".
> - `game.pointTo('A');`
> - `game.getScore();` // Return "3:1".
> - `game.getWinner();` // Return "#", since no winner yet.
> - `game.pointTo('A');`
> - `game.getScore();` // Return "4:1".
> - `game.getWinner();` // Return "A".

## 推荐算法

**用实际得分判胜，显示时消去平分后的成对得分**

胜负只看是否至少拿到 4 分且领先 2 分。按用例，双方都到 3 分后，不仅平分要显示为 3:3，占先和胜出也要保留分差并让低分方显示为 3。例如实际 4:5 显示为 3:4。这样无需改动内部得分。

初始化、记一分、查询比分和查询赢家的时间均为 O(1)，状态空间 O(1)。

## 伪代码

```text
开局把 A、B 实得分置零，赢家记为 #
记分时若已有赢家，直接结束本次操作
    给指定球员加 1 分
    若该球员至少得 4 分且领先至少 2 分，记他为赢家
查询比分时先复制双方实得分
    若双方都至少得 3 分，从两份副本同时减去「较低分 − 3」
    按 A分:B分 返回显示值
查询赢家时返回已记录的 A、B 或 #
```

## Solution

```java
import java.util.*;
import java.math.*;

class TennisGame {
    private int scoreA;
    private int scoreB;
    private char winner;

    public TennisGame() {
        scoreA = 0;
        scoreB = 0;
        winner = '#';
    }

    public void pointTo(char player) {
        if (winner != '#') {
            return;
        }

        if (player == 'A') {
            scoreA++;
        } else {
            scoreB++;
        }

        if (scoreA >= 4 || scoreB >= 4) {
            if (scoreA - scoreB >= 2) {
                winner = 'A';
            } else if (scoreB - scoreA >= 2) {
                winner = 'B';
            }
        }
    }

    public String getScore() {
        if (scoreA >= 3 && scoreB >= 3) {
            int minScore = Math.min(scoreA, scoreB);
            int offset = minScore - 3;
            int displayA = scoreA - offset;
            int displayB = scoreB - offset;
            return displayA + ":" + displayB;
        }
        return scoreA + ":" + scoreB;
    }

    public char getWinner() {
        return winner;
    }
}
```

## Signature

```java
public void pointTo(char player)
public String getScore()
public char getWinner()
```

## Test cases

**Case 1**

```
# TennisGame
Expected: null
# getScore
Expected: "0:0"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "1:0"
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "1:1"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "2:1"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "3:1"
# getWinner
Expected: "#"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "4:1"
# getWinner
Expected: "A"
```

**Case 2**

```
# TennisGame
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "3:0"
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:3"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "4:3"
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:3"
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:4"
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:5"
# getWinner
Expected: "B"
```

**Case 3**

```
# TennisGame
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:3"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "4:3"
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:3"
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "3:4"
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "3:3"
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "5:3"
# getWinner
Expected: "A"
```

**Case 4**

```
# TennisGame
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "0:4"
# getWinner
Expected: "B"
```

**Case 5**

```
# TennisGame
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# pointTo
Input:    player = "A"
Expected: null
# getScore
Expected: "4:0"
# getWinner
Expected: "A"
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# pointTo
Input:    player = "B"
Expected: null
# getScore
Expected: "4:0"
# getWinner
Expected: "A"
```
