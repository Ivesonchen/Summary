# Find Word Path

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6795a7db010c9ed2f849b1fc/practice?questionId=6795a8a1010c9ed2f849b1fd |

## Problem

You are given a grid of lowercase English letters arranged in 6 rows and 5 columns as follows:
```
  0 1 2 3 4
0 a b c d e
1 f g h i j
2 k l m n o
3 p q r s t
4 u v w x y
5 z
```

Each letter corresponds to a unique position in the grid, with 'a' at the top-left corner (0,0). And the grid does not fully populate the last row, only the letter 'z' is present there.

Given a target word, determine the sequence of moves required to navigate from one letter to the next in the grid to spell out the word. The possible moves are:
- **U**: Move Up
- **D**: Move Down
- **L**: Move Left
- **R**: Move Right
- **!**: Select the current letter

Note the path should **start from the position (0, 0)** and follow the sequence of letters in the word.

**Constraints:**
- The grid layout is fixed as described above.
- The word consists of lowercase English letters only.
- It is guaranteed that all letters in the word exist in the grid.

**Example 1:**
> **Input:** word = "toy" 
> **Output:** "DDDRRRR!U!DD!"
> **Explanation:** 
> -   Start at "a" (0,0)
> -   Move Down three times to reach 'p' (3,0): "DDD"
> -   Move Right four times to reach 't' (3,4): "RRRR"
> -   Select 't': "!" 
> -   Move Up once to reach 'o' (4,0): "U!" 
> -   Move Down twice to reach 'y': "DD!"

**Example 2:**
> **Input:** word = "a" 
**Output:** "!"  

**Example 3:**
> **Input:** word = "hello" 
**Output:** "DRR!URR!DDLLL!!RRR!"

## Signature

```java
public String findPath(String word)
```

## Test cases

**Case 1**

```
Input:    word = "toy"
Expected: "DDDRRRR!U!DD!"
```

**Case 2**

```
Input:    word = "a"
Expected: "!"
```

**Case 3**

```
Input:    word = "hello"
Expected: "DRR!URR!DDLLL!!RRR!"
```
