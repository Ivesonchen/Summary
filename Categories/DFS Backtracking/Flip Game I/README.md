# Flip Game I

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 4 - Advanced |

## Problem

You are playing the following Flip Game with your friend: Given a string that contains only these two characters: + and -, you and your friend take turns to flip two consecutive "++" into "--". The game ends when a person can no longer make a move and therefore the other person will be the winner.

Write a function to compute all possible states of the string after one valid move.

For example, given s = "++++", after one move, it may become one of the following states:

```text
[
  "--++",
  "+--+",
  "++--"
]
If there is no valid move, return an empty list [].
```

## Solution

```java
public class Solution {
    public List<String> generatePossibleNextMoves(String input) {
      // Write your solution here
      List<String> res = new ArrayList<>();
  
      for(int i = 0; i < input.length() - 1; i ++){
        if(input.charAt(i) == '+' && input.charAt(i + 1) == '+'){
          res.add(input.substring(0, i) + "--" + input.substring(i + 2));
        }
      }
  
      return res;
    }
}
```
