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

## 推荐算法

**逐个检查相邻位置，翻转一次并保存快照**

题目只问一步后的局面，每个相邻的加号对都对应一个答案。把这两个位置临时改成减号，复制成字符串后立刻改回。下一个起点只右移一格，否则会漏掉三个连续加号中重叠的选择。

串长 n，有 U 个可翻转位置。时间 O(n+nU)，工作数组占 O(n) 额外空间，输出空间 O(nU)。

## 伪代码

```text
把输入复制到字符数组，准备空结果列表
从第一个位置扫描到倒数第二个位置：
    若当前字符和下一字符不全是加号，跳过
    把这两个加号改为减号
    复制整个数组生成新局面，加入结果
    把这两个位置都恢复成加号
返回列表，没有合法翻转时列表为空
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> generatePossibleNextMoves(String input) {
        char[] state = input.toCharArray();
        List<String> result = new ArrayList<>();
        for (int i = 0; i + 1 < state.length; i++) {
            if (state[i] != '+' || state[i + 1] != '+') continue;
            state[i] = state[i + 1] = '-';
            result.add(new String(state));
            state[i] = state[i + 1] = '+';
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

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
