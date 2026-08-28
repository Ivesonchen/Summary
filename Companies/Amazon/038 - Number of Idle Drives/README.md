# Number of Idle Drives

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67887ddb402dc47b67a14947/practice?questionId=67888093402dc47b67a14948 |

## Problem

A company uses robots called "Drives" to deliver products in warehouses. The warehouse is represented as a Cartesian plane, and each robot is located at an integer coordinate `(x, y)`. A robot is considered "idle" if it has another robot directly above, below, to the left, and to the right of it. No two robots share the same position.

Given the coordinates of `n` robots, determine the number of idle robots.

**Constraints:**
- 1 ≤ n ≤ `$$10^4$$`
- `$$-10^4$$` ≤ `coordinates[i][0]`, `coordinates[i][1] ` ≤ `$$10^4$$`

**Example 1:**
> **Input:** coordinates = [[0, -1], [0, 0], [0, 1], [0, 2], [0, -2], [1, 0], [1, 1], [1, -1], [2, 0], [-1, 1],  [-1, -1], [-2, 0], [-1, 0]]
>**Output:** 5 
>**Explanation:** The robots at locations (0, 0), (1, 0), (-1, -0), (0, 1), and (0, -1) are idle as they are surrounded by robots on all 4 sides.
> <img src="https://res.cloudinary.com/algro/image/upload/v1739639570/preprod/post/67887ddb402dc47b67a14947/ircazs11itzu3jg5jzms.png" alt="" height="300" width="300" />

**Example 2:**
> **Input:** coordinates = [[1, 1], [1, 2], [1, 3], [2, 1], [2, 2], [2, 3], [2, 5], [3, 1], [3, 2], [3, 3]]
**Output:** 2 

**Example 3:**
> **Input:** coordinates  = [[0, 0], [1, 0], [2. 0]]
> **Output:** 0

## Signature

```java
public int numberOfIdleDrives(int[][] coordinates)
```

## Test cases

**Case 1**

```
Input:    coordinates = [[0, -1], [0, 0], [0, 1], [0, 2], [0, -2], [1, 0], [1, 1], [1, -1], [2, 0], [-1, 1], [-1, -1], [-2, 0], [-1, 0]]
Expected: 5
```

**Case 2**

```
Input:    coordinates = [[1, 1], [1, 2], [1, 3], [2, 1], [2, 2], [2, 3], [2, 5], [3, 1], [3, 2], [3, 3]]
Expected: 2
```

**Case 3**

```
Input:    coordinates = [[0, 0], [1, 0], [2, 0]]
Expected: 0
```
