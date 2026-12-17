# Minimum Triggers to Absorb All Balls

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e938e6fbaf3da6418286ab/practice?questionId=69e939d0fbaf3da6418286b1 |

## Problem

You are given a list of ball coordinates `balls`, where `balls[i]` = [`$$x_i$$`, `$$y_i$$`] represents the position of the `$$i^{\text{th}}$$` ball on a 2D plane. Two balls **connect** if they are in the same row (same y-coordinate) or the same column (same x-coordinate), and their distance along the shared axis is **at most** `d`. Distance is measured as the absolute difference of coordinates along that axis.

You can remove one ball at a time. When you remove a ball, it and all balls connected to it through chain reactions are removed. Return the **minimum** number of operations needed to remove all balls.

**Constraints:**
- 1 ≤ `balls.length` ≤ `$$10^4$$`
- `$$-10^4$$` ≤ `$$x_i$$`, `$$y_i$$` ≤ `$$10^4$$`
- 0 ≤ `d` ≤ `$$10^4$$`
- All ball coordinates are unique (no two balls at the same position)

**Example 1:**
> **Input:** balls = [[0, 0], [0, 2], [0, 4], [5, 0]], d = 2
> **Output:** 2
> **Explanation:**  The chain reactions are analyzed as follows:
> <img src="https://assets.hack2hire.com/post/69e938e6fbaf3da6418286ab/bfcf1ad8-b1dd-4604-9e6f-eac231e66765_20260428.png" alt="" height="200" width="380" />
> - Ball at (0, 0) and ball at (0, 2) are in the same column (x=0), and distance is 2 ≤ d=2, so they connect.
> - Ball at (0, 2) and ball at (0, 4) are also in the same column, and the distance is 2, so they connect.
> - Therefore, (0, 0), (0, 2), and (0, 4) form one connected component through transitive connections. Ball at (5, 0) is not connected to any other ball. We need 2 removals: one for the vertical chain and one for the isolated ball.

**Example 2:**
> **Input:** balls = [[1, 1], [3, 1]], d = 2
> **Output:** 1

**Example 3:**
> **Input:** balls = [[1, 1], [1, 2], [2, 2], [2, 3]], d = 1
> **Output:** 1

## 推荐算法

**同行同列分别排序，只合并距离达标的相邻球**

触发一次会清除整个连通分量。若同一直线上两球的距离不超过 d，它们之间每对相邻球也都满足条件，用相邻连接就能串起两端。因此不必枚举同行或同列的所有球对。

有 n 个球。分组排序和按秩合并的总时间 O(n log(n + 1))，分组表与并查集占空间 O(n)。

## 伪代码

```text
给球编号，并查集初始让每个球单独成组
把每个球同时放到以 x 为键的列和以 y 为键的行中
逐列按 y 升序排列，逐行按 x 升序排列
    沿排好的直线查看每对相邻球
    若坐标差不大于 d，找到两球的根，用秩合并不同的根
查找时压缩路径，最后统计仍为自身根的球数
返回根数，每个连通分量只需要触发一次
```

## Solution

```java
import java.util.*;

class Solution {

    private int[] parent;
    private int[] rank;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return;
        }
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA] = rank[rootA] + 1;
        }
    }

    public int minTriggers(List<List<Integer>> balls, int d) {
        int n = balls.size();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Group balls by shared column (same x), key -> list of [y, index]
        Map<Integer, List<int[]>> columns = new HashMap<>();
        // Group balls by shared row (same y), key -> list of [x, index]
        Map<Integer, List<int[]>> rows = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x = balls.get(i).get(0);
            int y = balls.get(i).get(1);
            columns.putIfAbsent(x, new ArrayList<>());
            columns.get(x).add(new int[] {y, i});
            rows.putIfAbsent(y, new ArrayList<>());
            rows.get(y).add(new int[] {x, i});
        }

        // Within each column, sort by y and union adjacent balls within distance d
        for (List<int[]> group : columns.values()) {
            group.sort((a, b) -> a[0] - b[0]);
            for (int i = 1; i < group.size(); i++) {
                long gap = (long) group.get(i)[0] - group.get(i - 1)[0];
                if (gap <= d) {
                    union(group.get(i - 1)[1], group.get(i)[1]);
                }
            }
        }

        // Within each row, sort by x and union adjacent balls within distance d
        for (List<int[]> group : rows.values()) {
            group.sort((a, b) -> a[0] - b[0]);
            for (int i = 1; i < group.size(); i++) {
                long gap = (long) group.get(i)[0] - group.get(i - 1)[0];
                if (gap <= d) {
                    union(group.get(i - 1)[1], group.get(i)[1]);
                }
            }
        }

        // Count distinct roots = number of connected components
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (find(i) == i) {
                components = components + 1;
            }
        }

        return components;
    }

}
```

## Signature

```java
public int minTriggers(List<List<Integer>> balls, int d)
```

## Test cases

**Case 1**

```
Input:    balls = [[0, 0], [0, 2], [0, 4], [5, 0]]
Input:    d = 2
Expected: 2
```

**Case 2**

```
Input:    balls = [[1, 1], [3, 1]]
Input:    d = 2
Expected: 1
```

**Case 3**

```
Input:    balls = [[1, 1], [1, 2], [2, 2], [2, 3]]
Input:    d = 1
Expected: 1
```

**Case 4**

```
Input:    balls = [[0, 0], [0, 3]]
Input:    d = 2
Expected: 2
```

**Case 5**

```
Input:    balls = [[0, 0], [0, 4], [0, 7]]
Input:    d = 4
Expected: 1
```

**Case 6**

```
Input:    balls = [[0, 0], [0, 1], [2, 1]]
Input:    d = 0
Expected: 3
```

**Case 7**

```
Input:    balls = [[-3, 5], [-1, 5], [-1, 3], [1, 3]]
Input:    d = 2
Expected: 1
```

**Case 8**

```
Input:    balls = [[0, 0]]
Input:    d = 0
Expected: 1
```

**Case 9**

```
Input:    balls = []
Input:    d = 5
Expected: 0
```
