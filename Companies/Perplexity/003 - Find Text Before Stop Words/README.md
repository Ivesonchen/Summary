# Find Text Before Stop Words

| Field | Value |
| --- | --- |
| Company | Perplexity |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/perplexity/coding-questions/69dfe74795e80ae213e5c78f/practice?questionId=69dfe86895e80ae213e5c79a |

## Problem

You are building a content moderation pipeline. Given an input string `text` and an array of stop words `stopWords`, return the substring of `text` that appears before the **first** occurrence of any stop word. Stop words are matched as exact substrings (case-sensitive).
 
If no stop word is found in `text`, return the entire string. If a stop word appears at the very beginning, return an empty string (`""`). When multiple stop words are present, the one with the **smallest** starting index determines the cutoff.

**Constraints:**
- 1 ≤ `text.length` ≤ 10<sup>6</sup>
- 1 ≤ `stopWords.length` ≤ 100
- 1 ≤ `stopWords[i].length` ≤ 50

**Example 1:**
> **Input:** text = "This is a test\<stop> message", stopWords = ["\<stop>", "\<end>"]
> **Output:** "This is a test"
> **Explanation:** "\<stop>" starts at index 14 in the string, so everything before it is returned.

**Example 2:**
> **Input:** text = "Hello world", stopWords = ["BREAK", "HALT"]
> **Output:** "Hello world"

**Example 3:**
> **Input:** text = "Start===middle---end", stopWords = ["---", "==="]
> **Output:** "Start"

## Signature

```java
public String findTextBeforeStop(String text, List<String> stopWords)
```

## Test cases

**Case 1**

```
Input:    text = "This is a test<stop> message"
Input:    stopWords = ["<stop>", "<end>"]
Expected: "This is a test"
```

**Case 2**

```
Input:    text = "Hello world"
Input:    stopWords = ["BREAK", "HALT"]
Expected: "Hello world"
```

**Case 3**

```
Input:    text = "Start===middle---end"
Input:    stopWords = ["---", "==="]
Expected: "Start"
```

**Case 4**

```
Input:    text = "<stop>nothing here"
Input:    stopWords = ["<stop>"]
Expected: ""
```

**Case 5**

```
Input:    text = "some text here<break>"
Input:    stopWords = ["<stop>", "<break>"]
Expected: "some text here"
```

**Case 6**

```
Input:    text = "one<stop>two<stop>three"
Input:    stopWords = ["<stop>"]
Expected: "one"
```

**Case 7**

```
Input:    text = "<stop>"
Input:    stopWords = ["<stop>"]
Expected: ""
```

**Case 8**

```
Input:    text = "This is a test<stop> message"
Input:    stopWords = ["<STOP>", "<END>"]
Expected: "This is a test<stop> message"
```
