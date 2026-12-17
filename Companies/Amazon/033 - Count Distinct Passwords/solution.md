# Count Distinct Passwords

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a4cc692a9ed767fa215430/practice?questionId=67a4ce0f2a9ed767fa215431 |

## Problem

Weak passwords are prone to hacking, prompting developers to design new methods for evaluating password strength. One innovative approach measures a password's "variability"—the number of distinct strings obtainable by reversing any one contiguous substring of the original password.

When a substring is reversed, if it does not change the order (as in the case of a single character or a palindromic sequence), the result remains the original password.

Implement the function `countDistinctPasswords` which takes a string password and returns the number of distinct strings that can be formed through a single substring reversal.

> A **substring** is defined as a contiguous block of characters. For example, in "abcd", valid substrings include "a", "bcd", and "abcd"; while "ac" is not a valid substring.

**Constraints:**

- 1 ≤ `password.length` ≤ 10<sup>5</sup>
- The password is composed of lowercase English letters.

**Example 1:**
> **Input:** password = "abc"
> **Output:** 4
> **Explanation:** There are 4 distinct passwords that can be obtained from the original password:
> - Reversing any substring of length 1 gives the original string "abc", e.g. <u>a</u>bc -> abc
> - Reversing the substring "ab" gives a new string "bac". <u>ab</u>c -> bac
> - Reversing the substring "bc" gives a new string "acb". a<u>bc</u> -> acb
> - Reversing the substring "abc" gives a new string "cba". <u>abc</u> -> cba

**Example 2:**

> **Input:** password = "abaa"
> **Output:** 4
> **Explanation:** The strings that can be formed are "abaa", "aaba", "baaa" and "aaab".

**Example 3:**
> **Input:** password = "abcd"
> **Output:** 7

## 推荐算法

**把不同的反转结果对应到一对不同字符的端点**

若反转区间两端相同，去掉这一对端点不会改变结果。不断缩短后，要么结果就是原串，要么剩下两个不同的端点。它们正好是结果与原串最先和最后不同的位置，因此每个这样的下标对恰好贡献一种新串。

字符串长 n，时间 O(n)，小写字母的计数空间 O(26)。完整计数用 long 保存，超过 int 范围时使用 countExact。

## 伪代码

```text
给不变的原串预留一种结果
按顺序读入字符，记录此前各个字母出现了多少次
    以当前位置为右端点
    左端点可选数 ← 前面的位置总数 − 前面相同字母的个数
    把可选数累加到答案，再登记当前字母
返回不同结果总数
```

## Solution

```java
class Solution {
    public int countDistinctPasswords(String password) {
        return Math.toIntExact(countExact(password));
    }

    public long countExact(String text) {
        int[] seen = new int[26];
        long count = 1;
        for (int i = 0; i < text.length(); i++) {
            int letter = text.charAt(i) - 'a';
            count += i - seen[letter];
            seen[letter]++;
        }
        return count;
    }
}
```

## Signature

```java
public int countDistinctPasswords(String password)
```

## Test cases

**Case 1**

```
Input:    password = "abc"
Expected: 4
```

**Case 2**

```
Input:    password = "abaa"
Expected: 4
```

**Case 3**

```
Input:    password = "abcd"
Expected: 7
```

**Case 4**

```
Input:    password = "abba"
Expected: 5
```

**Case 5**

```
Input:    password = "aaaa"
Expected: 1
```
