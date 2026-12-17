# Minimum Deletions to Make Character Frequencies Unique

| Field | Value |
| --- | --- |
| Category | String |

## Problem

A string s is called good if there are no two different characters in s that have the same frequency.

Given a string s, return the minimum number of characters you need to delete to make s good.

The frequency of a character in a string is the number of times it appears in the string. For example, in the string "aab", the frequency of 'a' is 2, while the frequency of 'b' is 1.

## 推荐算法

**从高到低安排频次，尽量多保留每种字符**

只能删除，所以原频次是保留次数的上限。若原频次大的反而保留得少，交换两者的保留次数也不会超出上限。因此可以按原频次降序分配，每次取允许的最大值，给下一种留下尽量大的上限。正频次必须严格递减，零表示已删光，可以重复。

串长为 n，不同码点数为 d。计数和排序的时间平均 O(n + d log(d + 1))，额外空间 O(d)。

## 伪代码

```text
按码点统计频次，把所有频次从大到小排列
可保留上限 ← 无穷大，删除总数 ← 0
依次取原频次 f：
    保留数 ← f 与上限中较小的一个
    删除总数加上 f − 保留数
    下一种的上限 ← 保留数 − 1，但不低于 0
返回删除总数
```

## Solution

```java
import java.util.*;

class Solution {
    public int minDeletions(String s) {
        Map<Integer, Integer> counts = new HashMap<>();
        s.codePoints().forEach(c -> counts.merge(c, 1, Integer::sum));
        int[] freq = counts.values().stream().mapToInt(Integer::intValue).sorted().toArray();
        int limit = Integer.MAX_VALUE, removed = 0;
        for (int i = freq.length - 1; i >= 0; i--) {
            int keep = Math.min(limit, freq[i]);
            removed += freq[i] - keep;
            limit = Math.max(0, keep - 1);
        }
        return removed;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public int minDeletions(String s) {
    int freq[] = new int[26];
    for (char c : s.toCharArray())
      freq[c - 'a']++;
    Arrays.sort(freq);
    int keep = freq[25], prev = keep;
    for (int i = 24; i >= 0 && freq[i] != 0 && prev != 0; i--) {
      prev = Math.min(freq[i], prev - 1);
      keep += prev;
    }
    return s.length() - keep;
  }
}
```
