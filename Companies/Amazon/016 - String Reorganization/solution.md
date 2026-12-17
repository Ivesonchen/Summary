# String Reorganization

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | STRING, BACKTRACKING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6887e0ec6509c24ee64e4b20/practice?questionId=6887e0fc6509c24ee64e4b21 |

## Problem

*(This question is a variation of the LeetCode question [767. Reorganize String](https://leetcode.com/problems/reorganize-string/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a string `s` consisting of lowercase English letters, rearrange the characters of `s` so that **no two adjacent characters are the same.**

Return **all valid rearranged strings** that satisfy this requirement:
- Each string in the returned array must meet the requirement that no two adjacent characters are the same.
- If there are multiple valid rearrangements, return all of them in any order.
- If there is no valid rearrangement, return an empty array.

**Constraints:**
- 1 ≤ `s.length` ≤ 500
- `s` consists only of lowercase English letters (`'a'` to `'z'`).

**Example 1:**

> **Input:** s = "aab"
> **Output:** ["aba", "bab"]
> **Explanation:** Both "aba" and "bab" are valid rearrangements where no two identical characters are adjacent.

**Example 2:**
> **Input:** s = "aaab"
> **Output:** []
>

**Example 3:**
> **Input:** s = "vvvlo"
> **Output:** ["vlvov", "vovlv"]

## 推荐算法

**先判定能否隔开重复字符，再回溯列出所有合法排列**

本题要所有不同的结果，找到一个就停止的贪心方法不够。出现最多的字母必须能被其他字母隔开。先排除不可能的情形，再按字母顺序搜索，每一层只尝试一次同样的选择。

设长度 n、答案数 R，访问的递归状态数为 S。时间 O(n log n + Sn + Rn)，最坏随排列数增长。额外空间 O(n)，结果空间 O(Rn)。

## 伪代码

```text
统计字母频次，若有字符超过长度的一半向上取整，返回空列表
把字符排序，从空前缀开始递归
    若所有位置都填满，保存当前字符串
    依次考虑尚未使用的字符，跳过与前缀末尾相同的字符
    同一字母的前一个副本尚未使用时，不从后一个副本开新分支
    标记选中位置、追加字符，搜索下一位后撤销两项修改
返回按搜索顺序得到的所有不同排列
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<String> reorganizeString(String s) {
        int n = s.length();
        if (n == 0) return Collections.emptyList();

        // Early impossibility check
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        for (int f : freq) {
            if (f > (n + 1) / 2) {
                return Collections.emptyList();
            }
        }

        // Prepare for backtracking
        char[] chars = s.toCharArray();
        Arrays.sort(chars);

        boolean[] used = new boolean[n];
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        backtrack(chars, used, current, result);
        return result;
    }

    private void backtrack(char[] chars, boolean[] used, StringBuilder current, List<String> result) {
        if (current.length() == chars.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < chars.length; i++) {
            if (used[i]) continue;
            // Skip duplicates at this level
            if (i > 0 && chars[i] == chars[i - 1] && !used[i - 1]) continue;
            // Prevent adjacent identical characters
            if (current.length() > 0 && current.charAt(current.length() - 1) == chars[i]) continue;

            used[i] = true;
            current.append(chars[i]);

            backtrack(chars, used, current, result);

            current.deleteCharAt(current.length() - 1);
            used[i] = false;
        }
    }
}
```

## Signature

```java
public List<String> reorganizeString(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aab"
Expected: ["aba"]
```

**Case 2**

```
Input:    s = "aaab"
Expected: []
```

**Case 3**

```
Input:    s = "vvvlo"
Expected: ["vlvov", "vovlv"]
```

**Case 4**

```
Input:    s = "abc"
Expected: ["abc", "acb", "bac", "bca", "cab", "cba"]
```

**Case 5**

```
Input:    s = "aaabb"
Expected: ["ababa"]
```
