# First Unique Character In A String

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.

```text
Example: s = "leetcode"   -> 0
         s = "loveleetcode" -> 2
         s = "aabb"       -> -1
```

## 推荐算法

**先统计全串，再按下标找首个只出现一次的字符**

第一次看到某个字符时，还不知道它后面会不会重复。等频次确定后，按原串顺序找第一个频次为一的字符，不能按哈希表的遍历顺序找。按码点计数，返回它在 Java 字符串中的起始下标。

串长为 n，不同码点数为 d。时间平均 O(n)，额外空间 O(d)。

## 伪代码

```text
统计每个码点在整串中的出现次数
下标 i ← 0
只要 i 还在串内：
    读出从 i 开始的码点 c
    若 c 只出现一次，返回 i
    让 i 前进 c 占用的 UTF-16 单元数
返回 −1
```

## Solution

```java
import java.util.*;

class Solution {
    public int firstUniqChar(String s) {
        Map<Integer, Integer> counts = new HashMap<>();
        s.codePoints().forEach(c -> counts.merge(c, 1, Integer::sum));
        for (int i = 0; i < s.length(); ) {
            int c = s.codePointAt(i);
            if (counts.get(c) == 1) return i;
            i += Character.charCount(c);
        }
        return -1;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：两遍扫描。第一遍用长度 26 的计数数组统计每个字母出现次数， 第二遍按原顺序找到第一个计数为 1 的字符，返回它的下标。 顺序由第二遍扫描保证，所以不需要额外记录位置。

Time  O(n) - two linear passes. Space O(1) - the counter array is a fixed 26 entries.

### 原始代码（仅供对照）

```java
public class Solution {
    public int firstUniqChar(String s) {
        int[] letterCounts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            letterCounts[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (letterCounts[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }
}
```
