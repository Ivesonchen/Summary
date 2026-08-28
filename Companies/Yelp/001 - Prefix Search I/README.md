# Prefix Search I

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67f56cb283ba2e5f057e6df8/practice?questionId=67f5703f83ba2e5f057e6dfb |

## Problem

Given an array of business names `bizNames`, implement a function that returns the top `k` names containing a given prefix. The prefix should match any word in a business name (case-insensitively). Names are ranked first by the word's position where the prefix first appears, and then alphabetically if there's a tie.

**Constraints:**
- Each business name is a non-empty string consisting of words separated by a space.
- The prefix is a non-empty string and the prefix matching is case-insensitive.
- `k` is a positive integer.

**Example 1:**
> **Input:** bizNames = ["Bobs Burgers", "Burger King", "McDonald's", "Five Guys", "Super Duper Burgers", "Wahlburgers"], prefix = "Bur", k = 2
> **Output:** ["Burger King", "Bobs Burgers"]
> **Explanation:** 
> - For "Burger King", splitting yields ["Burger", "King"], and the prefix "Bur" matches "Burger" at index 0. 
> - For "Bobs Burgers", splitting yields ["Bobs", "Burgers"], where "Burgers" (at index 1) is the first match. 
> - Sorted by the occurrence index, the top 2 names are ["Burger King", "Bobs Burgers"].

**Example 2:**
> **Input:** bizNames = ["Apple Store", "Google", "Microsoft"], prefix = "Z", k = 2
> **Output:** []  

**Example 3:**
> **Input:** bizNames = ["Alpha Beta", "Alpha Gamma", "Beta Alpha", "AlphaGo"], prefix = "alpha", k = 2
> **Output:** ["Alpha Beta", "Alpha Gamma"]

## Signature

```java
public List<String> topKNames(String[] bizNames, String prefix, int k)
```

## Test cases

**Case 1**

```
Input:    bizNames = ["Bobs Burgers", "Burger King", "McDonald's", "Five Guys", "Super Duper Burgers", "Wahlburgers"]
Input:    prefix = "Bur"
Input:    k = 2
Expected: ["Burger King", "Bobs Burgers"]
```

**Case 2**

```
Input:    bizNames = ["Apple Store", "Google", "Microsoft"]
Input:    prefix = "Z"
Input:    k = 2
Expected: []
```

**Case 3**

```
Input:    bizNames = ["Alpha Beta", "Alpha Gamma", "Beta Alpha", "AlphaGo"]
Input:    prefix = "alpha"
Input:    k = 2
Expected: ["Alpha Beta", "Alpha Gamma"]
```

**Case 4**

```
Input:    bizNames = ["Hello World", "World Hello", "Hi There"]
Input:    prefix = "Hello"
Input:    k = 2
Expected: ["Hello World", "World Hello"]
```

**Case 5**

```
Input:    bizNames = ["A B", "B A", "C D"]
Input:    prefix = "B"
Input:    k = 5
Expected: ["B A", "A B"]
```
