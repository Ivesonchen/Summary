# WordPattern II

| Field | Value |
| --- | --- |
| Category | String |
| Source | <https://github.com/grandyang/leetcode/issues/291> |

## Problem

Given a pattern and a string str, find if str follows the same pattern.

Here follow means a full match, such that there is a bijection between a letter in pattern and a non-empty substring in str.

**Examples**

```text
pattern = "abab", str = "redblueredblue" should return true.
pattern = "aaaa", str = "asdasdasdasd" should return true.
pattern = "aabb", str = "xyzabcxzyabc" should return false.
```

**Notes**

- You may assume both pattern and str contains only lowercase letters. https://github.com/grandyang/leetcode/issues/291

- 思路讲解的好啊

## 推荐算法

**回溯切分正文，为每个模式字母绑定一个非空子串**

已绑定的字母只能从当前位置匹配原来的整段。遇到新字母，逐个尝试尚未被占用的非空前缀，并给剩余字母各留至少一个字符。尝试失败就撤销绑定和占用标记，下一种切法才不受影响。

设模式长 m、正文长 n。按正文所有前缀的切分数估算，含子串复制和比较的时间上界为 O(n·2ⁿ)，递归栈和当前绑定共占 O(m + n) 空间。

## 伪代码

```text
从空绑定表和空占用集合开始，返回匹配(0, 0)
匹配(模式位置 i, 正文位置 j)：
    若模式已结束，返回正文是否也结束
    若剩余正文比剩余模式短，返回假
    取当前模式字母 c
    若 c 已绑定到串 w：
        若正文从 j 起不以 w 开头，返回假
        返回匹配(i + 1, j + w 的长度)
    从短到长枚举从 j 开始的非空段 w，给后面每个模式字母至少留一位：
        若 w 已被占用，跳过这段
        把 c 绑定到 w，并占用 w
        若匹配(i + 1, w 的结束位置后一位)成功，返回真
        解除 c 的绑定，释放 w
    返回假
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean wordPatternMatch(String pattern, String input) {
        return match(pattern, 0, input, 0, new String[26], new HashSet<>());
    }

    private boolean match(String pattern, int i, String input, int j,
                          String[] binding, Set<String> used) {
        if (i == pattern.length()) return j == input.length();
        if (input.length() - j < pattern.length() - i) return false;
        int letter = pattern.charAt(i) - 'a';
        String word = binding[letter];
        if (word != null) {
            return input.startsWith(word, j)
                    && match(pattern, i + 1, input, j + word.length(), binding, used);
        }
        int lastEnd = input.length() - (pattern.length() - i - 1);
        for (int end = j + 1; end <= lastEnd; end++) {
            String part = input.substring(j, end);
            if (!used.add(part)) continue;
            binding[letter] = part;
            if (match(pattern, i + 1, input, end, binding, used)) return true;
            binding[letter] = null;
            used.remove(part);
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean wordPatternMatch(String pattern, String input) {
      // Write your solution here
      HashMap<Character, String> map = new HashMap<>();
      HashSet<String> set = new HashSet<>();
  
      return isMatch(input, 0, pattern, 0, map, set);
    }
  
    private boolean isMatch(String str, int i, String pat, int j, HashMap<Character, String> map, HashSet<String> set){
      if(i == str.length() && j == pat.length()) return true;  // 两个指针同时都到达了末尾
      if(i == str.length() || j == pat.length()) return false; // 只有一个到达了末尾 (匹配完成了)
  
      char c = pat.charAt(j);
      // 模式字符串匹配过对应的
      if(map.containsKey(c)){
        String s = map.get(c);
        if(!str.startsWith(s, i)){ // 如果匹配串里对应i位置不start with 的话 说明整体的匹配失败
          return false;
        }
        return isMatch(str, i + s.length(), pat, j + 1, map, set);
      }
  
      // 模式字符串没匹配过对应的 对匹配字符串进行 backtracking
      for(int k  = i; k < str.length(); k++){
        String p = str.substring(i, k + 1);
        if(set.contains(p)){
          continue;
        }
        map.put(c, p);
        set.add(p);
  
        if(isMatch(str, k+ 1, pat, j + 1, map, set)){ // 一直往下dfs到头了 都可以匹配的话 才能返回true
          return true;
        }
  
        map.remove(c);
        set.remove(p);
      }
      return false;
    }
  }
```
