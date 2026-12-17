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

## 推荐算法

**逐个搜索用户连通块，检查每一格是否都有配送员**

连通关系由用户图决定，配送员图只负责判断覆盖。即使遇到缺配送员的格子，也要继续遍历完整个连通块，否则未访问的另一半会被误当成新的用户群。

设两张网格均为 m 行 n 列。每格至多入队一次，总时间 O(mn)，访问标记和队列空间 O(mn)。

## 伪代码

```text
把全部格子标为未访问，完整覆盖的群数置零
逐格扫描，每遇到一个未访问的用户格，就标记并入队，假设该群完整覆盖
    反复取出队首，若相同位置没有配送员就把本群记为不完整
    检查上下左右，把界内尚未访问的用户格标记并入队
    直到队列为空，若本群仍完整覆盖就给答案加一
返回完整覆盖的用户群数，不把对角相邻算作连接
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int countCoveredClusters(int[][] availability, int[][] users) {
        int m = users.length, n = users[0].length;
        boolean[][] visited = new boolean[m][n];
        int coveredClusters = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (users[i][j] == 1 && !visited[i][j]) {
                    // Start BFS for a new cluster
                    boolean covered = true;
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[] {i, j});
                    visited[i][j] = true;

                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        int x = cell[0], y = cell[1];

                        if (availability[x][y] != 1)
                            covered = false;

                        for (int[] d : DIRS) {
                            int nx = x + d[0], ny = y + d[1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n && users[nx][ny] == 1 && !visited[nx][ny]) {
                                queue.offer(new int[] {nx, ny});
                                visited[nx][ny] = true;
                            }
                        }
                    }

                    if (covered)
                        coveredClusters++;
                }
            }
        }
        return coveredClusters;
    }
}
```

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
