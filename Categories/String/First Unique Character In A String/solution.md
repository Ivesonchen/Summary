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

思路：两遍扫描。第一遍用长度 26 的计数数组统计每个字母出现次数， 第二遍按原顺序找到第一个计数为 1 的字符，返回它的下标。 顺序由第二遍扫描保证，所以不需要额外记录位置。

Time  O(n) - two linear passes. Space O(1) - the counter array is a fixed 26 entries.

## Solution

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
