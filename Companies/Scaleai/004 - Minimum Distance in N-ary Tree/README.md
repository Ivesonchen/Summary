# Minimum Distance in N-ary Tree

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/696eb85f920c39311a3992bd/practice?questionId=696eb8a4920c39311a3992be |

## Problem

*(This question is a variation of the LeetCode question [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an **N-ary tree**. Each node in the tree contains a unique integer identifier `val` and a list of its child nodes. The tree is represented by its root node `root`. Each node is described by two fields:

* `val`: an integer that uniquely identifies the node.
* `children`: a list of nodes representing its direct descendants.

Given two integers, `a` and `b`, representing the values of two nodes in the tree, your task is to determine the **shortest distance** between these nodes. The distance is defined as the **minimum number of edges** that must be traversed to move from the node with value `a` to the node with value `b`. If either node is not present in the tree, return `-1`.

**Constraints:**

* The tree is valid, contains no cycles, and each node value is **distinct**.
* The number of nodes in the tree is in the range [1, 10<sup>4</sup>].
* All node values are unique 32-bit signed integers.

**Example 1:**

> **Input:** root = [1, 2, 3, 4, 5, null, 6, 7, 8, null, 9, 10, null, 11, null, null, null], a = 11, b = 9
> ```
>        1
>    /  |  |  \
>   2   3   4  5
> / | \    / \
> 6 7 8   9  10
>     |
>    11
> ```
> **Output:** 5
> **Explanation:** The shortest path is 11 → 8 → 2 → 1 → 4 → 9 (5 edges).

**Example 2:**

> **Input:** root = [1, 2, 3, 4, 5, null, 6, 7, 8, null, 9, 10, 11, null, null, null, null], a = 6, b = 10
> ```
>      1
>   / | | \
>  2  3 4  5
> /|\     / | \
> 6 7 8  9 10 11
> ```
> **Output:** 4

**Example 3:**

> **Input:** root = [1, 2, null, 3, 4, null, 5, null, 6, 7, null], a = 5, b = 7
> ```
>  1
>  |
>  2
> / \
> 3  4
> | / \
> 5 6 7
> ```
> **Output:** 4
