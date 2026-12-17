# Valid Anagram

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

Given two strings s and t, write a function to determine if t is an anagram of s.

For example,

```text
s = "anagram", t = "nagaram", return true.
s = "rat", t = "car", return false.
```

**Note**

- You may assume the string contains only lowercase alphabets.

**Follow up**

- What if the inputs contain unicode characters? How would you adapt your solution to such case?

## 推荐算法

**按字符次数逐个抵消**

先统计源串的字符频次，目标串每遇到一个字符就扣掉一次。无法扣减说明目标串多了字符，最后仍有剩余说明少了字符。小写字母只需 26 个计数器。为同时处理题目的 Unicode 追问，这里用码点作键，不把一个补充字符拆成两个 char。

两串长度为 n、m，源串有 d 种字符。时间平均 O(n + m)，额外空间 O(d)，只含小写英文字母时为 O(1)。

## 伪代码

```text
按码点统计源串中每种字符的次数
依次读目标串中的每个码点 c：
    若表中没有 c，返回假
    若 c 只剩一次，从表中删掉 c
    否则把 c 的次数减一
返回计数表是否为空
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean isAnagram(String source, String target) {
        Map<Integer, Integer> counts = new HashMap<>();
        source.codePoints().forEach(c -> counts.merge(c, 1, Integer::sum));
        for (int i = 0; i < target.length(); ) {
            int c = target.codePointAt(i);
            Integer left = counts.get(c);
            if (left == null) return false;
            if (left == 1) counts.remove(c);
            else counts.put(c, left - 1);
            i += Character.charCount(c);
        }
        return counts.isEmpty();
    }
}
```

## 原有笔记与解法

### 原始笔记

使用 hashmap 计数器

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isAnagram(String source, String target) {
      // Write your solution here
      if(source.length() != target.length()) return false;
  
      Map<Character, Integer> map = new HashMap<>();
  
      for(int i = 0; i < source.length(); i++){
        map.put(source.charAt(i), map.getOrDefault(source.charAt(i), 0) + 1);
      }
  
      for(int i = 0; i < target.length(); i++){
        map.put(target.charAt(i), map.getOrDefault(target.charAt(i), 0) - 1); // 给个双数2 
      }
  
      for(Map.Entry<Character, Integer> entry : map.entrySet()){
        if(entry.getValue() != 0){
          return false;
        }
      }
  
      return true;
    }

    public boolean isAnagram (String source, String target) {
      if(source.length() != target.length()) return false;

      int map = new int[26];

      for(int i = 0; i < source.length(); i++) {
        int pos = source.charAt(i) - 'a';
        map[pos] ++;
      }

      for(int i = 0; i < target.length(); i++) {
        int pos = target.charAt(i) - 'a';
        map[pos] --;
        if(map[pos] < 0) return false;
      }

      return true;
    }
  }
```
