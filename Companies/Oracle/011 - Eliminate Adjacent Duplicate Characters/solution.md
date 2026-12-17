# Eliminate Adjacent Duplicate Characters

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/688fdf98b3f942cc1004c024/practice?questionId=688fe380b3f942cc1004c02a |

## Problem

You are given a lowercase string `str` of length *L*. In one operation, you may change any single character to any other lowercase letter. Determine the **minimum** number of operations required so that **no two adjacent characters** in the string are the same.

**Constraints:**

* 1 ≤ *L* ≤ `$$10^5$$`
* `str` consists only of lowercase English letters (`'a'` - `'z'`).

**Example 1:**

> **Input:** str = "caaab"
> **Output:** 1
> **Explanation:** Change the second 'a' (index 2) to any letter other than 'a' or 'c' (for instance 'b'), yielding "cabab", which has no adjacent duplicates.

**Example 2:**

> **Input:** str = "xxxxxxx"
> **Output:** 3

**Example 3:**

> **Input:** str = "ab"
> **Output:** 0

## 推荐算法

**从左到右给每对不重叠的相邻重复字符计一次替换**

一段相同字符每两个组成一对，每对至少要改一个。总能把第二个改成不同于左右邻居的字母，因此这一下界可以达到。改过的位置不再和下一个字符冲突，可以跳过下一次比较。

设字符串长 L。扫描时间 O(L)，只维护位置和替换数，空间 O(1)。

## 伪代码

```text
将替换数设为 0，从第二个字符开始检查
若当前字符与前一个字符不同，只前进一步
若两者相同，记一次对当前字符的替换
    把它视为已改成不同于两侧的字母，前进两步
重复到越过末尾，返回替换数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int minOperations(String str) {
        int ops = 0;
        int n = str.length();
        for (int i = 1; i < n; i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                ops++;
                i++;  // skip the next character so we don't double-count within the same run
            }
        }
        return ops;
    }
}
```

## Signature

```java
public int minOperations(String str)
```

## Test cases

**Case 1**

```
Input:    str = "caaab"
Expected: 1
```

**Case 2**

```
Input:    str = "xxxxxxx"
Expected: 3
```

**Case 3**

```
Input:    str = "ab"
Expected: 0
```

**Case 4**

```
Input:    str = "aabbaa"
Expected: 3
```

**Case 5**

```
Input:    str = "a"
Expected: 0
```
