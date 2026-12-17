# Minimum Idleness After K Flips

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | HARD |
| Topics | BINARY_SEARCH, SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/699b55036e73e4abccc9a863/practice?questionId=699e789b6e73e4abccc9b2c8 |

## Problem

*(This question is a variation of the LeetCode question [424. Longest Repeating Character Replacement
](https://leetcode.com/problems/longest-repeating-character-replacement/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A game renders shaders using two GPUs: GPU `a` and GPU `b`.

You are given a string `s` where:

- `s[i] = 'a'` → the `$$i^{th}$$` shader uses GPU `a`
- `s[i] = 'b'` → the `$$i^{th}$$` shader uses GPU `b`

The **idleness** of the system is defined as the **maximum** number of consecutive shaders that use the same GPU.

You want to minimize this idleness to balance the load. You are allowed to modify the schedule by performing at most `k` operations. In one operation, you can flip the assignment of any single shader:
-   Change `'a'` to `'b'`
-   Change `'b'` to `'a'`

Your task is to find the **minimum possible idleness** value that can be achieved by performing at most `k` flips optimally.

**Constraints:**
-   1 ≤ `s.length` ≤ 10⁵
-   0 ≤ `k` ≤ `s.length`
-   `s` consists only of lowercase English letters `'a'` and `'b'`.

**Example 1:**
> **Input:** s = "aabbbaaaa", k = 2
> **Output:** 2
> **Explanation:** The optimal way is to use 2 flips: flip one character in "bbb" to split it, and flip one character in "aaaa" to split it. The final string could be "aabab aaba". The shaders can be split as  "aa", "b", "a", "b", "aa", "b", "a", which achieves minimal idleness 2.

**Example 2:**
> **Input:** s = "aaabb", k = 0
> **Output:** 3

**Example 3:**
> **Input:** s = "aaaa", k = 1
> **Output:** 2

## 推荐算法

**二分最长连续段的上限，分两种情况计算最少翻转数**

上限 L 越大越容易满足。L 为 1 时，整串必须交替，只能试两种起始字符。L 至少为 2 时，同字符段中每 L+1 个连续位置至少要翻一个。按此间隔翻转，若最后一次正落在段尾就向前挪一位，仍能隔开长段且不与相邻段合并，因此长度 d 的段恰需 ⌊d/(L+1)⌋ 次。

设字符串长 n。每次可行性检查只扫描一遍，时间 O(n log(n+1))，额外空间 O(1)。

## 伪代码

```text
把最长连续段的候选范围定为 1 到字符串长度
当范围内还有多个值时，取中间值 L 作为上限
    若 L = 1，分别统计与 abab… 和 baba… 的不同位置数，取较小值
    若 L ≥ 2，从左到右找出每一段极大的相同字符
        将段长整除 (L+1) 的商加到所需次数中，超过 k 即可判为不可行
    所需次数不超过 k 时把上界降到 L，否则把下界提高到 L+1
上下界相遇时，返回这个最小可行上限
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findMinimumIdleness(String s, int k) {
        int lo = 1, hi = s.length();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (can(s, k, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean can(String s, int k, int L) {
        if (L == 1) {
            int mis1 = 0, mis2 = 0;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (ch != (i % 2 == 0 ? 'a' : 'b')) {
                    mis1++;
                }
                if (ch != (i % 2 == 0 ? 'b' : 'a')) {
                    mis2++;
                }
            }
            return Math.min(mis1, mis2) <= k;
        } else {
            int flips = 0;
            int i = 0;
            while (i < s.length()) {
                int j = i;
                while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
                flips += (j - i) / (L + 1);
                if (flips > k) {
                    return false;
                }
                i = j;
            }
            return true;
        }
    }
}
```

## Signature

```java
public int findMinimumIdleness(String s, int k)
```

## Test cases

**Case 1**

```
Input:    s = "aabbbaaaa"
Input:    k = 2
Expected: 2
```

**Case 2**

```
Input:    s = "aaabb"
Input:    k = 0
Expected: 3
```

**Case 3**

```
Input:    s = "ababab"
Input:    k = 0
Expected: 1
```

**Case 4**

```
Input:    s = "aaaa"
Input:    k = 0
Expected: 4
```

**Case 5**

```
Input:    s = "aaaa"
Input:    k = 1
Expected: 2
```

**Case 6**

```
Input:    s = "aaaa"
Input:    k = 2
Expected: 1
```

**Case 7**

```
Input:    s = "aab"
Input:    k = 1
Expected: 1
```

**Case 8**

```
Input:    s = "aab"
Input:    k = 0
Expected: 2
```

**Case 9**

```
Input:    s = "aaaaaaa"
Input:    k = 1
Expected: 3
```

**Case 10**

```
Input:    s = "aaaaaaa"
Input:    k = 2
Expected: 2
```

**Case 11**

```
Input:    s = "aaabbbbaaa"
Input:    k = 3
Expected: 2
```

**Case 12**

```
Input:    s = "aaabbbbaaa"
Input:    k = 2
Expected: 3
```
