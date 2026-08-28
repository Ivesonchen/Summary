# Word Search in a Straight Line

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | ARRAY, STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e86c2780f69c7a01706885/practice?questionId=68e86c2f80f69c7a01706886 |

## Problem

*(This question is a variation of the LeetCode question [79. Word Search](https://leetcode.com/problems/word-search/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an `m x n` grid of characters `board` and a string `word`, return `true` if `word` exists in the grid.

The word can be constructed from letters in sequentially adjacent cells, where "adjacent" cells are those horizontally, vertically, or diagonally neighboring. 

The word must be formed by characters that all lie in a **straight line**. Once a starting cell and a direction are chosen, the path cannot change direction.

**Constraints:**

- 1 ≤ `m`, `n` ≤ 100
- 1 ≤ `word.length` ≤ 100
- `board` and `word` consist of lowercase English letters.

**Example 1:**
> **Input:** board = [["a","b","c","d"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["e","f","g","h"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["i","j","k","l"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["m","n","o","p"]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;word = "bfjn"
> **Output:** true
> **Explanation:** The word "bfjn" can be found starting at (0, 1) and moving in the down-right diagonal direction.

**Example 2:**
> **Input:** board = [["a","b","c","d"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["e","f","g","h"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["i","j","k","l"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["m","n","o","p"]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;word = "dgjm"
> **Output:** true

**Example 3:**
> **Input:** board = [["a","b","c","d"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["e","f","g","h"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["i","j","k","l"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["m","n","o","p"]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;word = "abf"
> **Output:** false

## Signature

```java
public boolean wordSearch(String[][] board, String word)
```

## Test cases

**Case 1**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "bfjn"
Expected: true
```

**Case 2**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "dgjm"
Expected: true
```

**Case 3**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "abf"
Expected: false
```

**Case 4**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "dhlp"
Expected: true
```

**Case 5**

```
Input:    board = [["c", "a", "t", "s"], ["a", "p", "p", "l"], ["t", "e", "s", "t"]]
Input:    word = "apple"
Expected: false
```

**Case 6**

```
Input:    board = [["x", "y"], ["z", "a"]]
Input:    word = "a"
Expected: true
```

**Case 7**

```
Input:    board = [["h", "e", "l", "l", "o"]]
Input:    word = "olleh"
Expected: true
```

**Case 8**

```
Input:    board = [["a", "b"], ["c", "d"]]
Input:    word = "abc"
Expected: false
```
