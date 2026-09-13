# Longest Repeating Character Replacement

| Field | Value |
| --- | --- |
| Category | Sliding window |

## Problem

You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character, at most k times. Return the length of the longest substring containing the same letter you can get after performing those operations.

```text
Example: s = "AABABBA", k = 1 -> 4  ("AABA" -> "AAAA")
```

思路：可变长滑动窗口。窗口合法的条件是

```text
    windowLength - maxCountInWindow <= k
```

也就是"除了出现最多的那个字母，其余字符都能在 k 次内替换掉"。 右端不断扩张；一旦不合法就收缩左端。 maxCountInWindow 只增不减也没问题 —— 它只会让窗口停止增长， 而答案本身是历史最大窗口，不会被低估。

Time  O(n) - each index enters and leaves the window at most once. Space O(1) - a 26-slot counter.

## Solution

```java
public class Solution {
    public int characterReplacement(String s, int k) {
        int[] windowCounts = new int[26];
        int left = 0;
        int maxCountInWindow = 0;
        int longestLength = 0;

        for (int right = 0; right < s.length(); right++) {
            int entering = s.charAt(right) - 'A';
            windowCounts[entering]++;
            maxCountInWindow = Math.max(maxCountInWindow, windowCounts[entering]);

            while (right - left + 1 - maxCountInWindow > k) {
                windowCounts[s.charAt(left) - 'A']--;
                left++;
            }

            longestLength = Math.max(longestLength, right - left + 1);
        }

        return longestLength;
    }
}
```
