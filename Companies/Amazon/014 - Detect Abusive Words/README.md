# Detect Abusive Words

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/688bd4593867670cfb894187/practice?questionId=688bd5423867670cfb894188 |

## Problem

Many online platforms receive large volumes of user comments daily. To bypass automatic moderation, some users attempt to disguise abusive words using symbols, numbers, or alternate characters. For example, `"@ss"` might be a disguised form of `"ass"`.

You are given a list of `comments`, where each element is a string of text submitted by a user. You are also given a list of known `abuseWords`, which are lowercase English words without any obfuscation.

Additionally, you are provided with a transformation map in the form of two arrays:
- `transformMapKey` — an array of characters that may appear in obfuscated text (e.g., `'@'`, `'3'`, `'1'`)
- `transformMapVals` — a 2D array where `transformMapVals[i]` is the list of lowercase letters that `transformMapKey[i]` can be interpreted as

Your task is to detect which comments contain **at least one** abusive word, considering that the comment may contain transformed (obfuscated) characters. The transformation rules are defined only by the mapping provided. If a character is not listed in `transformMapKey` and is not an English letter, it should not be considered as part of a valid abusive word match.

Return a list of **0-based indices** of the comments that contain at least one abusive word (directly or via transformation).

**Constraints:**     
- 1 <= `comments.length` <= `$${10^4}$$`
- 1 <= `abuseWords.length` <= `$${10^3}$$`
- `transformMapKey.length == transformMapVals.length`
- Matching is **case-insensitive**

**Example 1:**
> **Inputs:** comments = ["You are such an @ss", "You are amazing"], abuseWords = ["ass", "fucker", "fuck"], transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"], transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"]];
> **Outputs:** [0]
> **Explanation:** The word "@ss" appears in the comment. With the mapping '@' -> 'a', it transforms into "ass", which is a known abusive word.

**Example 2:**
> **Inputs:** comments = ["Get lost you fxxk3r"], abuseWords = ["ass", "fucker", "fuck"], transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"], transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u", "c"],  ["f"], ["k"], ["s"], ["c"]];
> **Outputs:** [0]

**Example 3:**
> **Inputs:** comments = ["I love this!"], abuseWords = ["ass", "fucker", "fuck"], transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"], transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"]];
> **Outputs:** []

## Signature

```java
public List<Integer> detectAbuse(String[] comments, List<String> abuseWords, List<String> transformMapKey, List<List<String>> transformMapVals)
```

## Test cases

**Case 1**

```
Input:    comments = ["You are such an @ss", "You are amazing"]
Input:    abuseWords = ["ass", "fucker", "fuck"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i"], ["u"], ["f"], ["k"], ["s"], ["c"]]
Expected: [0]
```

**Case 2**

```
Input:    comments = ["Get lost you fxxk3r"]
Input:    abuseWords = ["ass", "fucker", "fuck"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u", "c"], ["f"], ["k"], ["s"], ["c"]]
Expected: [0]
```

**Case 3**

```
Input:    comments = ["I love this!"]
Input:    abuseWords = ["ass", "fucker", "fuck"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"]]
Expected: []
```

**Case 4**

```
Input:    comments = ["Nice work team!", "This is 5tup1d", "Well done, great effort!"]
Input:    abuseWords = ["ass", "fucker", "fuck", "stupid"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c", "5"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"], ["s"]]
Expected: [1]
```

**Case 5**

```
Input:    comments = ["Nice work team!", "This is 5tup1d", "Well done, great effort!", "You are such an @ss"]
Input:    abuseWords = ["ass", "fucker", "fuck", "stupid"]
Input:    transformMapKey = ["@", "0", "3", "1", "x", "f", "k", "s", "c", "5"]
Input:    transformMapVals = [["a"], ["o"], ["e"], ["i", "l"], ["u"], ["f"], ["k"], ["s"], ["c"], ["s"]]
Expected: [1, 3]
```
