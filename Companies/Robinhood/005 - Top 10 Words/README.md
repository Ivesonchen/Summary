# Top 10 Words

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | DESIGN, HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/68ae903cc8631a6568126dd8/practice?questionId=68bad7afb5314dcd938cb9fe |

## Problem

Given a paragraph of text `s`, identify and extract all valid words, normalize them, and return the **10 most frequent words** (case-insensitive) along with their occurrence counts.

A *word* is defined as the longest possible sequence of consecutive English letters (`'A'` - `'Z'` or `'a'` - `'z'`). Treat all non-letter characters as delimiters and ignore them.

Return up to 10 word-frequency pairs, each as a string represented `[word, frequency]`.
Results should be ordered by **descending frequency**. For words with the same frequency, order them in **ascending lexicographical order**. If there are fewer than 10 unique words, return all available pairs.

**Constraints:**
- The input string `s` can contain any printable ASCII characters.
- Words are case-insensitive for counting purposes.
- Empty strings should return an empty result.
- 0 ≤ `s.length` ≤ `$$10^{\text{5}}$$`

**Example 1:**
> **Input:** s = "The quick brown fox jumps over the lazy dog. The dog was really lazy."
> **Output:** [["the", "3"], ["dog", "2"], ["lazy", "2"], ["brown", "1"], ["fox", "1"], ["jumps", "1"], ["over", "1"], ["quick", "1"], ["really", "1"], ["was", "1"]]
> **Explanation:** The word "the" appears 3 times (case-insensitive), making it the most frequent. Both "dog" and "lazy" appear 2 times each, but "dog" comes before "lazy" alphabetically, so it appears first in the output. All remaining words appear once and are ordered alphabetically among words with the same frequency.

**Example 2:**
> **Input:** s = "Hello, world! This is a test. Hello123 world456 test789."
> **Output:** [["hello", "2"], ["test", "2"], ["world", "2"], ["a", "1"], ["is", "1"], ["this", "1"]]

**Example 3:**
> **Input:** s = ""
> **Output:** []

## Signature

```java
public List<List<String>> top10FrequentWords(String s)
```

## Test cases

**Case 1**

```
Input:    s = "The quick brown fox jumps over the lazy dog. The dog was really lazy."
Expected: [["the", "3"], ["dog", "2"], ["lazy", "2"], ["brown", "1"], ["fox", "1"], ["jumps", "1"], ["over", "1"], ["quick", "1"], ["really", "1"], ["was", "1"]]
```

**Case 2**

```
Input:    s = "Hello, world! This is a test. Hello123 world456 test789."
Expected: [["hello", "2"], ["test", "2"], ["world", "2"], ["a", "1"], ["is", "1"], ["this", "1"]]
```

**Case 3**

```
Input:    s = ""
Expected: []
```

**Case 4**

```
Input:    s = "!@#$%^&*()123456"
Expected: []
```

**Case 5**

```
Input:    s = "a b c d e f g h i j k l m n o p q r s t u v w x y z"
Expected: [["a", "1"], ["b", "1"], ["c", "1"], ["d", "1"], ["e", "1"], ["f", "1"], ["g", "1"], ["h", "1"], ["i", "1"], ["j", "1"]]
```

**Case 6**

```
Input:    s = "zebra apple zebra apple banana cherry"
Expected: [["apple", "2"], ["zebra", "2"], ["banana", "1"], ["cherry", "1"]]
```

**Case 7**

```
Input:    s = "word word word word word"
Expected: [["word", "5"]]
```
