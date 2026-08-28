# Newspaper Text Alignment

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | GREEDY, ARRAY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/6999391a6e73e4abccc9a3b0/practice?questionId=699939266e73e4abccc9a3b1 |

## Problem

You are moderating a newspaper page and must format text according to specified alignment rules. Given `paragraphs` (a 2D array of words), `aligns` (an array of alignment directions), and `width` (the maximum number of characters per line), produce a formatted newspaper page.

For each paragraph, pack as **many words as possible** onto each line (words are separated by single spaces), starting a new line when the next word would exceed `width`. Then pad each line to exactly `width` characters:
- If `aligns[i]` is `"LEFT"`: add **trailing** spaces.
- If `aligns[i]` is `"RIGHT"`: add **leading** spaces.

Surround the entire result with a border of `*` characters. The first and last rows are full rows of `'*'` characters of length `width + 2`. Each content row starts and ends with one `*`, with exactly `width` characters of content in between. The `'*'` border characters do **not** count toward `width`.

Return the formatted newspaper page as a list of strings.

**Constraints:**
- 1 ≤ `paragraphs.length` ≤ 100
- 1 ≤ `paragraphs[i].length` ≤ 100
- 1 ≤ `paragraphs[i][j].length` ≤ `width`
- 1 ≤ `width` ≤ 200
- `aligns[i]` is either `"LEFT"` or `"RIGHT"`
- It is guaranteed that every word fits within `width`

**Example 1:**

> **Input:** paragraphs = [["hello", "world"], ["How", "areYou", "doing"], ["Please look", "and align", "to right"]], aligns = ["LEFT", "RIGHT", "RIGHT"], width = 16
> **Output:** 
[
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*", 
&nbsp; "\*hello world     \*", 
&nbsp; "\*How areYou doing\*", 
&nbsp; "\*     Please look\*", 
&nbsp; "\*       and align\*", 
&nbsp; "\*        to right\*", 
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*"
]
> **Explanation:** 
> - Paragraph 0 packs both words onto one line with combined length 11; since width = 16, 5 trailing spaces are added for "LEFT" alignment. 
> - Paragraph 1 packs all three words onto one line with length exactly 16, so no padding is needed. 
> - Paragraph 2 places each word on its own line with leading spaces for "RIGHT" alignment. The border rows are 18 asterisks (width + 2).

**Example 2:**

> **Input:** paragraphs = [["hello"]], aligns = ["LEFT"], width = 10
> **Output:** 
[
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*", 
&nbsp; "\*hello     \*", 
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*"
]

**Example 3:**

> **Input:** paragraphs = [["hello"]], aligns = ["RIGHT"], width = 10
> **Output:** 
[
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*", 
&nbsp; "\*     hello\*", 
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*"
]

## Signature

```java
public List<String> formatNewspaper(List<List<String>> paragraphs, List<String> aligns, int width)
```

## Test cases

**Case 1**

```
Input:    paragraphs = [["hello", "world"], ["How", "areYou", "doing"], ["Please look", "and align", "to right"]]
Input:    aligns = ["LEFT", "RIGHT", "RIGHT"]
Input:    width = 16
Expected: ["******************", "*hello world     *", "*How areYou doing*", "*     Please look*", "*       and align*", "*        to right*", "******************"]
```

**Case 2**

```
Input:    paragraphs = [["hello"]]
Input:    aligns = ["LEFT"]
Input:    width = 10
Expected: ["************", "*hello     *", "************"]
```

**Case 3**

```
Input:    paragraphs = [["hello"]]
Input:    aligns = ["RIGHT"]
Input:    width = 10
Expected: ["************", "*     hello*", "************"]
```

**Case 4**

```
Input:    paragraphs = [["one", "two", "three", "four"], ["alpha", "beta"]]
Input:    aligns = ["LEFT", "RIGHT"]
Input:    width = 8
Expected: ["**********", "*one two *", "*three   *", "*four    *", "*   alpha*", "*    beta*", "**********"]
```

**Case 5**

```
Input:    paragraphs = [["abcde", "fghij"]]
Input:    aligns = ["LEFT"]
Input:    width = 11
Expected: ["*************", "*abcde fghij*", "*************"]
```

**Case 6**

```
Input:    paragraphs = [["hello", "world"]]
Input:    aligns = ["RIGHT"]
Input:    width = 5
Expected: ["*******", "*hello*", "*world*", "*******"]
```

**Case 7**

```
Input:    paragraphs = [["a"], ["b"], ["c"]]
Input:    aligns = ["LEFT", "RIGHT", "LEFT"]
Input:    width = 4
Expected: ["******", "*a   *", "*   b*", "*c   *", "******"]
```
