# N-ary Tree Leaf Node Removal

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/68a615393a368733bb104244/practice?questionId=68a615443a368733bb104245 |

## Problem

*(This question is a variation of the LeetCode question [366. Find Leaves of Binary Tree](https://leetcode.com/problems/find-leaves-of-binary-tree/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given the root of an N-ary tree, implement a function to remove **all leaf nodes** (nodes with zero children) from the tree each day, simultaneously. Repeat this process day by day:

* On **each day**, after all current leaf nodes are removed, any nodes that **become** leaves (because their children were deleted) will be removed on the next day.
* Continue until the entire tree has been removed, with the root being the final node removed.

Return a list `days`, where `days[i]` is a list of the node values removed on the `$$(i + 1)^{\text{th}}$$` day. The order of values within each sublist does not matter.

**Example 1:**
> **Input:** 
> ```
>   1
> / | \
> 2 3 4
> |
> 5
> ```
> **Output:** \[\[5, 3, 4], \[2], \[1]]
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1755716171/production/post/68a615393a368733bb104244/pj8dog19nxkh4lxuxg20.png" alt="" height="300" width="300" />
>
> - Day 1: Remove nodes 5, 3, and 4 (all leaves).
> - Day 2: Node 2 is now a leaf, so it is removed.
> - Day 3: Node 1 is now the only remaining node and is removed.

**Example 2:**

> **Input:** 
> ```
> 1
> |
> 2
> |
> 3
> |
> 4
> ```
> **Output:** \[\[4], \[3], \[2], \[1]]

**Example 3:**

> **Input:** 
> ```
>       1
>     / | \ 
>    2  3  4 
>  / |     |\ 
> 5  6    7  8 
>   /|\    \
> 9 10 11  12
> ```
>   **Output:** [[5, 9, 10, 11, 3, 12, 8], [6, 7], [2, 4], [1]]
