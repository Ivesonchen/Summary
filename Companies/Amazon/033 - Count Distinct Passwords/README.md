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
