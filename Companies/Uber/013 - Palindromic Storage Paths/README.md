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
