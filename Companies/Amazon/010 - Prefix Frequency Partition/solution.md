# Prefix Frequency Partition

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a330e616849fecc81440a3b/practice?questionId=6a330e686849fecc81440a3c |

## Problem

You are given a string `s` consisting only of uppercase English letters `'A'` to `'Z'`. A positive integer `len` is called **valid** if:

1. `len` is the length of some prefix of `s`;
2. The entire string `s` can be split into one or more non-overlapping substrings of length `len`.
3. Every substring has exactly the same character frequency distribution as the prefix `s[0..len - 1]`.

The substrings do not need to be identical. They only need to contain the same number of each character. Equivalently, a prefix length `len` is valid if `s` can be partitioned into blocks of length `len`, and every block has the same character frequency distribution as the prefix `s[0..len - 1]`.

Return the number of valid prefix lengths.

**Constraints:**
* 1 <= `s.length()` <= `$$10^5$$`
* `s` consists only of uppercase English letters `'A'` to `'Z'`.

**Example 1:**

> **Input:** s = "ABABAB"
> **Output:** 2
> **Explanation:** The valid prefix lengths are 2 and 6.
> * For len = 2, the prefix is "AB", whose character counts are {A: 1, B: 1}. The string can be split into ["AB", "AB", "AB"], and every block has the same character count.
> * For len = 6, the prefix is the entire string, so it forms one block and is always valid.

**Example 2:**
> **Input:** s = "ABABABABABABABAB"
> **Output:** 4

**Example 3:**
> **Input:** s = "ABBA"
> **Output:** 2

## 推荐算法

**枚举整除长度，用前缀计数比较各块的字母组成**

每块必须等长，候选长度一定整除串长。字符顺序可以不同，所以不比较原字符串，而是比较 26 个字母的出现次数。两行前缀计数相减就能得到任意一块的完整频次。

设 n 为串长，d 遍历 n 的所有正因数。时间 O(26n + 26Σ(n/d))，前缀表空间 O(26n)。

## 伪代码

```text
按顺序建立前缀表，第 i 行记录前 i 个字符的各字母次数
对长度 1 到 n 逐一尝试，只考虑 n 能整除的块长 d
    把前 d 个字符的频次作为标准
    从第二块起，每块用右端前缀减左端前缀得到频次
    任一字母不一致就放弃这个长度，所有块都相同才计数
返回有效块长的数量
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int countValidPartitions(String s) {
        int n = s.length();

        // Build prefix frequency matrix
        int[][] prefix = new int[n + 1][26];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i].clone();
            prefix[i + 1][s.charAt(i) - 'A']++;
        }

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i != 0) {
                continue;
            }

            boolean valid = true;
            for (int blockStart = i; blockStart < n; blockStart += i) {
                for (int c = 0; c < 26; c++) {
                    int blockFreq = prefix[blockStart + i][c] - prefix[blockStart][c];
                    if (blockFreq != prefix[i][c]) {
                        valid = false;
                        break;
                    }
                }
                if (!valid) {
                    break;
                }
            }

            if (valid) {
                count++;
            }
        }

        return count;
    }
}
```

## Signature

```java
public int countValidPartitions(String s)
```

## Test cases

**Case 1**

```
Input:    s = "ABABAB"
Expected: 2
```

**Case 2**

```
Input:    s = "ABABABABABABABAB"
Expected: 4
```

**Case 3**

```
Input:    s = "ABBA"
Expected: 2
```

**Case 4**

```
Input:    s = "ABBBAA"
Expected: 1
```

**Case 5**

```
Input:    s = "ABCABCABCABC"
Expected: 3
```

**Case 6**

```
Input:    s = "AAAA"
Expected: 3
```
