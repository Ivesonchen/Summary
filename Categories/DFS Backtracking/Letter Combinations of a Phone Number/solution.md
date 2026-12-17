# Letter Combinations of a Phone Number

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

Given a string containing digits from `2` to `9`, return all possible letter combinations the number could spell, using the standard telephone keypad mapping (`2 -> abc`, `3 -> def`, ..., `7 -> pqrs`, `8 -> tuv`, `9 -> wxyz`).

**Assumptions**

- `1` does not map to any letter.
- An empty input produces an empty result.
- The answer may be returned in any order.

**Examples**

```text
digits = "23" -> ["ad","ae","af","bd","be","bf","cd","ce","cf"]
digits = ""   -> []
digits = "2"  -> ["a","b","c"]
```

## 推荐算法

**每个数字占一层，从该键的字母中选一个**

题目给的是 2 到 9 组成的字符串，每一位恰好贡献一个字母。用定长字符数组存当前前缀，下一种选择直接覆盖同一位置。不同按键可以重复选同一个字母，不需要使用标记。空输入按题意不生成空串。

设位数为 n，U 是各键字母个数的乘积。非空输入的时间和输出空间为 O(nU)，路径数组和递归栈另占 O(n) 空间。

## 伪代码

```text
若输入为空串，直接返回空列表
准备数字到字母的映射和长为 n 的字符数组
从第 0 位开始填写
填写(i)：
    若 i 等于 n，复制数组生成字符串，加入结果并返回
    依次取第 i 个数字所对应的每个字母：
        把字母写在位置 i，递归填写(i+1)
返回全部组合
```

## Solution

```java
import java.util.*;

class Solution {
    private static final String[] KEYS = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.isEmpty()) return result;
        fill(digits, 0, new char[digits.length()], result);
        return result;
    }

    private void fill(String digits, int i, char[] word, List<String> result) {
        if (i == word.length) {
            result.add(new String(word));
            return;
        }
        String letters = KEYS[digits.charAt(i) - '0'];
        for (int j = 0; j < letters.length(); j++) {
            word[i] = letters.charAt(j);
            fill(digits, i + 1, word, result);
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public List<String> letterCombinations(String digits) {
      List<String> res = new ArrayList<>();
      if(digits.length() == 0) return res;

      String[] pad = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
      
      dfs(pad, digits, 0, new StringBuilder(), res);
      
      return res;
      
  }
  
  public void dfs(String[] pad, String digits, int index, StringBuilder sb, List<String> res) {
      if (index == digits.length()) {
          res.add(sb.toString());
          return ;
      }
      
      String onePad = pad[Integer.valueOf(String.valueOf(digits.charAt(index)))];
      
      for(int i = 0; i < onePad.length(); i++) {
          sb.append(onePad.charAt(i));
          dfs(pad, digits, index + 1, sb, res);
          sb.deleteCharAt(sb.length() - 1);
      }
  }
}
```
