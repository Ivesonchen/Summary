# Largest Group of Mutual Strangers

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, GRAPH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/69ae2fa04b133b6a8f3a7343/practice?questionId=69ae2fec4b133b6a8f3a7345 |

## Problem

You are given `n` people labeled from `0` to `n - 1`. Some pairs of people know each other directly. These relationships are given as a list `connections`, where each element `[a, b]` means person `a` and person `b` know each other.

The relationships satisfy the following conditions:

- Every person can be reached from any other person through a chain of acquaintances.
- The total number of pairs in connections is exactly `n - 1`.
- There are no redundant relationships (no closed loops).

Your task is to select the largest possible group of people such that no two selected people know each other directly.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- `connections.length` is `n - 1`

**Example 1:**
> **Input:** n = 5, connections = [[0, 1], [0, 2], [1, 3], [1, 4]]
> **Output:** 3
> **Explanation:** One valid choice is people 2, 3, and 4. No two of them are directly connected.
> <img src="https://res.cloudinary.com/algro/image/upload/v1773982416/production/post/69ae2fa04b133b6a8f3a7343/c2d74rwq4ckoysnqe7k6.png" alt="" height="300" width="430" />

**Example 2:**
> **Input:** n = 3, connections = [[0, 1], [1, 2]]
> **Output:** 2

**Example 3:**
> **Input:** n = 1, connections = []
> **Output:** 1

## 推荐算法

**在树上分别计算选中和不选每个人的最优人数**

熟人关系是一棵树。选了父节点就不能选任何直接孩子，不选父节点时各个孩子可独立决定。不同子树之间没有边，所以能把各自的最优人数相加。倒序处理遍历结果，可避免长链上的深递归。

设人数为 n，关系数为 n−1。建图和两次遍历共需时间 O(n)，邻接表、栈和状态数组占空间 O(n)。

## 伪代码

```text
若无人可选，返回 0；否则把每条熟人关系双向加入邻接表
从 0 号出发用栈遍历，记下每人的父节点和出栈次序
按出栈次序从后向前处理每个人
    选他时先算本人 1 个，不选时先算 0 个
    逐个合并孩子的结果
        若选当前节点，只加上不选该孩子时的人数
        若不选当前节点，加上该孩子两种方案中较大的人数
返回根节点两种方案的较大值
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int largestGroup(int n, int[][] connections) {
        if (n == 0) {
            return 0;
        }

        ArrayList<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] connection : connections) {
            int u = connection[0];
            int v = connection[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        ArrayList<Integer> order = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        parent[0] = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            order.add(node);

            for (int nei : graph.get(node)) {
                if (parent[nei] != -1) {
                    continue;
                }
                parent[nei] = node;
                stack.push(nei);
            }
        }

        int[] take = new int[n];
        int[] skip = new int[n];

        // Process children before parent.
        for (int i = order.size() - 1; i >= 0; i--) {
            int node = order.get(i);
            take[node] = 1;
            skip[node] = 0;

            for (int nei : graph.get(node)) {
                if (nei == parent[node]) {
                    continue;
                }
                take[node] += skip[nei];
                skip[node] += Math.max(take[nei], skip[nei]);
            }
        }

        return Math.max(take[0], skip[0]);
    }
}
```

## Signature

```java
public int largestGroup(int n, int[][] connections)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    connections = [[0, 1], [0, 2], [1, 3], [1, 4]]
Expected: 3
```

**Case 2**

```
Input:    n = 3
Input:    connections = [[0, 1], [1, 2]]
Expected: 2
```

**Case 3**

```
Input:    n = 1
Input:    connections = []
Expected: 1
```

**Case 4**

```
Input:    n = 2
Input:    connections = [[0, 1]]
Expected: 1
```

**Case 5**

```
Input:    n = 6
Input:    connections = [[0, 1], [0, 2], [0, 3], [0, 4], [0, 5]]
Expected: 5
```

**Case 6**

```
Input:    n = 7
Input:    connections = [[0, 1], [1, 2], [2, 3], [3, 4], [4, 5], [5, 6]]
Expected: 4
```

**Case 7**

```
Input:    n = 10
Input:    connections = [[0, 1], [0, 2], [1, 3], [1, 4], [2, 5], [2, 6], [3, 7], [4, 8], [6, 9]]
Expected: 5
```
