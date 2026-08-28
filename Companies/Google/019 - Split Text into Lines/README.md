# Split Text into Lines

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/68756b86ab23078e4e46aa30/practice?questionId=68757267ab23078e4e46aa3c |

## Problem

Given a non-empty string `text` and an integer `maxWidth`, return the **minimum number of lines** required to fit all words in `text` such that:

* Each line contains one or more words separated by a **single space**.
* The total length of each line (including spaces) does not exceed `maxWidth`, unless a single word is longer than `maxWidth` (in which case it is placed alone, even if it overflows). 

* Words are separated by one or more spaces in the original `text`, but output lines must use **exactly one space** between words.
* There is no need to justify lines or adjust the spacing.

**Constraints:**
- `text` may contain letters, digits, punctuation, and spaces.
- 0 ≤ `text.length` ≤ `$$10^6$$`
- 1 ≤ `maxWidth` ≤ `$$10^6$$`

**Example 1:** 
> **Input:** text = "Hello world", maxWidth = 11
> **Output:** 1
> **Explanation:** All words fit: "Hello world" has length 11.

**Example 2:** 
> **Input:** text = "Hello world example", maxWidth = 11
> **Output:** 2

**Example 3:** 
> **Input:** text = "A longwordhere beyond", maxWidth = 5
> **Output:** 3

## Signature

```java
public int splitWords(String text, int maxWidth)
```

## Test cases

**Case 1**

```
Input:    text = "Hello world"
Input:    maxWidth = 11
Expected: 1
```

**Case 2**

```
Input:    text = "Hello world example"
Input:    maxWidth = 11
Expected: 2
```

**Case 3**

```
Input:    text = "A longwordhere beyond"
Input:    maxWidth = 5
Expected: 3
```

**Case 4**

```
Input:    text = "   The   quick brown    fox  jumps   over    the lazy   dog   "
Input:    maxWidth = 10
Expected: 5
```

**Case 5**

```
Input:    text = "a  bb   ccc dddd     eeeee f"
Input:    maxWidth = 4
Expected: 5
```
