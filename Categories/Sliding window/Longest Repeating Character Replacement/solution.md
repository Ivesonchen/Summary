# Longest Repeating Character Replacement

| Field | Value |
| --- | --- |
| Category | Sliding window |

## Problem

You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character, at most k times. Return the length of the longest substring containing the same letter you can get after performing those operations.

```text
Example: s = "AABABBA", k = 1 -> 4  ("AABA" -> "AAAA")
```

## 推荐算法

**保留窗口中出现最多的大写字母，替换其余字符**

按原题实现的 A 到 Z 计数。窗口长为 w，最多的字母出现 f 次，把其余字母都换成它只需 w − f 次，换成别的不会更省。若超过 k 就从左边删。每次删除后重新检查 26 个计数，保证 f 反映当前窗口而非历史最大值。

串长为 n。左右端各至多走 n 步，每步最多比较 26 项，时间 O(26n) 即 O(n)，额外空间 O(1)。

## 伪代码

```text
把 26 个字母的计数、最高频次、左端和最长长度都设为 0
从左向右加入大写字母：
    把该字母的次数加一，据此更新最高频次
    当窗口长度 − 最高频次大于 k 时：
        扣掉左端字母的一次计数，左端前进一步
        从 26 个计数中重新取最大值
    用恢复合法后的窗口长度更新最长长度
返回最长长度
```

## Solution

```java
class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0, most = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'A';
            most = Math.max(most, ++count[c]);
            while (right - left + 1 - most > k) {
                count[s.charAt(left++) - 'A']--;
                most = 0;
                for (int x : count) most = Math.max(most, x);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：可变长滑动窗口。窗口合法的条件是

```text
    windowLength - maxCountInWindow <= k
```

也就是"除了出现最多的那个字母，其余字符都能在 k 次内替换掉"。 右端不断扩张；一旦不合法就收缩左端。 maxCountInWindow 只增不减也没问题 —— 它只会让窗口停止增长， 而答案本身是历史最大窗口，不会被低估。

Time  O(n) - each index enters and leaves the window at most once. Space O(1) - a 26-slot counter.

### 原始代码（仅供对照）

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
