# Four-in-a-row Game

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/680d8514286d3dbf97693ad4/practice?questionId=680d8976286d3dbf97693ad5 |

## Problem

Given a 2D array `board` filled with `"a"`, `"b"`, or `""`, determines whether a specified move `[x, y]` by player `"a"` or `"b"` will complete four consecutive pieces in a row, column, or either diagonal.  

In another word, after placing the player's piece at the given coordinates `[x, y]`, return the player's name (`"a"` or `"b"`) if that move creates four in a line; otherwise return an empty string `""`.  

**Constraints:**  
- The board game has no winner before this move.  
- Each cell is either `"a"`, `"b"`, or `""`.  
- `[x, y]` is within bounds and currently empty.  

**Example 1:**  
> **Input:** board = [
&nbsp;&nbsp;["a", "", "b", ""],
&nbsp;&nbsp;["", "a", "b", ""],
&nbsp;&nbsp;["", "b", "a", ""],
&nbsp;&nbsp;["b", "",  "", ""]
], move = [3, 3], player = "a"
> **Output:** "a"
> **Explanation:** Placing `"a"` at (3, 3) completes a diagonal with four `"a"`s from (0, 0) → (1, 1) → (2, 2) → (3,3).

**Example 2:**  
> **Input:** board = [
> &nbsp;&nbsp;["a","","b",""],
> &nbsp;&nbsp;["","a","b",""],
> &nbsp;&nbsp;["","a","b",""],
> &nbsp;&nbsp;["b","", "",""]
> ], move = [3, 3], player = "a"
> **Output:** ""

**Example 3:**  
> **Input:** board = [ 
> &nbsp;&nbsp;["a","b","a","","","",""],
> &nbsp;&nbsp;["","b","b","b","","",""], 
> &nbsp;&nbsp;["","a","b","a","","",""], 
> &nbsp;&nbsp;["","b","a","b","","",""], 
> &nbsp;&nbsp;["","a","b","a","","",""], 
> &nbsp;&nbsp;["","b","a","b","","",""], 
> &nbsp;&nbsp;["","a","b","a","","",""] 
> ], move = [1, 4], player = "b"
> **Output:** "b"

## Signature

```java
public String gameWinner(List<List<String>> board, List<Integer> move, String player)
```

## Test cases

**Case 1**

```
Input:    board = [["a", "", "b", ""], ["", "a", "b", ""], ["", "b", "a", ""], ["b", "", "", ""]]
Input:    move = [3, 3]
Input:    player = "a"
Expected: "a"
```

**Case 2**

```
Input:    board = [["a", "", "b", ""], ["", "a", "b", ""], ["", "a", "b", ""], ["b", "", "", ""]]
Input:    move = [3, 3]
Input:    player = "a"
Expected: ""
```

**Case 3**

```
Input:    board = [["a", "b", "a", "", "", "", ""], ["", "b", "b", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""]]
Input:    move = [1, 4]
Input:    player = "b"
Expected: "b"
```

**Case 4**

```
Input:    board = [["a", "", "", "", "", "", ""], ["a", "b", "", "", "", "", ""], ["a", "b", "a", "", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "b", "a", "b", "", "", ""]]
Input:    move = [3, 0]
Input:    player = "a"
Expected: "a"
```

**Case 5**

```
Input:    board = [["", "", "", "", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""], ["", "a", "b", "a", "", "", ""], ["", "b", "a", "b", "", "", ""]]
Input:    move = [0, 0]
Input:    player = "a"
Expected: "a"
```
