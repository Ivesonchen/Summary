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

思路：固定长度的滑动窗口。窗口大小恒为 s1.length()。 维护窗口内字符计数和目标计数的差异个数 mismatchCount： 每次右端加入一个字符、左端移出一个字符时，只需增量更新受影响的那两个字母， 不用每次重新比较 26 个计数，所以每步是 O(1)。

```text
mismatchCount == 0 表示当前窗口正好是 s1 的一个排列。
```

Time  O(n) - n = s2.length(), each index enters and leaves the window once. Space O(1) - two fixed 26-slot counters.

## Solution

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
