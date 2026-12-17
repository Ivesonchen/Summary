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

## 推荐算法

**按同一父节点下的键配对子项，用栈比较两棵菜单树**

兄弟节点换顺序不算修改。按键对齐后，新旧都有的节点只比较值和启用状态，只有新菜单有的算新增。旧节点消失按软删除理解，原已停用的节点不重复计数，但仍要检查其后代。换父节点按示例代码在旧位置删除、在新位置新增。

设新旧树分别有 n、m 个节点。键比较按常数计，每个子节点只参与一次配对，平均时间 O(n + m)，显式栈及临时索引空间 O(n + m)。

## 伪代码

```text
把新旧根组成一对压栈，修改数置零
每次弹出一对节点
    两边都空就略过，只有新节点就计一次新增
    只有旧节点时，原来启用才计一次停用
    两边都有时，键、值或启用状态有差异就计一次
    用新节点的非空子项建立「键 → 子项」的表，节点缺失则用空表
    逐个取旧子项，按键从表中取走配对项，找不到则配空值，一起压栈
    表中剩余的每个子项与空旧节点配对压栈
栈空后返回总修改数
```

## Solution

```java
import java.util.*;

class Solution {
    static class Node {
        String key;
        int value;
        boolean isActive;
        List<Node> children = new ArrayList<>();

        public Node(String key, int value, boolean isActive) {
            this.key = key;
            this.value = value;
            this.isActive = isActive;
        }

        public boolean equals(Node node) {
            return node != null && key.equals(node.key) && value == node.value
                && isActive == node.isActive;
        }

        public String toString() {
            return key;
        }
    }

    private record Pair(Node before, Node after) {}

    public int getModifiedItems(Node oldMenu, Node newMenu) {
        int changes = 0;
        Deque<Pair> pending = new ArrayDeque<>();
        pending.push(new Pair(oldMenu, newMenu));
        while (!pending.isEmpty()) {
            Pair pair = pending.pop();
            Node oldNode = pair.before(), newNode = pair.after();
            if (oldNode == null) {
                if (newNode == null) continue;
                changes++;
            } else if (newNode == null) {
                if (oldNode.isActive) changes++;
            } else if (!oldNode.equals(newNode)) {
                changes++;
            }

            Map<String, Node> unmatched = new HashMap<>();
            if (newNode != null) {
                for (Node child : newNode.children) {
                    if (child != null) unmatched.put(child.key, child);
                }
            }
            if (oldNode != null) {
                for (Node child : oldNode.children) {
                    if (child != null) pending.push(new Pair(child, unmatched.remove(child.key)));
                }
            }
            for (Node child : unmatched.values()) pending.push(new Pair(null, child));
        }
        return changes;
    }
}
```
