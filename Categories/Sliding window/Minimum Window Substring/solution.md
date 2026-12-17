# Minimum Window Substring

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 3 - Hard |
| Source | <https://github.com/grandyang/leetcode/issues/76> |

## Problem

Given a string S and a string T, find the minimum window in S which will contain all the characters in T

Input: S = “ADOBECODEBANC”

```text
          T = “ABC”
```

Output: “BANC”

https://github.com/grandyang/leetcode/issues/76

## 推荐算法

**右端补齐所需字符，左端试着缩短覆盖窗口**

目标若有两个 A，窗口也必须有至少两个 A。用差额表示还需几个同样的字符，负数表示有多余副本。缺少的总份数降到零就已覆盖，此时先记录窗口再移走左端。移走必需的一份后停止收缩，继续向右补齐。

设源串和目标串长为 n、m，目标有 d 种码点。时间平均 O(n + m)，额外空间 O(d)，只在最后复制一次长度为 r 的结果，输出空间 O(r)。

## 伪代码

```text
若目标为空或比源串长，返回空串
差额 ← 目标的码点频次，缺少数 ← 目标码点总数，窗口为空
从左到右把源串的码点 c 加入窗口：
    若 c 属于目标：
        若它的差额为正，缺少数减一
        把 c 的差额减一
    当缺少数为零时：
        若窗口的码点数比已知最短长度小，保存它的边界和长度
        移走左端码点，左端前进
        若它属于目标，把它的差额加一，加完为正则缺少数加一
返回保存的最短子串，若未覆盖过则返回空串
```

## Solution

```java
import java.util.*;

class Solution {
    public String minWindow(String source, String target) {
        if (target.isEmpty() || target.length() > source.length()) return "";
        Map<Integer, Integer> need = new HashMap<>();
        target.codePoints().forEach(c -> need.merge(c, 1, Integer::sum));
        int missing = target.codePointCount(0, target.length());
        int left = 0, size = 0, start = 0, end = 0, best = Integer.MAX_VALUE;
        for (int right = 0; right < source.length(); ) {
            int c = source.codePointAt(right);
            right += Character.charCount(c);
            size++;
            if (need.containsKey(c)) {
                int before = need.get(c);
                if (before > 0) missing--;
                need.put(c, before - 1);
            }
            while (missing == 0) {
                if (size < best) {
                    start = left;
                    end = right;
                    best = size;
                }
                int out = source.codePointAt(left);
                left += Character.charCount(out);
                size--;
                if (need.containsKey(out) && need.merge(out, 1, Integer::sum) > 0) {
                    missing++;
                }
            }
        }
        return source.substring(start, end);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String minWindow(String source, String target) {
      // Write your solution here
      String res = "";
      if(source.length() == 0 || target.length() == 0) return res;
      HashMap<Character, Integer> map = new HashMap<>();
  
      int start = 0, count = 0, minLen = Integer.MAX_VALUE;
  
      for(int i = 0; i < source.length(); i++){
        map.put(source.charAt(i), 0);
      }
  
      for(int i = 0; i < target.length(); i++){
        map.put(target.charAt(i), map.getOrDefault(target.charAt(i), 0) + 1);
      }
  
  
      for(int i = 0; i < source.length(); i++){
        char c = source.charAt(i);
  
        if(map.get(c) > 0){
          count ++;
        }
        map.put(c, map.get(c) - 1);
        while(count == target.length()){
          if(i - start + 1 < minLen){
            minLen = i - start + 1;
            res = source.substring(start, i + 1);
          }
          char temp = source.charAt(start);
          if(map.get(temp) >= 0){
            count --;
          }
          map.put(temp, map.get(temp) + 1);
          start ++;
        }
      }
      return res;
    }
}

// for reference    hashmap in java  is much more complicate
class Solution {
    public:
        string minWindow(string s, string t) {
            string res = "";
            unordered_map<char, int> letterCnt;
            int left = 0, cnt = 0, minLen = INT_MAX;
            for (char c : t) ++letterCnt[c];
            for (int i = 0; i < s.size(); ++i) {
                if (--letterCnt[s[i]] >= 0) ++cnt;
                while (cnt == t.size()) {
                    if (minLen > i - left + 1) {
                        minLen = i - left + 1;
                        res = s.substr(left, minLen);
                    }
                    if (++letterCnt[s[left]] > 0) --cnt;
                    ++left;
                }
            }
            return res;
        }
    };
```
