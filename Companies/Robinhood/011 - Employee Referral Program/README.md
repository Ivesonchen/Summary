# Employee Referral Program

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | GRAPH, DEPTH_FIRST_SEARCH, HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67da3d822857a70e1201339c/practice?questionId=67dcb3b799f4f89b276f186c |

## Problem

Implement a referral leaderboard generator for a referral program. In this program, when a user refers a new user, they automatically become responsible for all users in the subsequent referral chain. Given two arrays—`referrers` representing the referrers (in the order they referred) and `referrals` representing the corresponding new users, build a leaderboard that lists the **top three** referrers along with their cumulative referral counts. A user's referral count includes all direct and indirect referrals down their chain.

- **Referral Rules:**
  - A user can only be referred once.
  - Once a user joins the platform, they cannot be referred by someone else.

- **Leaderboard Rules:**
  - Only users with at least one referral appear.
  - Display at most three users.
  - The leaderboard is sorted by descending referral count; ties are broken alphabetically by username.

**Constraints**
- You can assume all referral records are valid and strictly follow the rules, and no cycle exists.

**Example 1:**
> **Input:** referrers = ["A", "A", "B", "C"], referrals = ["B", "C", "D", "E"]
> **Output:** ["A 4", "B 1", "C 1"]
> **Explanation:** The referral chain is: "A" refers "B" and "C", "B" refers "D", and "C" refers "E".  
> - User "A": Directly referred "B" and "C", and indirectly referred "D" (through "B") and "E" (through "C"). Totally 4 referrals.  
> - User "B": Directly referred "D", totaling 1 referral.  
> - User "C": Directly referred "E", totaling 1 referral.  
> - User "D" and "E": No successful referral, ignored.

**Example 2:**
> **Input:** referrers = ["A", "A", "B", "A", "C", "B", "D"], referrals = ["B", "C", "D", "E", "F", "G", "H"]
> **Output:** ["A 7", "B 3", "C 1"]
> **Explanation:** D is excluded because we only output the top 3 referrers sorted by the total referral counts and their names.

**Example 3:**
> **Input:** referrers = ["A", "D", "B", "C"], referrals = ["B", "E", "C", "D"]
> **Output:** ["A 4", "B 3", "C 2"]

## Signature

```java
public List<String> empRefProgram(List<String> referrers, List<String> referrals)
```

## Test cases

**Case 1**

```
Input:    referrers = ["A", "A", "B", "C"]
Input:    referrals = ["B", "C", "D", "E"]
Expected: ["A 4", "B 1", "C 1"]
```

**Case 2**

```
Input:    referrers = ["A", "A", "B", "A", "C", "B", "D"]
Input:    referrals = ["B", "C", "D", "E", "F", "G", "H"]
Expected: ["A 7", "B 3", "C 1"]
```

**Case 3**

```
Input:    referrers = ["A", "D", "B", "C"]
Input:    referrals = ["B", "E", "C", "D"]
Expected: ["A 4", "B 3", "C 2"]
```

**Case 4**

```
Input:    referrers = ["A", "B", "A", "C", "D", "C", "B", "E", "E"]
Input:    referrals = ["B", "C", "D", "E", "F", "G", "H", "I", "J"]
Expected: ["A 9", "B 6", "C 4"]
```
