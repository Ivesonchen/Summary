# Count Fully Covered User Clusters

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/689bf39c1126a03aace65e62/practice?questionId=689bf3a41126a03aace65e63 |

## Problem

A leading food delivery platform is analyzing its service coverage in a city grid. The city is represented by two binary `m × n` matrices of the same dimensions: `availability` and `users`.

-   `availability[i][j] = 1` indicates a delivery driver (a "dasher") is available at coordinate `(i, j)`.
-   `users[i][j] = 1` indicates a customer is located at coordinate `(i, j)`.

A **user cluster** is a group of one or more customers located in `1` cell that are connected **4-directionally** (up, down, left, or right). Customers in cells that are only connected diagonally are not considered part of the same cluster.

A user cluster is considered **fully covered** if, for every customer cell `(i, j)` within that cluster, there is also a dasher available at the same exact location.

Determine how many user clusters are **fully covered**.

**Constraints:**
-   1 ≤ `m`, `n` ≤ 50
-   `availability[i][j]` and `users[i][j]` are either 0 or 1.

**Example 1:**
> **Input:** availability = [[1, 0], [1, 1]], users = [[1, 0], [1, 1]]
> **Output:** 1
> **Explanation:** There is a single user cluster in the `users` matrix, and it consists of three cells: (0, 0), (1, 0), and (1, 1). Since every user in the cluster has a corresponding dasher, the cluster is fully covered.

**Example 2:**
> **Input:** availability = [[1, 0], [0, 1]], users = [[1, 0], [1, 1]]
> **Output:** 0

**Example 3:**
> **Input:** availability = [[1, 0, 1], [1, 0, 1], [0, 0, 1]], users = [[1, 0, 1], [1, 0, 1], [0, 0, 1]]
> **Output:** 2

## Signature

```java
public int countCoveredClusters(int[][] availability, int[][] users)
```

## Test cases

**Case 1**

```
Input:    availability = [[1, 0], [1, 1]]
Input:    users = [[1, 0], [1, 1]]
Expected: 1
```

**Case 2**

```
Input:    availability = [[1, 0], [0, 1]]
Input:    users = [[1, 0], [1, 1]]
Expected: 0
```

**Case 3**

```
Input:    availability = [[1, 0, 1], [1, 0, 1], [0, 0, 1]]
Input:    users = [[1, 0, 1], [1, 0, 1], [0, 0, 1]]
Expected: 2
```

**Case 4**

```
Input:    availability = [[1, 1, 0, 0, 1, 1], [1, 1, 0, 1, 1, 1], [0, 0, 0, 1, 0, 0], [1, 1, 1, 1, 1, 1]]
Input:    users = [[1, 1, 0, 0, 1, 1], [1, 1, 0, 1, 1, 1], [0, 0, 0, 0, 0, 0], [1, 1, 0, 1, 1, 1]]
Expected: 4
```

**Case 5**

```
Input:    availability = [[1, 0], [0, 1]]
Input:    users = [[0, 0], [0, 0]]
Expected: 0
```
