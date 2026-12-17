# Longest Substring Without Repeating Characters

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/longest-substring-without-repeating-characters/solution/> |

## Problem

Given a string, find the longest substring without any repeating characters and return the length of it. The input string is guaranteed to be not null.

For example, the longest substring without repeating letters for "bcdfbd" is "bcdf", we should return 4 in this case.

https://leetcode.com/problems/longest-substring-without-repeating-characters/solution/

## 推荐算法

**记住上次出现的位置，遇到重复就跳过旧字符**

加入右端字符前，窗口内没有重复。若新字符上次出现的位置还在窗口内，左端必须越过那次出现。若上次出现早已移出窗口，左端不能退回去，例如读到 abba 的最后一个 a 时。窗口始终是一段连续的原串。

按码点计长，n 为串长，d 为不同字符数。时间平均 O(n)，额外空间 O(d)。

## 伪代码

```text
若输入为 null，返回 0
左端、右端和最长长度都从 0 开始，位置表为空
按顺序读取每个码点 c：
    若 c 在窗口内出现过，把左端移到上次出现的后一位
    记下 c 最新的出现位置为右端
    用右端 − 左端 + 1 更新最长长度
    右端前进一步
返回最长长度
```

## Solution

```java
import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null) return 0;
        Map<Integer, Integer> last = new HashMap<>();
        PrimitiveIterator.OfInt chars = s.codePoints().iterator();
        int left = 0, right = 0, best = 0;
        while (chars.hasNext()) {
            int c = chars.nextInt();
            Integer prev = last.get(c);
            if (prev != null && prev >= left) left = prev + 1;
            last.put(c, right);
            best = Math.max(best, right - left + 1);
            right++;
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始笔记

方法1: Two Pointers 双指针: 从start开始遍历, 但是第一步是while loop来推进end; 直到推不动end, 然后start++

```text
巧妙点: 因为end是外围variable, 在start的loop上, end不会重置;[star ~ end] 中间不需要重复计算.
```

最终可以O(n);

通过 first duplicate 解锁了 第二个字符

### 原始代码（仅供对照）

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        boolean[] chars = new boolean[256]; // 256 ASCII code
        int rst = 0;
        int start = 0;
        int end = 0;
        while (start < s.length()) {
            while (end < s.length() && !chars[s.charAt(end)]) {
                chars[s.charAt(end)] = true;
                rst = Math.max(rst, end - start + 1);
                end++;
            } // init end to the end  and chars[]
            chars[s.charAt(start)] = false;
            start++;
        }
        return rst;
    }
}

// 利用 0 来做是否初始化的判断
public class Solution {
    public int longest(String input) {
      // Write your solution here
      if(input == null || input.length() == 0) return 0;
      int[] record = new int[26];
  
      int res = 0;
      int last = 0;
  
      for(int i = 0; i < input.length(); i++){
  
        last = Math.max(record[input.charAt(i) - 'a'], last);
        res = Math.max(res, i - last + 1);
        record[input.charAt(i) - 'a'] = i + 1;
      }
  
      return res;
    }
  }

// 这个方法更清楚 best
public class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] m = new int[256];
        Arrays.fill(m, -1);
        int res = 0, left = -1;
        for (int i = 0; i < s.length(); ++i) {
            left = Math.max(left, m[s.charAt(i)]);
            m[s.charAt(i)] = i;
            res = Math.max(res, i - left);
        }
        return res;
    }
}

/*
Thoughts:
1. Use hashmap<c, index> to mark indexes of chars.
2. When no duplicate, put in map, and compare Math.max(rst, map.size())
3. If duplicated c appears, should ignore all index before the fist c, and start fresh:
    reset i = map.get(c); map = new HashMap<>(), clean up the hash.
Time:
O(n^2): when 'abcdefg.....xyza' happends    contains  惹的祸
*/
class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        char[] arr = s.toCharArray();
        int rst = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            char c = arr[i];
            if (map.containsKey(c)) {
                i = map.get(c); // reset beginning
                map = new HashMap<>();
            } else {
                map.put(c, i);
            }
            rst = Math.max(rst, map.size());
        }
        return rst == Integer.MIN_VALUE ? 0 : rst;
    }
}
```
