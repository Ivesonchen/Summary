# Find Redundant Substring

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM, HASH_TABLE |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/676f9b81366afdc1233e4ff3/practice?questionId=677041e0366afdc1233e4ff4 |

## Problem

A company is developing a tool to identify redundant words in advertisements. A string is considered **redundant** if its length satisfies the equation: `$$|word| = a \times V + b \times C$$`, where:
- `$$V$$` is the number of vowels in the string.
- `$$C$$` is the number of consonants in the string.
- `$$a$$` and `$$b$$` are given integers.

Given a string `word`, and two integers `a` and `b`, determine the number of redundant substrings within `word`.

**Constraints:**
- `$$1 \leq |word| \leq 10^5$$`
- `word` consists of lowercase English letters.
- `$$-10^4 \leq a, b \leq 10^4$$`

**Example 1:**
> **Input:** word = "abbacc", a = -1, b = 2
> **Output:** 5
> **Explanation:** The redundant substrings are "abb", "bba", "bac", "acc", and "abbacc". Each satisfies the equation `$$|word| = -1 \times V + 2 \times C$$`
> | Substring | Vowels | Consonants | Length | Calculation |
> | --- | --- | --- | --- | --- |
> | "abb" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "bba" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "bac" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "acc" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "abbacc" | 2 | 4 | 6 | -1 × 2 + 2 × 4 = 6 |

**Example 2:**
> **Input:** word = "akljfs", a = -2, b = 1
**Output:** 15

**Example 3:**
> **Input:** word = "ababababa", a = -2, b = 3
**Output:** 2

## Signature

```java
public int getRedundantSubstrings(String word, int a, int b)
```

## Test cases

**Case 1**

```
Input:    word = "abbacc"
Input:    a = -1
Input:    b = 2
Expected: 5
```

**Case 2**

```
Input:    word = "akljfs"
Input:    a = -2
Input:    b = 1
Expected: 15
```

**Case 3**

```
Input:    word = "ababababa"
Input:    a = -2
Input:    b = 3
Expected: 2
```

**Case 4**

```
Input:    word = "xyz"
Input:    a = 0
Input:    b = 1
Expected: 6
```

**Case 5**

```
Input:    word = "aeiou"
Input:    a = 1
Input:    b = -1
Expected: 15
```
