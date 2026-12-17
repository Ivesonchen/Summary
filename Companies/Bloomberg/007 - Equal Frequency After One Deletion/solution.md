# Equal Frequency After One Deletion

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | EASY |
| Topics | HASH_TABLE, STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d9755f79db2fbcd7d7db73/practice?questionId=68d9756679db2fbcd7d7db74 |

## Problem

You are given a string `s` containing only lowercase English letters. Your task is to determine if it's possible to make the string "good" by removing **at most one** character.

A string is considered "good" if every character that appears in it has the same frequency of occurrence. For example, `"aabb"` is good because both `'a'` and `'b'` appear twice, whereas `"abac"` is not good because `'a'` appears twice, while `'b'` and `'c'` appear once.

Return `true` if `s` is already good or can become good by removing a single character, and `false` otherwise.

**Constraints:**
- 1 ≤ `s.length` ≤ `$$10^5$$`
- `s` consists of only lowercase English letters.

**Example 1:**
> **Input:** s = "xyyzz"
> **Output:** true
> **Explanation:** The character frequencies are {'x': 1, 'y': 2, 'z': 2}. By removing the single 'x', the string becomes "yyzz", which is a "good" string.

**Example 2:**
> **Input:** s = "xyyz"
> **Output:** true

**Example 3:**
> **Input:** s = "xxxxyyzz"
> **Output:** false

## 推荐算法

**统计每种频次下有几个字母**

允许不删，所以只有一种频次时已经合格。一次删除只能改变一个字母的频次。若有两种频次，只可能删光唯一的单次字母，或者把唯一的高频字母降到低频组。三种以上就无法一次消除差异。

字符串长 n。平均时间 O(n)，两张频次表合计 O(26)，Java 遍历时还复制字符数组，辅助空间 O(n)。

## 伪代码

```text
统计每个出现过的字母有几次，再统计每个次数对应几种字母
若只有一种次数，返回真；若多于两种，返回假
若恰有两种次数，从小到大记为低频和高频
    若低频为 1 且只有一个低频字母，返回真
    若高频恰好多 1 且只有一个高频字母，返回真
其余情况返回假
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean equalFrequency(String s) {
        Map<Character, Integer> charFreq = new HashMap<>();
        for (char c : s.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }

        // Frequency of frequencies
        Map<Integer, Integer> freqCount = new HashMap<>();
        for (int freq : charFreq.values()) {
            freqCount.put(freq, freqCount.getOrDefault(freq, 0) + 1);
        }

        if (freqCount.size() == 1) {
            return true;
        }

        if (freqCount.size() > 2) {
            return false;
        }

        List<Map.Entry<Integer, Integer>> sortedEntries = new ArrayList<>(freqCount.entrySet());
        sortedEntries.sort(Map.Entry.comparingByKey());

        int f1 = sortedEntries.get(0).getKey();
        int c1 = sortedEntries.get(0).getValue();
        int f2 = sortedEntries.get(1).getKey();
        int c2 = sortedEntries.get(1).getValue();

        // A single character with frequency 1 can be removed.
        if (f1 == 1 && c1 == 1) {
            return true;
        }

        // One character's frequency is higher by 1.
        if (f2 == f1 + 1 && c2 == 1) {
            return true;
        }

        return false;
    }
}
```

## Signature

```java
public boolean equalFrequency(String s)
```

## Test cases

**Case 1**

```
Input:    s = "xyyzz"
Expected: true
```

**Case 2**

```
Input:    s = "xyyz"
Expected: true
```

**Case 3**

```
Input:    s = "xxxxyyzz"
Expected: false
```

**Case 4**

```
Input:    s = "aabbc"
Expected: true
```

**Case 5**

```
Input:    s = "a"
Expected: true
```

**Case 6**

```
Input:    s = "zzzyy"
Expected: true
```

**Case 7**

```
Input:    s = "aaaaa"
Expected: true
```

**Case 8**

```
Input:    s = "abcdefg"
Expected: true
```
