# Longest Substring with At Most K Distinct Characters

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 3 - Hard |

## Problem

Given a string s, find the length of the longest substring T that contains at most k distinct characters.

**Example**

- For example, Given s = "eceba", k = 3,
- T is "eceb" which its length is 4.
- Challenge
- O(n), n is the size of the string s.
- Tags Expand
- String Two Pointers LintCode Copyright Hash Table

## 推荐算法

**按字符计数，种类超过 k 时再收缩**

频次表只保留窗口内仍有的字符，表的大小就是种类数。每次向右加入一个字符，若种类太多，就从左边逐个移走，直到恢复合法。此时左端尽可能靠前，得到以当前字符结尾的最长合法子串。少于 k 种也能更新答案。

设串长为 n，不同码点数为 d，k 为正。每个码点至多进出各一次，时间平均 O(n)，额外空间 O(min(d, k + 1))。

## 伪代码

```text
若输入为 null 或 k 不为正，返回 0
从空窗口和空频次表开始，最长长度 ← 0
向右逐个加入码点，增加该字符的次数和窗口长度：
    当表中有超过 k 种字符时：
        从窗口左边移走一个码点，窗口长度减一
        把移走字符的次数减一，减到零就删掉这个键
    用当前窗口的码点数更新最长长度
返回最长长度
```

## Solution

```java
import java.util.*;

class Solution {
    public int lengthOfLongestSubstringKDistinct(String input, int k) {
        if (input == null || k <= 0) return 0;
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0, size = 0, best = 0;
        for (int right = 0; right < input.length(); ) {
            int c = input.codePointAt(right);
            right += Character.charCount(c);
            counts.merge(c, 1, Integer::sum);
            size++;
            while (counts.size() > k) {
                int out = input.codePointAt(left);
                left += Character.charCount(out);
                size--;
                if (counts.merge(out, -1, Integer::sum) == 0) counts.remove(out);
            }
            best = Math.max(best, size);
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
Better coding way    k 可以换成 2
```

### 原始代码（仅供对照）

```java
public int lengthOfLongestSubstringKDistinct(String input, int k) {
    // Write your solution here
    String s = input;
    if (s == null || s.length() == 0) return 0;
    int n = s.length();
    Map<Character, Integer> lastOccurMap = new HashMap<>();  //正是由于这个 才能确切的每次从左边删除一个 字符
    int left = 0, res = 0;

    for(int i = 0; i < s.length(); i++){
        lastOccurMap.put(s.charAt(i), i);
        while(lastOccurMap.size() > k){
            if(lastOccurMap.get(s.charAt(left)) == left) {
                lastOccurMap.remove(s.charAt(left));
            }
            left ++;
        }
        res = Math.max(res, i - left + 1);
    }

    return res;
}

class Solution {
    public int lengthOfLongestSubstringTwoDistinct(String s, int k) {
        if (s == null || s.length() == 0) return 0;
        int n = s.length();
        Map<Character, Integer> lastOccurMap = new HashMap<>();  //正是由于这个 才能确切的每次从左边删除一个 字符
        int left = 0, right = 0, max = 0;

        while (right < n) {
            if (lastOccurMap.size() <= k) { // add new char
                lastOccurMap.put(s.charAt(right), right++);
            }
            if (lastOccurMap.size() > k) { // clean up left-most char
                int leftMost = right;
                for (int index : lastOccurMap.values()) {
                    leftMost = Math.min(leftMost, index);
                }
                lastOccurMap.remove(s.charAt(leftMost));
                left = leftMost + 1;
            }

            max = Math.max(max, right - left); //不停地计算 最远距离
        }

        return max;
    }
}
```
