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
