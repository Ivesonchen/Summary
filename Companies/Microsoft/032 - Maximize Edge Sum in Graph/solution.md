# Maximize Edge Sum in Graph

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67cca7b43363b83a81fc9966/practice?questionId=67ccb2bb3363b83a81fc996a |

## Problem

You are given an undirected graph with `n` nodes and an array `edges` where each element `$$[a_i, b_i]$$`  represents an edge connecting nodes `$$a_i$$` and `$$b_i$$`. You are asked to assign each node a distinct integer label from `1` to `n`. For any edge `$$(𝑢,𝑣)$$`, its value is defined as `$$label(u) + label(v)$$`, where `$$label(u)$$`means the value assigned to the node `$$u$$`.

Return the **maximum** possible sum of the values of all edges over a valid labeling.

**Example 1**

> **Input:** n = 3, edge = [[0,1],[1,2]]
> **Output:** 9
> **Explanation:**
><img src="https://res.cloudinary.com/algro/image/upload/v1743878645/production/post/67cca7b43363b83a81fc9966/muw7qfpyuuasf3zetpil.png" alt="" height="300" width="300" />
>
> Assigning label in this way results in the maximum sum over other ways: `$$ Node(0) = 2, Node(1) = 3,  Node(2) = 1 $$`. Total sum is 1×2 + 2×3 + 1×1 = 9.

**Example 2:**
> Input: n = 4, edge = [[0,1],[1,2],[2,3]]
> **Output:** 17

**Example 3:**
> Input: n = 5, edge = [[0,1],[0,2],[1,2],[2,3],[2,4]]
> **Output:** 37

## 推荐算法

**把边的贡献归到端点，按度数从大到小分配标签**

每个节点的标签在总和里恰好出现它的度数那么多次。若较大的标签给了度数较小的点，交换后总和会增加两个度数之差乘以两个标签之差。因此最大的度数应配最大的标签。

设节点数为 n，边数为 m。统计和排序共需时间 O(m+n log(n+1))，空间 O(n)。按接口假设总和能用 int 表示。

## 伪代码

```text
为每个节点准备初值为 0 的度数
遍历所有边，把两个端点的度数分别加 1
将度数升序排列，从最大的度数开始取
    依次分配 n 到 1 的标签，把度数乘标签加到总和
返回总和
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int getMaxEdgeSum(int[][] edge, int n) {
        int[] degree = new int[n];

        // Compute degrees.
        for(int[] ele : edge) {
            int from = ele[0];
            int to = ele[1];
            degree[from] += 1;
            degree[to] += 1;
        }

        // Sort degrees in ascending order.
        Arrays.sort(degree);

        int sum = 0;
        for (int i = 0; i < n; i++) {
            int sortedDegree = degree[n - 1 - i]; // descending access
            int label = n - i;
            sum += sortedDegree * label;
        }

        return sum;
     }
}
```

## Signature

```java
public int getMaxEdgeSum(int[][] edge, int n)
```

## Test cases

**Case 1**

```
Input:    edge = [[0, 1], [1, 2]]
Input:    n = 3
Expected: 9
```

**Case 2**

```
Input:    edge = [[0, 1], [1, 2], [2, 3]]
Input:    n = 4
Expected: 17
```

**Case 3**

```
Input:    edge = [[0, 1], [0, 2], [1, 2], [2, 3], [2, 4]]
Input:    n = 5
Expected: 37
```

**Case 4**

```
Input:    edge = [[0, 1], [1, 2], [2, 3], [3, 0]]
Input:    n = 4
Expected: 20
```

**Case 5**

```
Input:    edge = [[0, 1], [0, 2], [0, 3], [0, 4], [1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
Input:    n = 5
Expected: 60
```
