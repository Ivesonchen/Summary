# Phone Number Word Matching

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688bc39c3867670cfb89417b/practice?questionId=688bc3a43867670cfb89417c |

## Problem

*(This question is a variation of the LeetCode question [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

On traditional mobile keypads, each digit maps to a small set of letters. For example, '2' → "abc", '3' → "def", …, '9' → "wxyz"; '0' → space; '1' → no letters. You are given:

* A list of lowercase English words, `knownWords`.
* A digit string, `phoneNumber`, containing characters '0' - '9'.

A word **matches** if you can translate **every digit** of `phoneNumber` into one of its letters in order, so that the mapped letters spell the word exactly, with no extra or missing digits. Return all matching words from `knownWords` in any order.

<img src="https://res.cloudinary.com/algro/image/upload/v1755022881/production/post/688bc39c3867670cfb89417b/sjxznrjjsc7vpsyzbzhx.png" alt="" height="200" width="200" />

**Constraints:**

* `$$1$$` ≤ `knownWords.length` ≤ `$$10^5$$`
* Each `knownWords[i]` consists of lowercase English letters and spaces.
* `phoneNumber` consists of digits '0' - '9'.

**Example 1:**

> **Input:** knownWords = \["aa", "ab", "ba", "qq", "hello", "b"], phoneNumber = "1221"
> **Output:** \["aa", "ab", "ba"]
> **Explanation:** The number 1221 becomes 22 after removing both '1's. Digit '2' maps to a, b, or c, so the only two-letter words composed of those letters are aa, ab, and ba.

**Example 2:**

> **Input:** knownWords = \["aa", "ab", "ba", "qq", "hello", "b"], phoneNumber = "22"
> **Output:** \["aa", "ab", "ba"]

**Example 3:**

> **Input:** knownWords = \["a b","abc","a c","ab "], phoneNumber = "202"
> **Output:** ["a b","a c"]

## Signature

```java
public List<String> t9WordMatching(String[] knownWords, String phoneNumber)
```

## Test cases

**Case 1**

```
Input:    knownWords = ["aa", "ab", "ba", "qq", "hello", "b"]
Input:    phoneNumber = "1221"
Expected: ["aa", "ab", "ba"]
```

**Case 2**

```
Input:    knownWords = ["aa", "ab", "ba", "qq", "hello", "b"]
Input:    phoneNumber = "22"
Expected: ["aa", "ab", "ba"]
```

**Case 3**

```
Input:    knownWords = ["a b", "abc", "a c", "ab "]
Input:    phoneNumber = "202"
Expected: ["a b", "a c"]
```

**Case 4**

```
Input:    knownWords = ["a", "b", "c", "d", "e", "f"]
Input:    phoneNumber = "2"
Expected: ["a", "b", "c"]
```

**Case 5**

```
Input:    knownWords = ["hello", "world", "help", "hell", "jello"]
Input:    phoneNumber = "143556"
Expected: ["hello"]
```

**Case 6**

```
Input:    knownWords = ["xyz", "tuv", "def"]
Input:    phoneNumber = "222"
Expected: []
```

**Case 7**

```
Input:    knownWords = []
Input:    phoneNumber = "23"
Expected: []
```

**Case 8**

```
Input:    knownWords = ["hello", "jello", "mello", "bello"]
Input:    phoneNumber = "153556"
Expected: ["jello"]
```
