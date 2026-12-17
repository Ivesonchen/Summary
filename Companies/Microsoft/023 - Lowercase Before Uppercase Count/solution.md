# Lowercase Before Uppercase Count

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fbd93f216af53465a721a1/practice?questionId=67fbdd34216af53465a721a5 |

## Problem

Given a string `s` contains both uppercase and lowercase letters, determine how many **distinct** letters (case insensitive) fulfill the rule that every lowercase occurrence of a letter only appears before any uppercase occurrence of the same letter. If a letter appears solely in lowercase or only in uppercase, it automatically satisfies this condition.

**Constraints:**
- 1 ≤ `s.length` ≤ `$$10^{5}$$`
- The string contains only English letters.

**Example 1:**
> **Input:** s = "aaAbcCABBcDe"
> **Output:** 4
> **Explanation:** There are 3 distinct letters, but only 'a', 'b', 'D' and 'e' meet the criteria.
> - 'a': lowercase "aa" appears at indices 0, 1 before uppercase 'A' at index 2, so it qualifies.
> - 'b': lowercase 'b' at index 3 comes before uppercase 'B' at indices 6, 7, so it qualifies.
> - 'c': lowercase 'c' at index 10 appears after uppercase 'C' at index 5, so it fails.
> - 'D': uppercase 'D' only appears once, which automatically satisfies the condition.
> - 'e': lowercase 'e' only appears once, which automatically satisfies the condition.

**Example 2:**
> **Input:** s = "abcxyz"
> **Output:** 6

**Example 3:**
> **Input:** s = "aaabbbCCCdddEEE"
> **Output:** 5

## 推荐算法

**逐字母比较最后一个小写和第一个大写的位置**

要让所有小写都出现在所有大写之前，只需检查两类位置中最接近违反条件的两个端点。只出现一种大小写的字母自动合格，两种都没出现的字母不能计入。

设字符串长 n。扫描字符串和 26 个字母的总时间 O(n+26)，空间 O(26)，对固定字母表为 O(1)。

## 伪代码

```text
把每个字母的最早大写位置、最晚小写位置都标记为未出现
从左到右扫描字符串
    遇到小写就覆盖它的最晚位置，遇到大写只记录第一次出现的位置
逐个检查 26 个字母
    两种写法都没有就跳过，只有一种写法就计入
    两种都有时，仅在最晚小写位置小于最早大写位置时计入
返回合格的不同字母数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    int[] earliestUpper = new int[26];
    int[] latestLower = new int[26];

    public int countValidChars(String s) {
        for (int i = 0; i < 26; i++) {
            earliestUpper[i] = -1;
            latestLower[i] = -1;
        }

        // Collect the earliest uppercase and latest lowercase positions
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLowerCase(ch)) {
                int idx = ch - 'a';
                latestLower[idx] = i;
            }
            else if (Character.isUpperCase(ch)) {
                int idx = ch - 'A';
                if (earliestUpper[idx] == -1) {
                    earliestUpper[idx] = i;
                }
            }
        }

        int count = 0;
        for (int i = 0; i < 26; i++) {
            // Skip if letter not encountered at all
            if (earliestUpper[i] == -1 && latestLower[i] == -1) {
                continue;
            }
            // If letter only has uppercase or only has lowercase, it's automatically valid
            if (earliestUpper[i] == -1 || latestLower[i] == -1) {
                count++;
            }
            else {
                // If the latest lowercase index is before the earliest uppercase index, valid
                if (latestLower[i] < earliestUpper[i]) {
                    count++;
                }
            }
        }
        return count;

     }
}
```

## Signature

```java
public int countValidChars(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aaAbcCABBcDe"
Expected: 4
```

**Case 2**

```
Input:    s = "abcxyz"
Expected: 6
```

**Case 3**

```
Input:    s = "aaabbbCCCdddEEE"
Expected: 5
```

**Case 4**

```
Input:    s = "ABCXYZ"
Expected: 6
```

**Case 5**

```
Input:    s = "zZyYxXaAa"
Expected: 3
```

**Case 6**

```
Input:    s = "abcXYZcba"
Expected: 6
```

**Case 7**

```
Input:    s = "AaBbCcDD"
Expected: 1
```
