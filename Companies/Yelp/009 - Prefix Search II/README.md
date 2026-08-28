# Prefix Search II

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67f8221d1d70a71460925c52/practice?questionId=67f8222b1d70a71460925c53 |

## Problem

*(This question is a variation of the LeetCode question [1268. Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of business names `bizNames` and a series of prefix queries, implement an efficient search that returns all business names where **at least one individual** word starts with the given prefix. The match is case-insensitive. For each business name, if the prefix occurs in multiple words, only the **first (leftmost) occurrence** is considered for sorting. 

The result list should be sorted in ascending order by the index of the first occurrence of the prefix within each business name. If multiple names share the same prefix index, their relative order can be arbitrary.

Implement the `QuerySystem` class:
- `QuerySystem(String[] bizNames)` 
  Initializes the search system with an array of business names.  
- `List<String> query(String prefix)` Returns a list of business names whose words start with the given `prefix` (case-insensitive).  The results should be sorted based on the earliest position of the prefix in each name.

Assume there is a limited set of business names and a high volume of prefix-based queries. Your solution should be optimized for efficient search performance.

**Constraints:**
- Words in the business name are only separated by spaces.

**Example:**
> **Input:**
> ["QuerySystem", "query", "query", "query", "query", "query"]
> [["Alpha Beta", "Beta Alpha", "Gamma Delta", "AlphaGo", "Deep Mind"], ["Al"], ["Be"], ["Ga"], ["dE"], ["xyz"]]
> **Output:**
> [null, ["Alpha Beta", "AlphaGo", "Beta Alpha"], ["Beta Alpha", "Alpha Beta"], ["Gamma Delta"], ["Deep Mind", "Gamma Delta"], []]
> **Explanation:**  
> - `QuerySystem system = new QuerySystem(bizNames);`
> - `system.query("Al");` // Returns ["Alpha Beta", "AlphaGo", "Beta Alpha"]. Because "Alpha Beta" and "AlphaGo" match the prefix "Al" at index 0, while "Beta Alpha" matches at index 6. ["AlphaGo", "Alpha Beta", "Beta Alpha"] is also considered correct. 
> - `system.query("Be");` // Returns ["Beta Alpha", "Alpha Beta"]. 
> - `system.query("Ga");` // Returns ["Gamma Delta"]. 
> - `system.query("dE");` // Returns ["Deep Mind", "Gamma Delta"].
> - `system.query("xyz");` // Returns [].

## Signature

```java
public List<String> query(String prefix)
```

## Test cases

**Case 1**

```
# QuerySystem
Input:    arg0 = ["Alpha Beta", "Beta Alpha", "Gamma Delta", "AlphaGo", "Deep Mind"]
Expected: null
# query
Input:    prefix = "Al"
Expected: [["Alpha Beta", "AlphaGo", "Beta Alpha"], ["AlphaGo", "Alpha Beta", "Beta Alpha"]]
# query
Input:    prefix = "Be"
Expected: [["Beta Alpha", "Alpha Beta"]]
# query
Input:    prefix = "Ga"
Expected: [["Gamma Delta"]]
# query
Input:    prefix = "dE"
Expected: [["Deep Mind", "Gamma Delta"]]
# query
Input:    prefix = "xyz"
Expected: [[]]
```

**Case 2**

```
# QuerySystem
Input:    arg0 = ["Bobs Burgers", "Burger King", "McDonald's", "Five Guys", "Super Duper Burgers", "Wahlburgers"]
Expected: null
# query
Input:    prefix = "Bur"
Expected: [["Burger King", "Bobs Burgers", "Super Duper Burgers"]]
# query
Input:    prefix = "Wa"
Expected: [["Wahlburgers"]]
# query
Input:    prefix = "Du"
Expected: [["Super Duper Burgers"]]
```

**Case 3**

```
# QuerySystem
Input:    arg0 = ["Quick Quack", "Quickly Done", "The Quick Brown Fox"]
Expected: null
# query
Input:    prefix = "Qui"
Expected: [["Quick Quack", "Quickly Done", "The Quick Brown Fox"], ["Quickly Done", "Quick Quack", "The Quick Brown Fox"]]
# query
Input:    prefix = "Qua"
Expected: [["Quick Quack"]]
# query
Input:    prefix = "Bro"
Expected: [["The Quick Brown Fox"]]
```

**Case 4**

```
# QuerySystem
Input:    arg0 = ["One Two", "Three Four"]
Expected: null
# query
Input:    prefix = "Z"
Expected: [[]]
# query
Input:    prefix = "on"
Expected: [["One Two"]]
# query
Input:    prefix = "Th"
Expected: [["Three Four"]]
# query
Input:    prefix = "Fourr"
Expected: [[]]
```

**Case 5**

```
# QuerySystem
Input:    arg0 = ["Test Tester Testing", "Exam Test"]
Expected: null
# query
Input:    prefix = "Test"
Expected: [["Test Tester Testing", "Exam Test"]]
# query
Input:    prefix = "Tes"
Expected: [["Test Tester Testing", "Exam Test"]]
# query
Input:    prefix = "Teste"
Expected: [["Test Tester Testing"]]
# query
Input:    prefix = "Ex"
Expected: [["Exam Test"]]
```
