# Combinations For Telephone Pad I

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 3 - Hard |

## Problem

Given a telephone keypad, and an int number, print all words which are possible by pressing these numbers, the output strings should be sorted.

```text
{0 : "", 1 : "", 2 : "abc", 3 : "def", 4 : "ghi", 5 : "jkl", 6 : "mno", 7 : "pqrs", 8 : "tuv", 9 : "wxyz"}
```

**Assumptions**

- The given number >= 0

**Examples**

- if input number is 231, possible words which can be formed are:

```text
[ad, ae, af, bd, be, bf, cd, ce, cf]
```

## 推荐算法

**跳过没有字母的键，按字典序展开整数的各位**

这里的输入是非负整数。0 和 1 不贡献字母，但仍要进入下一层，例如 231 和 23 的答案相同。每层按字母升序尝试，较小前缀的所有单词都会先输出，无需另行排序。若全部是 0 或 1，原实现保留一个空串。

设 n 为十进制位数，m 为有效按键数，U 为组合数。时间 O(nU)，数字串、路径和递归栈占 O(n) 额外空间，返回数组和单词占 O((m+1)U) 空间。

## 伪代码

```text
将整数转成十进制串，从第一位和空前缀开始
处理(i)：
    若已处理完所有数字，保存当前前缀并返回
    查出当前键的字母串
    若没有字母，保持前缀不变，处理(i+1) 后返回
    按升序遍历键上的字母：
        追加当前字母，递归处理下一位
        删掉刚追加的字母
将按顺序收集的单词转成字符串数组并返回
```

## Solution

```java
import java.util.*;

class Solution {
    private static final String[] PAD = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public String[] combinations(int number) {
        List<String> result = new ArrayList<>();
        press(Integer.toString(number), 0, new StringBuilder(), result);
        return result.toArray(new String[0]);
    }

    private void press(String digits, int i, StringBuilder word, List<String> result) {
        if (i == digits.length()) {
            result.add(word.toString());
            return;
        }
        String letters = PAD[digits.charAt(i) - '0'];
        if (letters.isEmpty()) {
            press(digits, i + 1, word, result);
            return;
        }
        for (int j = 0; j < letters.length(); j++) {
            word.append(letters.charAt(j));
            press(digits, i + 1, word, result);
            word.setLength(word.length() - 1);
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String[] combinations(int number) {
      // Write your solution here
      String[] digitLetter = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
  
      List<String> res = new ArrayList<>();
      List<Integer> num = new ArrayList<>();
  
      while(number != 0){
        num.add(0, number % 10);
        number /= 10;
      }
  
      dfs(res, num, digitLetter, 0, new StringBuilder());
      //.....
      String[] resStr = new String[res.size()];
      for(int i = 0; i < res.size(); i++){
        resStr[i] = res.get(i);
      }
      //.....
      return resStr;
    }
  
    public void dfs(List<String> res, List<Integer> num, String[] digitLetter, int depth, StringBuilder sb){
      if(depth == num.size()){
        res.add(sb.toString());
        return;
      }
  
      int digit = num.get(depth);
      char[] letters = digitLetter[digit].toCharArray();
  
      if(letters.length == 0) dfs(res, num, digitLetter, depth + 1, sb); 
      // In order to deal with this situation "231". if we get digitLetter length == 0
      // in the last press, we wont reach to the end of if(depth == num.size()) condition
  
      for(int i = 0; i < letters.length; i++){
        sb.append(letters[i]);
        dfs(res, num, digitLetter, depth + 1, sb);
        sb.deleteCharAt(sb.length() - 1);
      }
    }
  }
```
