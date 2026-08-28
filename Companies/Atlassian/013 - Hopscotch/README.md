# Hopscotch

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c4834997640ed3834dc7c9/practice?questionId=68c4834e97640ed3834dc7ca |

## Problem

*(This question is a follow-up of the LeetCode question [1306. Jump Game III](https://leetcode.com/problems/jump-game-iii/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a one-dimensional board represented by an array of strings `s` of length `n`. Each element of `s` describes the allowed moves from cell `i`, or marks it as an obstacle.

* If `s[i]` is `"X"`, cell `i` is an obstacle. You cannot start from, step onto, or land on this cell.
* Otherwise, `s[i]` consists of one or more move directives. Each directive starts with either `"L"` (move left) or `"R"` (move right). This letter may be followed by a positive integer, indicating the step length. If no number is provided, the default step is `1`. Directives can be **concatenated** without separators. For example:

    * `"L"` → move left by `1`.
    * `"R2"` → move right by `2`.
    * `"LR"` → move left by `1` or right by `1`.
    * `"L3R2"` → move left by `3` or right by `2`.

You start at index `0`, which is guaranteed not to be an obstacle. You may jump over obstacles, but you cannot land on an obstacle, and all moves must stay within the range `[0, n - 1]`.

Given a target index `target`, return `true` if you can reach `target` from index `0` using the allowed moves. Otherwise, return `false`.

**Constraints:**

* `$$1$$` ≤ `s.length` ≤ `$$10^5$$`
* Each `s[i]` is either `"X"` or a nonempty string containing only `"L"`, `"R"`, and digits.
* `s[0]` and `s[target]` are not `"X"`.

**Example 1:**

> **Input:** s = \["R2", "X", "LR", "R", "L"], target = 4
> **Output:** true
> **Explanation:** From s[0], move right by 2 to reach s[2] (jumping over the obstacle at s[1]). Then from index s[2], move right by 1 to reach s[3]. From s[3], move right by 1 to reach the target s[4].

**Example 2:**

> **Input:** s = \["LR", "L2", "X", "R3", "L2R2"], target = 1
> **Output:** true

**Example 3:**

> **Input:** s = \["R3", "X", "R", "R", "L"], target = 2
> **Output:** false

## Signature

```java
public boolean canReachTarget(String[] s, int target)
```

## Test cases

**Case 1**

```
Input:    s = ["R2", "X", "LR", "R", "L"]
Input:    target = 4
Expected: true
```

**Case 2**

```
Input:    s = ["LR", "L2", "X", "R3", "L2R2"]
Input:    target = 1
Expected: true
```

**Case 3**

```
Input:    s = ["R3", "X", "R", "R", "L"]
Input:    target = 2
Expected: false
```

**Case 4**

```
Input:    s = ["R2L", "R", "LR2", "L", "R"]
Input:    target = 4
Expected: true
```

**Case 5**

```
Input:    s = ["R", "L", "X", "R"]
Input:    target = 3
Expected: false
```

**Case 6**

```
Input:    s = ["R"]
Input:    target = 0
Expected: true
```

**Case 7**

```
Input:    s = ["R3", "X", "X", "L"]
Input:    target = 3
Expected: true
```

**Case 8**

```
Input:    s = ["R3L2", "X", "R2", "L", "R"]
Input:    target = 4
Expected: true
```
