# Palindromic Storage Paths

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e92ea9fbaf3da641828668/practice?questionId=69e92eb7fbaf3da641828669 |

## Problem

You are given three arrays `arr`, `treeFrom`, and `treeTo` representing a rooted, undirected tree whose nodes are numbered `0` to `arr.length - 1`, rooted at node `0`. `arr[i]` is the lowercase English character stored at node `i`. The `$$k^{\text{th}}$$` undirected edge connects `treeFrom[k]` and `treeTo[k]`.

You are given an array `queries` of length `m`. For each `queries[i]`, count how many nodes `v` (including `queries[i]` itself) exist on the path from `queries[i]` up to the root such that the characters on the sub-path from `queries[i]` to `v` can be rearranged to form a **palindrome**.

Return an integer array of length `m` where the `$$i^{\text{th}}$$` element is the answer to `queries[i]`.

**Constraints:**
- 1 ≤ `arr.length` ≤ `$$10^5$$`
- `arr[i]` is a lowercase English letter
- `treeFrom.length` == `treeTo.length` == `arr.length - 1`
- The edges form a valid undirected tree rooted at node `0`
- 1 ≤ `m` ≤ `$$10^5$$`
- 0 ≤ `queries[i]` < `arr.length`

**Example 1:**
> **Input:** arr = ["z", "a", "a", "a"], treeFrom = [0, 0, 1], treeTo = [1, 2, 3], queries = [3]
> **Output:** [3]
> **Explanation:**
> Tree structure (rooted at 0):
> ```
>         0(z)
>        /    \
>     2(a)   1(a)
>               \
>               3(a)
> ```
> For query node 3, the path to the root passes through nodes 3 → 1 → 0.
> - Sub-path 3 to 3: "a" — single character, always a palindrome.
> - Sub-path 3 to 1: "aa" — both characters even, palindrome.
> - Sub-path 3 to 0: "aaz" — only "z" is odd, still a palindrome (rearrange to "aza").
>
> All three sub-paths qualify, so the answer is 3.

**Example 2:**
> **Input:** arr = ["a"], treeFrom = [], treeTo = [], queries = [0]
> **Output:** [1]

**Example 3:**
> **Input:** arr = ["a", "a", "a", "a"], treeFrom = [0, 1, 2], treeTo = [1, 2, 3], queries = [3]
> **Output:** [4]

## 推荐算法

**用奇偶位掩码统计当前祖先链上的可回文子路径**

一段字符可重排成回文，当且仅当至多一个字母出现奇数次。根到当前点的奇偶掩码，异或根到候选祖先的父节点的掩码，恰好留下所求的闭路径。两份掩码相同或只差一位就合格。频次表只保留当前分支，不能混入兄弟节点。

节点数 n，查询数 m，字母表大小 26。预处理平均时间 O(26n)，逐次查询时间 O(1)，含答案总空间 O(n + m)。

## 伪代码

```text
建双向邻接表，令空前缀的掩码 0 出现一次，把根的进入事件压栈
依次弹出进入或退出事件
    进入节点时，用父前缀掩码翻转当前字母对应的位，得到 M
    先查 M 的频次，再加上分别翻转 M 中一位所得的 26 种频次，存为本节点答案
    将 M 的频次加一，先压本点的退出事件，再压所有非父邻点的进入事件
    遇到退出事件时把本点掩码频次减一，归零就删除
按查询给出的节点顺序读取预存答案，返回整数数组
```

## Solution

```java
import java.util.*;

class Solution {

    public int[] diskQuery(char[] arr, int[] treeFrom, int[] treeTo, int[] queries) {
        int n = arr.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < treeFrom.length; i++) {
            adj.get(treeFrom[i]).add(treeTo[i]);
            adj.get(treeTo[i]).add(treeFrom[i]);
        }

        int[] prefixMask = new int[n];
        int[] nodeAnswer = new int[n];
        Map<Integer, Integer> maskCount = new HashMap<>();
        maskCount.put(0, 1);

        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{0, -1, 0});

        while (!stack.isEmpty()) {
            int[] frame = stack.pop();
            int node = frame[0];
            int parent = frame[1];
            int state = frame[2];

            if (state == 0) {
                int currentMask = (parent == -1 ? 0 : prefixMask[parent]) ^ (1 << (arr[node] - 'a'));
                prefixMask[node] = currentMask;

                int validCount = maskCount.getOrDefault(currentMask, 0);
                for (int bit = 0; bit < 26; bit++) {
                    validCount += maskCount.getOrDefault(currentMask ^ (1 << bit), 0);
                }
                nodeAnswer[node] = validCount;

                maskCount.put(currentMask, maskCount.getOrDefault(currentMask, 0) + 1);
                stack.push(new int[]{node, parent, 1});

                List<Integer> neighbors = adj.get(node);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i);
                    if (neighbor != parent) {
                        stack.push(new int[]{neighbor, node, 0});
                    }
                }
            } else {
                int currentMask = prefixMask[node];
                int remaining = maskCount.get(currentMask) - 1;
                if (remaining == 0) {
                    maskCount.remove(currentMask);
                } else {
                    maskCount.put(currentMask, remaining);
                }
            }
        }

        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            result[i] = nodeAnswer[queries[i]];
        }

        return result;
    }
}
```

## Signature

```java
public int[] diskQuery(char[] arr, int[] treeFrom, int[] treeTo, int[] queries)
```

## Test cases

**Case 1**

```
Input:    arr = ["z", "a", "a", "a"]
Input:    treeFrom = [0, 0, 1]
Input:    treeTo = [1, 2, 3]
Input:    queries = [3]
Expected: [3]
```

**Case 2**

```
Input:    arr = ["a"]
Input:    treeFrom = []
Input:    treeTo = []
Input:    queries = [0]
Expected: [1]
```

**Case 3**

```
Input:    arr = ["a", "a", "a", "a"]
Input:    treeFrom = [0, 1, 2]
Input:    treeTo = [1, 2, 3]
Input:    queries = [3]
Expected: [4]
```

**Case 4**

```
Input:    arr = ["a", "b", "c", "d"]
Input:    treeFrom = [0, 1, 2]
Input:    treeTo = [1, 2, 3]
Input:    queries = [3]
Expected: [1]
```

**Case 5**

```
Input:    arr = ["a", "b", "a", "b", "a"]
Input:    treeFrom = [0, 0, 1, 1]
Input:    treeTo = [1, 2, 3, 4]
Input:    queries = [2, 3]
Expected: [2, 3]
```

**Case 6**

```
Input:    arr = ["z", "a", "z"]
Input:    treeFrom = [0, 0]
Input:    treeTo = [1, 2]
Input:    queries = [0]
Expected: [1]
```

**Case 7**

```
Input:    arr = ["a", "b", "b", "b", "b"]
Input:    treeFrom = [0, 0, 0, 0]
Input:    treeTo = [1, 2, 3, 4]
Input:    queries = [1, 2, 3, 4]
Expected: [1, 1, 1, 1]
```

**Case 8**

```
Input:    arr = ["a", "b", "a", "b", "a"]
Input:    treeFrom = [0, 1, 2, 3]
Input:    treeTo = [1, 2, 3, 4]
Input:    queries = [4]
Expected: [4]
```
