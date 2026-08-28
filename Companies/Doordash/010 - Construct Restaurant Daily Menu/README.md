# Construct Restaurant Daily Menu

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/6782b2763cd890ccd3798fc2/practice?questionId=6782bd403cd890ccd3798fc3 |

## Problem

In a restaurant, menus are refreshed daily to keep them current. Each menu is organized as an **n-ary** tree, where the menu consists of multiple categories, each category includes several menu items, and each menu item node holds a key, a value, an active status.

The structure of each node in the tree is defined as:

```java
class Node {
    String key;
    int value;
    boolean active;
    List<Node> children;
}
```

When a new menu is provided by the restaurant, it is compared with the existing menu. A node is considered modified if its **value** or **active status** differs from the old menus. 

There are times when the new menu tree structure is different from existing trees, which means some nodes are set to `null`. In this case, we only do soft delete for any nodes in the menu. If that node or its **sub-children** are `null`, we will treat them all as **inactive**.

Given the existing and updated menu trees, calculate the total number of nodes that have changed during the daily update process.

**Constraints:**
- The number of nodes in both trees is in the range [1, 10<sup>4</sup>].
- Each node's key is a unique string.
- The value of each node is an integer and in the range [1, 10<sup>4</sup>].
- It is guaranteed that no two nodes share the same key in either tree.

**Example 1:**
> **Input:**
> Existing menu:
> ```
>       a(1, T)
>       /       \
>    b(2, T)   c(3, T)
>     /    \        \
>d(4, T)  e(5, T)  f(6, T)
> ```
> New nemu:
> ```
> a(1, T)
>    \
>  c(3, F)
>     \
>   f(66, T)
> ```
> 
> **Output:** 5
>
> **Explanation:**  
> - Nodes `b`, `d`, and `e` are set to inactive due to their absence in the new tree.
> - The active status of node `c` changes from "true" to "false".
> - The value of node `f` changes from 6 to 66.
> - Total changes: 5.

**Example 2:**
> **Input:**
> Existing menu:
> ```
>       a(1, T)
>       /      \
>   b(2, T)   c(3, T)
>    /     \        \
>d(4, T)  e(5, T)  g(7, T)
> ```
> New menu:
> ```
>                 a(1, T)
>                /       \
>          b(2, T)        c(3, T)
>        /    |   \           \
>d(4, T) e(5, T) f(6, T)   g(7, F)
> ```
> 
> **Output:** 2
>
> **Explanation:**  
> - The active status of node `g` changes from "true" to "false".
> - Node `f` is newly added.
> - Total changes: 2.
