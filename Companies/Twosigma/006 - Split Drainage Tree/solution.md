# Split Drainage Tree

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/69878c70fedd959e9aa444a9/practice?questionId=6987a577fedd959e9aa444e4 |

## Problem

You are given a sewer drainage system shaped as a **rooted tree** with `n` nodes labeled from `0` to `n-1`. Water flows **upwards** from each node to the **root** node `0`, then exits the system.

The tree is described by two arrays:

- `parent` of length `n`, where `parent[i]` is the direct parent of node `i` (the next node water flows to). And `parent[0] ` is  `-1` because the root has no parent.

- `input` of length `n`, where `input[i]` is the amount of water that enters directly at node `i` (not including water coming from its children).

Your task is to split the system into two smaller parts by removing a single branch, such that the total flows in the resulting subtrees are as balanced as possible. Return the **minimum** achievable **absolute difference** between their total flows.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^3$$`
- 0 ≤ `input[i]` ≤ `$$10^3$$`

**Example 1:**
> **Input:** parent = [-1, 0, 0, 1, 1, 2], input = [1, 2, 2, 1, 1, 1]
> **Output:** 0
> **Explanation:**
> ```
>           0(1)
>          /     \
>       1(2)      2(2)
>      /   \        \
>   3(1)   4(1)     5(1)
> ```
> If we cut the edge above node 1:
> - The subtree rooted at 1 includes nodes {1, 3, 4}.
> - Water in this subtree: input[1] + input[3] + input[4] = 2 + 1 + 1 = 4.
> - Water in the rest: 1 + 2 + 1 = 4.
> - Difference: |4 - 4| = 0.
> This is the minimum possible difference.

**Example 2:**
> **Input:** parent = [-1, 0, 1], input = [1, 1, 1]
> **Output:** 1

**Example 3:**
> **Input:** parent = [-1, 0], input = [5, 5]
> **Output:** 0

## 推荐算法

**后序汇总子树流量，枚举被切断的父边**

断开非根节点与父节点的边，分离出来的恰是该节点的整棵子树。若这部分流量是 s，另一部分就是总流量减 s。一次后序遍历就能得到每条可切边需要的两个数。

节点数 n。建树、求和、枚举总时间 O(n)，孩子表、流量数组和递归栈共占空间 O(n)。

## 伪代码

```text
若只有根节点，没有可切的边，按约定返回 0
从父节点数组建立每个节点的孩子列表
从根开始递归汇总流量
    用节点自身进水量加上每个孩子返回的流量，保存为该节点的子树和
令根的子树和为 T，初始最小差为 T
逐个枚举非根节点，令其子树和为 s
    用 |s − (T − s)| 更新最小差
返回最小差
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int drainagePartition(List<Integer> parent, List<Integer> input) {
        int n = parent.size();
        if (n <= 1) {
            return 0;
        }

        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            int p = parent.get(i);
            children.get(p).add(i);
        }

        int[] flow = new int[n];
        dfs(0, children, input, flow);

        int totalTree = flow[0];
        int bestDiff = totalTree;
        for (int v = 1; v < n; v++) {
            int subFlow = flow[v];
            int diff = subFlow - (totalTree - subFlow);
            if (diff < 0) {
                diff = -diff;
            }
            if (diff < bestDiff) {
                bestDiff = diff;
            }
        }
        return bestDiff;
    }

    private int dfs(int node, List<List<Integer>> children, List<Integer> inputFlow, int[] flow) {
        int total = inputFlow.get(node);
        for (int child : children.get(node)) {
            total += dfs(child, children, inputFlow, flow);
        }
        flow[node] = total;
        return total;
    }
}
```

## Signature

```java
public int drainagePartition(List<Integer> parent, List<Integer> input)
```

## Test cases

**Case 1**

```
Input:    parent = [-1, 0, 0, 1, 1, 2]
Input:    input = [1, 2, 2, 1, 1, 1]
Expected: 0
```

**Case 2**

```
Input:    parent = [-1, 0, 1]
Input:    input = [1, 1, 1]
Expected: 1
```

**Case 3**

```
Input:    parent = [-1, 0]
Input:    input = [5, 5]
Expected: 0
```

**Case 4**

```
Input:    parent = [-1, 0, 0, 0]
Input:    input = [0, 3, 3, 3]
Expected: 3
```

**Case 5**

```
Input:    parent = [-1, 0, 1, 2]
Input:    input = [1, 1, 1, 1]
Expected: 0
```

**Case 6**

```
Input:    parent = [-1, 0, 0, 1, 1, 2, 2, 3, 3]
Input:    input = [1, 2, 2, 1, 1, 1, 1, 1, 1]
Expected: 1
```

**Case 7**

```
Input:    parent = [-1]
Input:    input = [10]
Expected: 0
```
