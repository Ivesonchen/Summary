# Guess Number II

| Field | Value |
| --- | --- |
| Company | Hrt |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/hrt/coding-questions/69c844cf21f6ab4226966c24/practice?questionId=69c84ccb21f6ab4226966c5a |

## Problem

There is a hidden integer `target` in the range `[0, 999]`.

You do not know the `target`, but you can interact with it via the provided `game()` class which exposes: `query(int guess): String`.

For each call:

- If `guess` equals the `target`, return `"Correct"`.
- If this is the first query and `guess` **not** equals to `target`, return `"First"`.
- Otherwise, compare the current guess with the previous guess by distance to `target`:
  - return `"Closer"` if the new guess is closer to the target than the previous guess was.
  - return `"Farther"` if the distance from guess to target is greater than the distance from the previous guess to the target.
  - return `"Equal"` if the distance from guess to target is exactly equal to the distance from the previous guess to the target.

Implement `findNumber(game)` to always find and return the hidden number.

Your solution should use as few queries as possible.

**Constraints:**
- 0 ≤ `target` ≤ 999
- It's allowed to guess a number outside the range [0, 999].

**Example 1:**
> **Input:** target = 500
> **Output:** 500
> **Explanation:** The hidden number is exactly in the middle of the range, so the search can converge quickly once the comparison responses start guiding the interval.

**Example 2:**
> **Input:** target = 0
> **Output:** 0

**Example 3:**
> **Input:** target = 999
> **Output:** 999

## 推荐算法

**把上次猜测关于中点对称，利用远近反馈二分**

两次猜测到目标的距离相等时，目标正好在它们的中点。把中点选在候选区间中央，新猜测就能区分目标在哪一半。题目允许猜到范围外，选对中点的取整方向还能让下一轮的参照点始终在候选区间外。

初始有 N 个候选数，本题 N = 1000。查询次数和时间均为 O(log(N + 1))，额外空间 O(1)。

## 伪代码

```text
把候选区间设为 0 到 999，先猜 -1 建立距离参照
只要还有候选数，若只剩一个就直接返回它
    上次猜测在区间左侧就取上中点，否则取下中点，记作 m
    猜 2m 减去上次猜测的值，让两次猜测的中点恰为 m
    若答复为 Correct 就返回本次猜测，若为 Equal 就返回 m
    若为 Closer，保留中点朝本次猜测的一半，否则保留朝上次猜测的一半
    两种情况都排除 m，记住本次猜测供下一轮比较
若反馈互相矛盾导致区间为空，返回 -1
```

## Solution

```java
/**
 * External API that handles the target number and provides feedback on guesses.
 * You should NOT directly access the target number.
 */
class Game {
    int target;
    Integer prev;
    int queryCount;

    public Game(int target) {
        this.target = target;
        this.prev = null;
        this.queryCount = 0;
    }

    public String query(int guess) {
        this.queryCount += 1;

        if (guess == this.target) {
            this.prev = guess;
            return "Correct";
        }

        if (this.prev == null) {
            this.prev = guess;
            return "First";
        }

        int prevDistance = Math.abs(this.prev - this.target);
        int guessDistance = Math.abs(guess - this.target);
        this.prev = guess;

        if (guessDistance < prevDistance) {
            return "Closer";
        }
        if (guessDistance > prevDistance) {
            return "Farther";
        }
        return "Equal";
    }
}

class Solution {
    public int finish(Game game, int answer) {
        System.out.println("Guess times: " + game.queryCount);
        return answer;
    }

    public int findNumber(Game game) {
        int lo = 0;
        int hi = 999;

        // The first wrong guess gives no information, so start just outside
        // the valid range and turn every later response into a midpoint check.
        int prev = -1;
        if (game.query(prev).equals("Correct")) {
            return this.finish(game, prev);
        }

        while (lo <= hi) {
            if (lo == hi) {
                return this.finish(game, lo);
            }

            int pivot;
            if (prev < lo) {
                pivot = (lo + hi + 1) / 2;
            } else {
                pivot = (lo + hi) / 2;
            }

            int guess = 2 * pivot - prev;
            String response = game.query(guess);

            if (response.equals("Correct")) {
                return this.finish(game, guess);
            }

            if (response.equals("Equal")) {
                return this.finish(game, pivot);
            }

            if (prev < lo) {
                if (response.equals("Closer")) {
                    lo = pivot + 1;
                } else {
                    hi = pivot - 1;
                }
            } else {
                if (response.equals("Closer")) {
                    hi = pivot - 1;
                } else {
                    lo = pivot + 1;
                }
            }

            prev = guess;
        }

        return -1;
    }
    public static void test1() {
        System.out.println("===== Test 1 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(500);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 500
    }

    public static void test2() {
        System.out.println("===== Test 2 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(1);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 1
    }

    public static void test3() {
        System.out.println("===== Test 3 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(0);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 0
    }

    public static void test4() {
        System.out.println("===== Test 4 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(999);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 999
    }

    public static void test5() {
        System.out.println("===== Test 5 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(250);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 250
    }

    public static void test6() {
        System.out.println("===== Test 6 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(731);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 731
    }

    public static void test7() {
        System.out.println("===== Test 7 =====");
        Solution solution = new Solution();
        Game guessGame = new Game(998);
        int result = solution.findNumber(guessGame);
        System.out.println(result);  // Expected: 998
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }
}
```
