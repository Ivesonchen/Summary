# Substring Wrapper

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67882765e20f8f324213c29f/practice?questionId=67882811e20f8f324213c2a0 |

## Problem

Given a string `s` consisting of multiple words separated by spaces, and a list of strings `elements`, identify the first substring in each word of `s` that matches any string in `elements`. Once a match is found, wrap the substring in square brackets "[ ]". 

**Note:**
- The matching is case-sensitive.
- If a word contains multiple potential matches, only the first match (based on the order in `elements`) should be wrapped.
- If no substrings from `elements` are found in a word, the word remains unchanged.

**Constraints:**
- 1 <= `s.length` <= `$$10^4$$`
- `s` consists of uppercase and lowercase English letters and spaces.
- 1 <= `elements.length` <= `$$10^3$$`
- 1 <= `elements[i].length` <= `$$10^3$$`
- `elements[i]` consists of uppercase and lowercase English letters.

**Example 1:**
> **Input:** s = "Uber Eat", elements = ["be", "a"]
> **Output:** "U[be]r E[a]t"
> **Explanation:** 
> - In "Uber", the substring "be" is found starting at index 1. It is wrapped to become "U[be]r".
> - In "Eat", the substring "a" is found starting at index 1. It is wrapped to become "E[a]t".

**Example 2:**
> **Input:** s = "Basketball", elements = ["Basket","ball","a"]
> **Output:** "[Basket]ball"
> **Explanation:** Since the only word "Basketball" matches the substring "Basket" at index 0, "ball" and "a" won't wrap the same word again.

**Example 3:**
> **Input:** s = "Hello World", elements = ["Hi", "Earth"]
**Output:** "Hello World"

## Signature

```java
public String wrapSubstrings(String s, List<String> elements)
```

## Test cases

**Case 1**

```
Input:    s = "Uber Eat"
Input:    elements = ["be", "a"]
Expected: "U[be]r E[a]t"
```

**Case 2**

```
Input:    s = "Basketball"
Input:    elements = ["Basket", "ball", "a"]
Expected: "[Basket]ball"
```

**Case 3**

```
Input:    s = "Hello World"
Input:    elements = ["Hi", "Earth"]
Expected: "Hello World"
```

**Case 4**

```
Input:    s = "Programming Challenge"
Input:    elements = ["Pro", "Gram"]
Expected: "[Pro]gramming Challenge"
```

**Case 5**

```
Input:    s = "Apple apricot"
Input:    elements = ["ap", "Ap"]
Expected: "[Ap]ple [ap]ricot"
```

**Case 6**

```
Input:    s = "test testing tested"
Input:    elements = ["test"]
Expected: "[test] [test]ing [test]ed"
```
