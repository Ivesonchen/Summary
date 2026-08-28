# Check Password Similarity

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67ccfab13363b83a81fc999e/practice?questionId=67cd24763363b83a81fc99af |

## Problem

A company wants to ensure that a user's new password is not too similar to their old password. Two passwords are considered **similar** if the old password is a **subsequence** of the new password after applying certain transformations: Change any number of characters in the new password to its **next cyclic character** (e.g., 'a' → 'b', 'b' → 'c' and 'z' → 'a').

Given two lists of password pairs, determine for each pair whether the new password can be transformed so that the old password becomes its subsequence. Return `"YES"` if it is possible or `"NO"` if it is not.

> A **subsequence** is a sequence that can be derived by deleting zero or more elements from the original string without changing the order of the remaining elements.

**Constraints:**
- Each password consists of lowercase English letters only.
- The length of the new password and the old password can vary.

**Example 1:**
> **Input:** newPasswords = ["baacbab", "accdb", "baacba"], oldPasswords = ["abdbc", "ach", "abb"]
> **Output:** ["YES", "NO", "YES"]
> **Explanation:**
> - To transform "baacbab" so that "abbdc" becomes a subsequence, the following operations can be applied:
>   - Change "ac" to "bd" at index 2 and index 3 ⇒ "ba**bd**bab"
>   - Change "b" to "c" at the last index ⇒ "babdba**c**"
>   - Since "abdbc" is now a subsequence of "b**abdb**a**c**", the result is "YES" for the first pair.
> 
> - For the second pair, there is no valid transformation that makes the old password a subsequence of the new password.
> 
> - For the last pair, starting from the new password "baacba", change the "a" at index 2 to "b" ⇒ "ba**b**cba". Then the old password "abb" is a subsequence of "b**ab**c**b**a".

**Example 2:**
> **Input:** newPasswords = ["aaccbbe", "aab"], oldPasswords = ["bdbf", "aee"]
> **Output:** ["YES", "NO"]

**Example 3:**
> **Input:** newPasswords = ["abcd", "bcd"], oldPasswords = ["bcde", "abc"]
> **Output:** ["YES", "NO"]

## Signature

```java
public List<String> checkSimilarity(List<String> newPasswords, List<String> oldPasswords)
```

## Test cases

**Case 1**

```
Input:    newPasswords = ["baacbab", "accdb", "baacba"]
Input:    oldPasswords = ["abdbc", "ach", "abb"]
Expected: ["YES", "NO", "YES"]
```

**Case 2**

```
Input:    newPasswords = ["aaccbbe", "aab"]
Input:    oldPasswords = ["bdbf", "aee"]
Expected: ["YES", "NO"]
```

**Case 3**

```
Input:    newPasswords = ["abcd", "bcd"]
Input:    oldPasswords = ["bcde", "abc"]
Expected: ["YES", "NO"]
```
