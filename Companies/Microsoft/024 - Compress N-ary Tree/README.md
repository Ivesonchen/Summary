# Compress N-ary Tree

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67e4be5650b60b77022f3860/practice?questionId=67e4db7050b60b77022f386f |

## Problem

Given an n-ary tree where each node has a **unique** value, implement a function to compress the tree by "compressing" specified nodes in `compressedNodes` list. When a node is compressed, its children are promoted to be direct children of its parent. Note that the root is never compressed. Return the modified tree's root.

**Constraints:**
- All node values are unique.
- The compression list will never include the root.
- The tree is represented using nodes with a list of children.

**Example 1:**
> **Input:** 
> - Tree Structure:
> ```
>      A
>     / \
>    B   C
>   / \   \
>  D   E   F
> ```
> - compressedNodes = ["B", "F"]
>
> **Output:**
> ```
>      A
>    / | \
>   D  E  C
> ```
> **Explanation:**
>After compressing node "B", its children ("D", "E") are promoted as direct children of node "A".  And compressing node "F" removes "F" itself, but "F" has no children to promote.  

**Example 2:**
> **Input:** 
> - Tree Structure:
>     ```
>              A
>          /   |   \
>         B    C    D
>         |    |
>         E    F
>        / \
>       G   H
>     ``` 
> - compressedNodes = ["B", "C", "E"]
>
> **Output:**
>
>     
>                A
>          /   |   |   \
>         G    H   F    D
> 
 
**Example 3:**
> **Input:** 
> - Tree Structure:
>     ```
>               M
>             /   \
>            N      O
>            |    / | \
>            P   Q  R  S
>            |
>            T
>     ``` 
> - compressedNodes = ["N", "O", "Q"]
>
> **Output:**
>
>               M
>           /   |   \
>          P    R    S
>          |
>          T
