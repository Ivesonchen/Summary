# Caesar Cipher Rotation

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/699f726b6e73e4abccc9b53b/practice?questionId=699f73ca6e73e4abccc9b540 |

## Problem

Classical substitution ciphers replace each symbol in a message with a different symbol according to a fixed rule. One of the earliest and best-known variants is the **Caesar cipher**, traditionally credited to Julius Caesar for protecting military correspondence in ancient Rome. 

The rule is simple: choose a constant rotation value, then "shift" every letter forward in the alphabet by that many positions. Because the Latin alphabet is treated as circular, moving past the letter `'Z'` causes the count to wrap around to `'A'` and continue from there.

In this programming challenge, you are asked to implement a Caesar cipher whose rotation value is **exactly 4**. You are given a non-empty string `text` consisting solely of **uppercase** English letters (`'A'` through `'Z'`). For every character in `text`, replace it with the letter that appears four positions later in the alphabet when counting cyclically. 

**Constraints:**

- 1 ≤ `text.length` ≤ 100
- `text` contains only the characters `'A'` through `'Z'`.
- The rotation value is fixed at 4.

**Example 1:**
> **Input:** text = "PINEAPPLE"
> **Output:** "TMRIETTPI"
> **Explanation:** Each letter is shifted forward by 4: 'P'->'T,' 'I'->'M', 'N'->'R', 'E'->'I', 'A'->'E', 'P'->'T', 'P'->'T', 'L'->'P', 'E'->'I'.

**Example 2:**
> **Input:** text = "ZEBRA"
> **Output:** "DIFVE"

**Example 3:**
> **Input:** text = "A"
> **Output:** "E"

## Signature

```java
public String encrypt(String text)
```

## Test cases

**Case 1**

```
Input:    text = "PINEAPPLE"
Expected: "TMRIETTPI"
```

**Case 2**

```
Input:    text = "ZEBRA"
Expected: "DIFVE"
```

**Case 3**

```
Input:    text = "A"
Expected: "E"
```

**Case 4**

```
Input:    text = "WXYZ"
Expected: "ABCD"
```

**Case 5**

```
Input:    text = "NETWORK"
Expected: "RIXASVO"
```

**Case 6**

```
Input:    text = "AAAA"
Expected: "EEEE"
```

**Case 7**

```
Input:    text = "XYZZYX"
Expected: "BCDDCB"
```

**Case 8**

```
Input:    text = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
Expected: "EFGHIJKLMNOPQRSTUVWXYZABCD"
```
