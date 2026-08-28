# Travese and Merge Two N-ary Trees

| Field | Value |
| --- | --- |
| Company | Hrt |
| Difficulty | HARD |
| Topics | STACK |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/hrt/coding-questions/69c0a33d21f6ab42269647b9/practice?questionId=69c733a121f6ab4226966853 |

## Problem

You are given `nodes`, a list that describes a valid N-ary tree.

Each row in `nodes` represents one node:
- `nodes[i][0]` is the node's key.
- `nodes[i][1]` is the node's value.
- `nodes[i][2...]` are the row indices of its children in left-to-right order.

The nodes can appear in any order, but they are guaranteed to form exactly one valid tree with a **unique** root.

The order of children is important. For any single parent, its children have **unique** keys, but nodes in different parts of the tree may still share the same key. Different nodes may also share the same value.

In preorder traversal:
- Visit the current node first.
- Then visit each child from left to right.
 
Return the preorder traversal of this tree. Each visited node should appear as `[key, value]`. 

 
> Note: We will use the shorthand a@b to refer to a node with key a and value b in this question. 

**Constraints:**
- 1 ≤ `nodes.length` ≤ `$$10^5$$`
- Each row in `nodes` has length at least `2`
- Every child index is valid
- Every node except the root has exactly one parent
- If a node has no children, `nodes[i]` has a length of 2.

**Example 1:**
> **Input:** nodes = [[2, 20], [1, 10, 0, 2], [3, 30]]
> **Output:** [[1, 10], [2, 20], [3, 30]]
> **Explanation:** Tree Structure is
>   ```
>       1@10
>      /    \
>    2@20  3@30
>   ```
> Preorder visits the current node first, then continues through the children from left to right, so the result is [[1, 10], [2, 20], [3, 30]].

**Example 2:**
> **Input:** nodes = [[9, 90], [3, 25], [8, 80, 4, 5, 1], [7, 70], [2, 20], [5, 50, 0, 3]]
> **Output:** [[8, 80], [2, 20], [5, 50], [9, 90], [7, 70], [3, 25]]
> **Explanation:** Tree Structure is
>   ```
>       8@80
>     /  |   \
>   2@20 5@50 3@25
>        /   \
>     9@90  7@70
>   ```

**Example 3:**
> **Input:** nodes = [[9, 90, 1], [1, 10], [7, 70, 3], [4, 40, 0]]
> **Output:** [[7, 70], [4, 40], [9, 90], [1, 10]]
> **Explanation:** Tree Structure is
>   ```
>   7@70
>     |
>   4@40
>     |
>   9@90
>     |
>   1@10
>   ```

## Signature

```java
public List<List<Integer>> preorderTraversal(List<List<Integer>> nodes)
```

## Test cases

**Case 1**

```
Input:    nodes = [[2, 20], [1, 10, 0, 2], [3, 30]]
Expected: [[1, 10], [2, 20], [3, 30]]
```

**Case 2**

```
Input:    nodes = [[9, 90], [3, 25], [8, 80, 4, 5, 1], [7, 70], [2, 20], [5, 50, 0, 3]]
Expected: [[8, 80], [2, 20], [5, 50], [9, 90], [7, 70], [3, 25]]
```

**Case 3**

```
Input:    nodes = [[9, 90, 1], [1, 10], [7, 70, 3], [4, 40, 0]]
Expected: [[7, 70], [4, 40], [9, 90], [1, 10]]
```

**Case 4**

```
Input:    nodes = [[5, 50]]
Expected: [[5, 50]]
```

**Case 5**

```
Input:    nodes = [[8, 2], [4, 1, 0, 3, 4], [3, 1], [9, 2], [10, 2], [6, 1, 2, 1]]
Expected: [[6, 1], [3, 1], [4, 1], [8, 2], [9, 2], [10, 2]]
```

**Case 6**

```
Input:    nodes = []
Expected: []
```

**Case 7**

```
Input:    nodes = [[2, 20], [1, 100, 4, 3, 0, 2], [5, 50], [3, 30], [4, 40]]
Expected: [[1, 100], [4, 40], [3, 30], [2, 20], [5, 50]]
```

**Case 8**

```
Input:    nodes = [[16, 6], [14, 4], [13, 3, 1, 4], [11, 1, 5, 2], [15, 5, 0], [12, 2]]
Expected: [[11, 1], [12, 2], [13, 3], [14, 4], [15, 5], [16, 6]]
```
