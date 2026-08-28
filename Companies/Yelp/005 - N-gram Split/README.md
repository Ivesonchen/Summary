# N-gram Split

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fad653ba41b3368f4e5869/practice?questionId=67fad958ba41b3368f4e586c |

## Problem

Given an input text consisting of words separated by spaces, along with a dictionary of valid [bigram](https://en.wikipedia.org/wiki/Bigram) (each represented as two space-separated words), your task is to segment the string so that any two consecutive words forming a valid bigram are grouped together. All other words should remain as individual tokens, and your segmentation should follow these rules:
- Maintain the original relative order of the splitter words as they appear in the input.
- Merge any two consecutive words into a single token if they appear as a valid bigram in the dictionary.  
- In cases where multiple bigram matches could overlap, always prioritize the **leftmost** valid match and skip over any overlapping words.

**Constraints:**
- The input text is a non-empty string and contains words separated by spaces.
- Each word consists only of lowercase letters.

**Example 1:**  
> **Input:** text = "best iced coffee in new york", dictionary = ["iced coffee", "new york"]
> **Output:** ["best", "iced coffee", "in", "new york"]
> **Explanation:** Starting from the beginning, "best" is taken as is. Then the next two words "iced coffee" form a valid bigram from the dictionary, so they are merged. Next, "in" does not pair with "new" to form any bigram, so it remains separate, and finally, "new york" is a valid bigram.

**Example 2:**  
> **Input:** text = "this is a test string", dictionary = ["not matched", "still no"]
> **Output:** ["this", "is", "a", "test", "string"]

**Example 3:**  
> **Input:** text = "a b c d e", dictionary = ["a b", "b c", "c d", "d e"]
> **Output:** ["a b", "c d", "e"]

## Signature

```java
public List<String> splitByBigram(String text, List<String> dictionary)
```

## Test cases

**Case 1**

```
Input:    text = "best iced coffee in new york"
Input:    dictionary = ["iced coffee", "new york"]
Expected: ["best", "iced coffee", "in", "new york"]
```

**Case 2**

```
Input:    text = "this is a test string"
Input:    dictionary = ["not matched", "still no"]
Expected: ["this", "is", "a", "test", "string"]
```

**Case 3**

```
Input:    text = "a b c d e"
Input:    dictionary = ["a b", "b c", "c d", "d e"]
Expected: ["a b", "c d", "e"]
```

**Case 4**

```
Input:    text = "red apple green tree blue sky"
Input:    dictionary = ["red apple", "green tree", "blue sky"]
Expected: ["red apple", "green tree", "blue sky"]
```

**Case 5**

```
Input:    text = "go go power rangers go go"
Input:    dictionary = ["go go", "power rangers"]
Expected: ["go go", "power rangers", "go go"]
```
