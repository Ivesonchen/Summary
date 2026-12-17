# Most Frequent Substring

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/695c6f1968e2c0dd046c4951/practice?questionId=695c711d68e2c0dd046c4955 |

## Problem

A text analysis program needs to identify the **most frequently** occurring substring of a specific length within a given lowercase string.

Given a string `str` and an integer `n`, return the substring of length `n` that appears the most times in `str`. If more than one substring has the highest frequency, return the **lexicographically smallest** one. Return an empty string if no such valid substring is found.

A *substring* is defined as a sequence of contiguous characters in `str`. Overlapping substrings are counted separately; for example, in `"aaaa"` with `n = 2`, the substring `"aa"` appears three times.

**Constraints:**
* 1 ≤ `str.length` ≤ 10<sup>5</sup>
* 1 ≤ `n` ≤ `str.length`
* `str` consists only of lowercase English letters

**Example 1:**
> **Input:** str = "inengineering", n = 2
> **Output:** "in"
> **Explanation:** The substring "in" appears three times, which is the highest frequency among all substrings of length 2.

**Example 2:**
> **Input:** str = "zabzab", n = 2
> **Output:** "ab"

**Example 3:**
> **Input:** str = "aaaaa", n = 1
> **Output:** "a"

## 推荐算法

**倍增子串长度，用字典序排名代替复制长字符串**

若已有长为 w 的片段排名，就能用新片段最左和最右各 w 个字符的排名来比较长至 2w 的片段。两块即使重叠也覆盖整段，先比较左块，左块相同才看右块。相同的排名对得到同一个编号，统计时就不必为每个起点保存一份长字符串。

原串长 L，目标长度为 n。每轮排序并二分压缩排名，时间 O(L log(L + 1) log(n + 1))，数组和结果共占 O(L) 空间。

## 伪代码

```text
长度不合法或字符串为空时返回空串，用小写字母顺序作为长度 1 的排名
当前长度 w 小于 n 时，将下一长度定为 2w 与 n 的较小者
    为每个有效起点取出新片段前 w 位和后 w 位的排名
    按先左后右的顺序将排名对编码成整数，排序一份副本
    二分查找各编码在有序副本中的位置，用作该起点的新排名，更新 w
在长度 n 的所有起点上累计排名频次，重叠出现也逐个计数
    频次更高就更新答案，平局选排名较小的起点所对应的片段
只截取一次获胜的 n 个字符并返回
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public String getMaxFrequentSubstring(String s, int n) {
        if (s == null || n <= 0 || n > s.length()) return "";
        int length = s.length();
        long base = Math.max(26, length);
        int[] rank = new int[length];
        for (int i = 0; i < length; i++) rank[i] = s.charAt(i) - 'a';

        int width = 1;
        while (width < n) {
            int next = Math.min(width * 2, n);
            int size = length - next + 1;
            long[] pairs = new long[size];
            for (int i = 0; i < size; i++) {
                pairs[i] = rank[i] * base + rank[i + next - width];
            }
            long[] sorted = pairs.clone();
            Arrays.sort(sorted);
            for (int i = 0; i < size; i++) {
                rank[i] = Arrays.binarySearch(sorted, pairs[i]);
            }
            width = next;
        }

        int[] counts = new int[Math.max(26, length)];
        int best = 0, frequency = 0;
        for (int i = 0; i + n <= length; i++) {
            int count = ++counts[rank[i]];
            if (count > frequency || (count == frequency && rank[i] < rank[best])) {
                best = i;
                frequency = count;
            }
        }
        return s.substring(best, best + n);
    }
}
```

## Signature

```java
public String getMaxFrequentSubstring(String s, int n)
```

## Test cases

**Case 1**

```
Input:    s = "inengineering"
Input:    n = 2
Expected: "in"
```

**Case 2**

```
Input:    s = "zabzab"
Input:    n = 2
Expected: "ab"
```

**Case 3**

```
Input:    s = "aaaaa"
Input:    n = 1
Expected: "a"
```

**Case 4**

```
Input:    s = "banana"
Input:    n = 2
Expected: "an"
```

**Case 5**

```
Input:    s = "abc"
Input:    n = 4
Expected: ""
```

**Case 6**

```
Input:    s = "hello"
Input:    n = 5
Expected: "hello"
```
