# Delete a Forest Subtree

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6a7ce047d713d873ca7ac767/practice?questionId=6a7ce081d713d873ca7ac76a |

## Problem

A forest is represented by an integer array `parentIndex`, where every node is identified by its index. For a node `i`, `parentIndex[i]` is the index of its direct parent, and a root is its own parent.

The input initially represents a valid forest with no deleted nodes. A parent may have a larger index than its child.

Given `parentIndex` and a node index `target`, delete `target` and all of its descendants by setting their entries to `-1`. Modify `parentIndex` in place without changing its length or the indices of any remaining nodes, and return the same modified array.

**Constraints:**

- 1 ≤ `parentIndex.length` ≤ 10<sup>5</sup>
- 0 ≤ `target` < `parentIndex.length`

**Example 1:**

> **Input:** parentIndex = [0, 0, 0, 3, 3, 2, 4], target = 2
> **Output:** [0, 0, -1, 3, 3, -1, 4]
> **Explanation:** Node 5 is a descendant of node 2, so both entries become -1. The tree rooted at node 3 remains unchanged.
>
>   <img src="https://assets.hack2hire.com/post/6a7ce047d713d873ca7ac767/fb8833a2-1da8-4896-abb8-e7a9aaad2696_20260820.webp" alt="" height="300"/>

**Example 2:**

> **Input:** parentIndex = [0, 0, 0, 3, 3, 2, 4], target = 0
> **Output:** [-1, -1, -1, 3, 3, -1, 4]

**Example 3:**

> **Input:** parentIndex = [0, 1, 1, 1, 3, 3], target = 3
> **Output:** [0, 1, 1, -1, -1, -1]

## 推荐算法

**先将父指针反向索引成孩子列表，再用栈原地标记子树**

父节点编号可能比孩子大，按下标顺序删除会漏掉先遇到的后代。先完整记录每个父节点的孩子，就能在改写父指针后继续向下遍历。根指向自己只是标识，不能算作一条孩子边。

设森林有 n 个节点，目标子树有 s 个节点。建表时间 O(n)，标记时间 O(s)，总时间 O(n)，额外空间 O(n)。

## 伪代码

```text
为每个节点建立空孩子列表
扫描父指针数组，若某节点不是自己的父亲，就把它加入父节点的孩子列表
将目标节点压栈
只要栈非空，就取出一个节点，把原数组中它的父指针改为 −1
    把该节点的所有孩子压栈
返回同一个数组，其他节点的下标和值保持不变
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] deleteSubtree(int[] parentIndex, int target) {
        List<List<Integer>> children = buildChildren(parentIndex);
        int[] stack = new int[parentIndex.length];
        int top = 0;
        stack[top++] = target;

        while (top > 0) {
            int node = stack[--top];
            parentIndex[node] = -1;

            for (int child : children.get(node)) {
                stack[top++] = child;
            }
        }

        return parentIndex;
    }

    private List<List<Integer>> buildChildren(int[] parentIndex) {
        int nodeCount = parentIndex.length;
        List<List<Integer>> children = new ArrayList<>();

        for (int node = 0; node < nodeCount; node++) {
            children.add(new ArrayList<>());
        }

        for (int node = 0; node < nodeCount; node++) {
            int parent = parentIndex[node];
            if (parent != node) {
                children.get(parent).add(node);
            }
        }

        return children;
    }
}
```

## Signature

```java
public int[] deleteSubtree(int[] parentIndex, int target)
```

## Test cases

**Case 1**

```
Input:    parentIndex = [0, 0, 0, 3, 3, 2, 4]
Input:    target = 2
Expected: [0, 0, -1, 3, 3, -1, 4]
```

**Case 2**

```
Input:    parentIndex = [0, 0, 0, 3, 3, 2, 4]
Input:    target = 0
Expected: [-1, -1, -1, 3, 3, -1, 4]
```

**Case 3**

```
Input:    parentIndex = [0, 1, 1, 1, 3, 3]
Input:    target = 3
Expected: [0, 1, 1, -1, -1, -1]
```

**Case 4**

```
Input:    parentIndex = [2, 0, 4, 2, 4]
Input:    target = 2
Expected: [-1, -1, -1, -1, 4]
```

**Case 5**

```
Input:    parentIndex = [0]
Input:    target = 0
Expected: [-1]
```
