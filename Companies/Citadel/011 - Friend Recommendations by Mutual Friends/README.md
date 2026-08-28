# Friend Recommendations by Mutual Friends

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f56256577eec16d6b9c928/practice?questionId=68fd2f6247bea664c0bba309 |

## Problem

In a social network, you are tasked with building a friend recommendation system. Given the number of users `n`, and a list of existing friendship pairs `friendships`, your goal is to recommend **one new friend** for each user.

For each user `i` (indexed from `0` to `n - 1`), you need to  find the best-recommended friend based on the following rules, in order of priority:

1.  A user **cannot** be recommended to someone they are already friends with.
2.  The best recommendation is the user who shares the **maximum** number of mutual friends.
3.  If there is a tie (multiple users share the same maximum number of mutual friends), recommend the user with the **smallest** index.
4.  If a user has no valid recommendations (for example, they are friends with everyone, or no non-friends share any mutual friends), their recommendation should be `-1`.

Return an array of length `n`, where the element at index `i` is the recommended friend for user `i`.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>5</sup>
- 0 ≤ `m` ≤ 10<sup>5</sup>, where `m` is the number of friendships.
- Each user has a maximum of 15 friends.

**Example 1:**
> **Input:** n = 5, friendships = [[0, 1], [0, 2], [1, 3], [2, 3], [3, 4]]
> **Output:** [3, 2, 1, 0, 1]
> **Explanation:** The friendship system can be viewed as:
> <img src="https://res.cloudinary.com/algro/image/upload/v1766334120/production/post/68f56256577eec16d6b9c928/zcdt01lrubi4ldkfygez.png" alt="" height="200" width="340" />
> 
>  The recommendations for each user are shown below:
> | User | Max Common Friends With | Recommendation |
> |------|--------------------------|----------------|
> | 0    | 3 (1, 2)                 | 3              |
> | 1    | 2 (0, 3)                 | 2              |
> | 2    | 1 (0, 3)                 | 1              |
> | 3    | 0 (1, 2)                 | 0              |
> | 4    | 2 (3), 1 (3)             | 1 (minimum index) |
> 
> Therefore, the final recommendation list is [3, 2, 1, 0, 1].

**Example 2:**
> **Input:** n = 3, friendships = [[0, 1], [1, 2], [2, 0]]
> **Output:** [-1, -1, -1]

**Example 3:**
> **Input:** n = 4, friendships = []
> **Output:** [-1, -1, -1, -1]

## Signature

```java
public List<Integer> recommendFriends(int n, List<List<Integer>> friendships)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    friendships = [[0, 1], [0, 2], [1, 3], [2, 3], [3, 4]]
Expected: [3, 2, 1, 0, 1]
```

**Case 2**

```
Input:    n = 3
Input:    friendships = [[0, 1], [1, 2], [2, 0]]
Expected: [-1, -1, -1]
```

**Case 3**

```
Input:    n = 4
Input:    friendships = []
Expected: [-1, -1, -1, -1]
```

**Case 4**

```
Input:    n = 4
Input:    friendships = [[0, 1], [1, 2], [2, 3]]
Expected: [2, 3, 0, 1]
```

**Case 5**

```
Input:    n = 6
Input:    friendships = [[0, 1], [0, 2], [0, 3], [1, 4], [2, 4], [3, 4], [4, 5]]
Expected: [4, 2, 1, 1, 0, 1]
```

**Case 6**

```
Input:    n = 1
Input:    friendships = []
Expected: [-1]
```

**Case 7**

```
Input:    n = 6
Input:    friendships = [[0, 1], [1, 2], [3, 4], [4, 5]]
Expected: [2, -1, 0, 5, -1, 3]
```

**Case 8**

```
Input:    n = 5
Input:    friendships = [[0, 1], [0, 2], [0, 3], [0, 4]]
Expected: [-1, 2, 1, 1, 1]
```
