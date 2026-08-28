# Find Special Sequence Pairs

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67707582366afdc1233e4ff6/practice?questionId=67707837366afdc1233e4ff7 |

## Problem

Deep beneath the Antarctic ice, a secret research expedition has uncovered mysterious strands of ancient DNA. Unlike anything seen on Earth. To decipher their secrets, the team's top bioinformatics engineers are designing a high-stakes genome-matching tool. 

The team is developing a utility for genome sequencing algorithms. The utility identifies anagram patterns in pairs of DNA sequences. A pair of DNA sequences is considered **special** if they become anagrams after removing any number of occurrences of at most one character from each sequence.

Given `n` pairs of DNA sequences, determine for each pair whether it is special. Return a list of boolean values, where `true` indicates that the pair is special, and `false` otherwise.

> An **anagram** is a word or phrase formed by rearranging the letters of a different word or phrase, using all the original letters exactly once. For example, "cba" is an anagram of "abc", but "aabc" and "abd" are not anagrams.

**Constraints:**
- 1 <= *n* <= 10
- 1 `$$\leq$$`  length of strings in `dna` `$$\leq10^4$$`
- The strings in `dna` consist of lowercase English letters only.

**Example 1:**
> **Input:** dna = [["abcd", "abce"], ["xyz", "xxyyzz"], ["abc", "def"]]
> **Output:** [true, false, false]
> **Explanation:**  
> - **Pair 1:** ["abcd", "abce"]: Remove 'd' from the first string or 'e' from the second string. Resulting strings: "abc" & "abc".
> 
> | Substring Pair  | Removed Characters                | Resulting Strings | Are Anagrams? |
> | --------------- | --------------------------------- | ----------------- | ------------- |
> | "abcd" & "abce" | 'd' from first OR 'e' from second | "abc" & "abc"     | Yes           |
> - **Pair 2:** \["xyz", "xxyyzz"]: No matter which character you remove from either string, you cannot make the counts match to form anagrams (since "xxyyzz" has at least two of each character, while "xyz" has only one each).
> - **Pair 3:** \["abc", "def"]: There is no overlap in characters between the two strings. No single-character removal from either side will create matching sets.

**Example 2:**
> **Input:** dna = [["abc", "cba"], ["abcd", "abdcccc"], ["aabbcc", "baccab"]]
**Output:** [true, true, true]

**Example 3:**
> **Input:** dna = [["safddadfs", "famafmss"], ["safddadfs", "sljsje"]]
> **Output:** [true, false]

## Signature

```java
public boolean[] getSequence(String[][] dna)
```

## Test cases

**Case 1**

```
Input:    dna = [["abcd", "abce"], ["xyz", "xxyyzz"], ["abc", "def"]]
Expected: [true, false, false]
```

**Case 2**

```
Input:    dna = [["abc", "cba"], ["abcd", "abdcccc"], ["aabbcc", "baccab"]]
Expected: [true, true, true]
```

**Case 3**

```
Input:    dna = [["safddadfs", "famafmss"], ["sljffsajej", "sljsje"]]
Expected: [true, false]
```

**Case 4**

```
Input:    dna = [["ab", "aabb"], ["aab", "ba"]]
Expected: [false, true]
```
