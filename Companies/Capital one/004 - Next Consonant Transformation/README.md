# Next Consonant Transformation

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | EASY |
| Topics | ARRAY, STRING |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a367836e73e4abccc9bfe0/practice?questionId=69a367fe6e73e4abccc9bfe1 |

## Problem

You are given a string `s` consisting of lowercase English letters. Transform each character according to the following rules:

- If the character is a **vowel** (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`), it remains **unchanged**.
- If the character is a **consonant**, replace it with the **next consonant** in alphabetical order. The consonants wrap around cyclically, so after `'z'` the next consonant is `'b'`.

The consonants in order are: `['b', 'c', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z']`. Return the transformed string.

**Constraints:**
- 1 ≤ `s.length` ≤ `$$10^5$$`
- `s` consists of only lowercase English letters (`'a'`–`'z'`)

**Example 1:**
> **Input:** s = "abcz"
> **Output:** "acdb"
> **Explanation:** 'a' is a vowel and stays unchanged. 'b' is a consonant whose next consonant is 'c'. 'c' is a consonant whose next consonant is 'd'. 'z' is a consonant that wraps around to 'b'. The result is "acdb".

**Example 2:**
> **Input:** s = "aeiou"
> **Output:** "aeiou"

**Example 3:**
> **Input:** s = "bcdfg"
> **Output:** "cdfgh"

## Signature

```java
public String transformString(String s)
```

## Test cases

**Case 1**

```
Input:    s = "abcz"
Expected: "acdb"
```

**Case 2**

```
Input:    s = "aeiou"
Expected: "aeiou"
```

**Case 3**

```
Input:    s = "bcdfg"
Expected: "cdfgh"
```

**Case 4**

```
Input:    s = "helloworld"
Expected: "jemmoxosmf"
```

**Case 5**

```
Input:    s = "programming"
Expected: "qsohsanniph"
```

**Case 6**

```
Input:    s = "a"
Expected: "a"
```

**Case 7**

```
Input:    s = "z"
Expected: "b"
```
