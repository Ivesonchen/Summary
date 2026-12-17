# Flip Game II

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 4 - Advanced |

## Problem

You are playing the following Flip Game with your friend: Given a string that contains only these two characters: + and -, you and your friend take turns to flip two consecutive "++" into "--". The game ends when a person can no longer make a move and therefore the other person will be the winner.

Write a function to determine if the starting player can guarantee a win.

For example, given s = "++++", return true. The starting player can guarantee a win by flipping the middle "++" to become "+--+".

## 推荐算法

**用记忆化搜索判断能否把对手送入必败局面**

把问题定义为轮到当前玩家时能否必胜。只要有一次翻转让对手必败，当前玩家就能赢。若无处可翻，或者每种翻法都让对手有必胜策略，当前玩家就会输。不同翻转顺序可能到达同一局面，因此按完整字符串缓存胜负，不需要区分玩家姓名。

串长 n，实际计算 S 个局面。每个局面最多有 O(n) 个选择，构造和哈希新串各需 O(n) 时间。平均时间上界 O(S(n+1)²)，缓存和调用栈共占 O(S(n+1)) 空间，递归深度 O(n+1)。

## 伪代码

```text
建立空缓存，从初始串判断当前玩家能否赢
能赢(局面)：
    若已有该局面的结论，直接返回
    从左到右枚举每一对相邻加号：
        用新串表示只把这一对翻成减号的局面，原串不变
        若对手在新局面不能赢，缓存并返回真
    没有找到制胜的一步，缓存并返回假
返回初始局面的结论
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean canWin(String input) {
        return win(input, new HashMap<>());
    }

    private boolean win(String state, Map<String, Boolean> memo) {
        Boolean known = memo.get(state);
        if (known != null) return known;
        for (int i = 0; i + 1 < state.length(); i++) {
            if (state.charAt(i) != '+' || state.charAt(i + 1) != '+') continue;
            String next = state.substring(0, i) + "--" + state.substring(i + 2);
            if (!win(next, memo)) {
                memo.put(state, true);
                return true;
            }
        }
        memo.put(state, false);
        return false;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
  public boolean canWin(String input) {
    // Write your solution here
    for(int i = 0; i < input.length() - 1; i++){
      if(input.charAt(i) == '+' && input.charAt(i+1) == '+'){
        String str = input.substring(0, i) + "--" + input.substring(i + 2, input.length());

        if(!canWin(str)){
          return true;
        }
      }
    }
    return false;
  }
}
```
