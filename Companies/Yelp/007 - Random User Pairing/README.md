# Random User Pairing

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | HARD |
| Topics | GREEDY, HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fa952bba41b3368f4e5850/practice?questionId=67fa9534ba41b3368f4e5851 |

## Problem

Given an array of users, implement a function that generates **random** pairings such that each possible pairing configuration is equally likely. The pairing should follow these rules:

- Each pair is formed by randomly selecting two distinct users until fewer than two users remain.
- The pairing process must be uniformly random, ensuring that every valid set of pairings has an equal probability of being chosen.
- If the total number of users is odd, one user will remain unmatched. 

**Example 1:**  
> **Input:** ["Mike", "Sarah", "David", "Emma", "Alex"]
> **Output:** [["Sarah", "Emma"], ["Mike", "Alex"]]
**Explanation:** One possible result is [["Sarah", "Emma"], ["Mike", "Alex"]], where "David" remains unpaired due to the odd number of users.

**Example 2:**  
> **Input:** ["Jason", "Sophia", "Ryan", "Olivia", "Chris", "Megan"] 
> **Output:** [["Jason", "Megan"], ["Ryan", "Chris"], ["Sophia", "Olivia"]]
