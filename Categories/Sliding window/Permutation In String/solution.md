# Permutation In String

| Field | Value |
| --- | --- |
| Category | Sliding window |

## Problem

Given two strings s1 and s2, return true if s2 contains a permutation of s1. In other words, return true if one of s1's permutations is a substring of s2.

```text
Example: s1 = "ab", s2 = "eidbaooo" -> true  ("ba" is a permutation of "ab")
         s1 = "ab", s2 = "eidboaoo" -> false
```

## 推荐算法

**用定长窗口和非零差额表判断排列**

排列必须占据 s2 中一段连续位置，不能跳过中间的字符。表中只存 s1 与窗口次数不同的码点。加入字符就减一，移出就加一，变成零就删掉这个键。表空表示连重复次数都相同，不必枚举排列。

设两串长度为 m、n。时间平均 O(m + n)，额外空间 O(m)，只含小写英文字母时至多保留 26 个键。

## 伪代码

```text
若 s1 为空，返回真
若 s1 比 s2 长，返回假
差额表 ← s1 的码点频次，窗口宽度 m ← s1 的码点数
从空窗口开始，依次读 s2 的码点：
    把新字符的差额减一，若为零则删掉该键
    若窗口多于 m 个码点：
        移走最左码点，把它的差额加一，若为零则删掉该键
    若窗口宽度为 m 且表为空，返回真
扫描完仍未命中，返回假
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.isEmpty()) return true;
        if (s1.length() > s2.length()) return false;
        Map<Integer, Integer> diff = new HashMap<>();
        s1.codePoints().forEach(c -> diff.merge(c, 1, Integer::sum));
        int m = s1.codePointCount(0, s1.length());
        int left = 0, size = 0;
        for (int right = 0; right < s2.length(); ) {
            int c = s2.codePointAt(right);
            right += Character.charCount(c);
            adjust(diff, c, -1);
            size++;
            if (size > m) {
                int out = s2.codePointAt(left);
                left += Character.charCount(out);
                adjust(diff, out, 1);
                size--;
            }
            if (size == m && diff.isEmpty()) return true;
        }
        return false;
    }

    private void adjust(Map<Integer, Integer> diff, int c, int change) {
        if (diff.merge(c, change, Integer::sum) == 0) diff.remove(c);
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：固定长度的滑动窗口。窗口大小恒为 s1.length()。 维护窗口内字符计数和目标计数的差异个数 mismatchCount： 每次右端加入一个字符、左端移出一个字符时，只需增量更新受影响的那两个字母， 不用每次重新比较 26 个计数，所以每步是 O(1)。

```text
mismatchCount == 0 表示当前窗口正好是 s1 的一个排列。
```

Time  O(n) - n = s2.length(), each index enters and leaves the window once. Space O(1) - two fixed 26-slot counters.

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int windowSize = s1.length();
        if (windowSize > s2.length()) {
            return false;
        }

        int[] targetCounts = new int[26];
        int[] windowCounts = new int[26];
        for (int i = 0; i < windowSize; i++) {
            targetCounts[s1.charAt(i) - 'a']++;
            windowCounts[s2.charAt(i) - 'a']++;
        }

        int mismatchCount = 0;
        for (int letter = 0; letter < 26; letter++) {
            if (targetCounts[letter] != windowCounts[letter]) {
                mismatchCount++;
            }
        }
        if (mismatchCount == 0) {
            return true;
        }

        for (int right = windowSize; right < s2.length(); right++) {
            int entering = s2.charAt(right) - 'a';
            int leaving = s2.charAt(right - windowSize) - 'a';

            windowCounts[entering]++;
            if (windowCounts[entering] == targetCounts[entering]) {
                mismatchCount--;
            } else if (windowCounts[entering] == targetCounts[entering] + 1) {
                mismatchCount++;
            }

            windowCounts[leaving]--;
            if (windowCounts[leaving] == targetCounts[leaving]) {
                mismatchCount--;
            } else if (windowCounts[leaving] == targetCounts[leaving] - 1) {
                mismatchCount++;
            }

            if (mismatchCount == 0) {
                return true;
            }
        }

        return false;
    }
}
```
