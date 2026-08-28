# Highest Scoring Movie Group

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68f5af2ca269f53ea0eff89f/practice?questionId=68f5af31a269f53ea0eff8a0 |

## Problem

You are building a movie recommendation system. Given a **source movie** that a user has liked, you are provided with:
- An array of similarity scores, where `similarityScores[i]` is the similarity between the source movie and target movie `i`.
- A list of groups, where each group is a list of target movie IDs.
- An integer `k`, representing the number of top movies to consider within each group.

Your task is to rank the groups based on their scores. The score of a group is calculated by selecting the top `k` highest similarity scores among the movies in the group and summing them. If a group contains fewer than `k` movies, use **all** its available scores.

Return the index of the group with the **highest** score. If there are multiple groups with the same highest score, return the smallest index.

**Constraints:**

* 1 ≤ `similarityScores.length` ≤ `$$10^5$$`
* 1 ≤ `groups.length` ≤ `$$10^4$$`
* 0 ≤ `similarityScores[i]` ≤ 1

**Example 1:**

> **Input:** similarityScores = [0.3, 0.2, 0.1, 0.4, 0.5], groups = [[1, 2, 4], [0, 3]], k = 2
> **Output:** 0
> **Explanation:** 
> - Group 0 has scores [0.2, 0.1, 0.5], top 2 are [0.5, 0.2], sum is 0.7
>  - Group 1 has scores [0.3, 0.4], top 2 are [0.4, 0.3], sum is 0.7
>
>  Both tie, but the smallest index is 0.

**Example 2:**

> **Input:** similarityScores = [0.1, 0.7, 0.8, 0.6], groups = [[1, 2], [0, 3]], k = 1
> **Output:** 0

**Example 3:**

> **Input:** similarityScores = [0.1, 0.3, 0.2, 0.9, 0.8], groups = [[0, 1, 2], [3, 4]], k = 2
> **Output:** 1

## Signature

```java
public int bestGroupIndex(double[] similarityScores, List<List<Integer>> groups, int k)
```

## Test cases

**Case 1**

```
Input:    similarityScores = [0.3, 0.2, 0.1, 0.4, 0.5]
Input:    groups = [[1, 2, 4], [0, 3]]
Input:    k = 2
Expected: 0
```

**Case 2**

```
Input:    similarityScores = [0.1, 0.7, 0.8, 0.6]
Input:    groups = [[1, 2], [0, 3]]
Input:    k = 1
Expected: 0
```

**Case 3**

```
Input:    similarityScores = [0.1, 0.3, 0.2, 0.9, 0.8]
Input:    groups = [[0, 1, 2], [3, 4]]
Input:    k = 2
Expected: 1
```

**Case 4**

```
Input:    similarityScores = [0.1, 0.2, 0.3]
Input:    groups = [[2]]
Input:    k = 1
Expected: 0
```

**Case 5**

```
Input:    similarityScores = [0.5, 0.5, 0.1, 0.1]
Input:    groups = [[0, 2], [1, 3]]
Input:    k = 1
Expected: 0
```

**Case 6**

```
Input:    similarityScores = [0.8, 0.8, 0.7, 0.6, 0.5]
Input:    groups = [[0, 2, 4], [1, 3, 4]]
Input:    k = 2
Expected: 0
```

**Case 7**

```
Input:    similarityScores = [0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9]
Input:    groups = [[0, 1, 2, 3], [4, 5, 6, 7], [0, 4, 8, 1, 5]]
Input:    k = 3
Expected: 1
```

**Case 8**

```
Input:    similarityScores = [0.15, 0.25, 0.35, 0.45, 0.55, 0.65, 0.75, 0.85]
Input:    groups = [[0, 1, 2, 3], [4, 5, 6, 7], [0, 2, 4, 6, 7]]
Input:    k = 4
Expected: 1
```

**Case 9**

```
Input:    similarityScores = [0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35, 0.4, 0.45, 0.5, 0.55, 0.6]
Input:    groups = [[0, 1, 2, 3, 4, 5, 6], [5, 6, 7, 8, 9, 10, 11], [0, 2, 4, 6, 8, 10]]
Input:    k = 7
Expected: 1
```

**Case 10**

```
Input:    similarityScores = [0.333, 0.334, 0.335, 0.666, 0.667, 0.668, 0.999, 1]
Input:    groups = [[0, 1, 2], [3, 4, 5], [6, 7]]
Input:    k = 3
Expected: 1
```
