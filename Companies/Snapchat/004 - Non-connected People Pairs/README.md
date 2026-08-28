# Non-connected People Pairs

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/692d2a411abcca80b11223be/practice?questionId=692d2a491abcca80b11223bf |

## Problem

In a social network with `n` people labeled from `0` to `n − 1`, friendships are **mutual** and can be direct or connected through others. Friendships are given as a list `connections`, where each element `[a, b]` means person `a` is friends with person `b`.

Two people are considered to be in the same **friend group** if there is a sequence of direct friendships connecting them (that is, they belong to the same connected component).

Your task is to determine the number of unordered pairs of people who are **not** friends with each other, either directly or indirectly through other friends. You should count all distinct pairs `(i, j)` where `0 ≤ i < j < n` and persons `i` and `j` are **not** in the same friend group.

**Constraints:**
- 1 ≤ `n` ≤ 10⁵
- 0 ≤ `connections.length` ≤ 10⁵
- Each element in `connections` is a pair of different integers in the range `[0, n − 1]`
- All friendship pairs in `connections` are unique.
- No person is friends with themselves.

**Example 1:**  
> **Input:** n = 5, connections = [[0, 1], [1, 2]]
> **Output:** 7
> **Explanation:** The network forms three friend groups: [0, 1, 2], [3], and [4]. There are 10 total unordered pairs, and 3 pairs within the group [0, 1, 2]. The remaining 7 pairs are not friends.

**Example 2:**  
> **Input:** n = 3, connections = [[0, 1], [1, 2]]
> **Output:** 0

**Example 3:**  
> **Input:** n = 4, connections = []
> **Output:** 6

## Signature

```java
public int countPairs(int n, int[][] connections)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    connections = [[0, 1], [1, 2]]
Expected: 7
```

**Case 2**

```
Input:    n = 3
Input:    connections = [[0, 1], [1, 2]]
Expected: 0
```

**Case 3**

```
Input:    n = 4
Input:    connections = []
Expected: 6
```

**Case 4**

```
Input:    n = 7
Input:    connections = [[0, 1], [2, 3], [4, 5]]
Expected: 18
```

**Case 5**

```
Input:    n = 10
Input:    connections = [[0, 1], [1, 2], [3, 4], [5, 6], [6, 7], [7, 8]]
Expected: 35
```

**Case 6**

```
Input:    n = 1
Input:    connections = []
Expected: 0
```

**Case 7**

```
Input:    n = 2
Input:    connections = []
Expected: 1
```

**Case 8**

```
Input:    n = 100
Input:    connections = [[0, 1], [1, 2], [2, 3], [3, 4]]
Expected: 4940
```
