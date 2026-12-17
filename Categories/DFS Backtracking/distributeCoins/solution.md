# distributeCoins

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Source | <https://leetcode.com/problems/distribute-coins-in-binary-tree/> |

## Problem

Given the root of a binary tree with N nodes, each node in the tree has node.val coins, and there are N coins total.

In one move, we may choose two adjacent nodes and move one coin from one node to another. (The move may be from parent to child, or from child to parent.)

Return the number of moves required to make every node have exactly one coin. https://leetcode.com/problems/distribute-coins-in-binary-tree/

## 推荐算法

**后序遍历，让每棵子树返回净余硬币和内部移动次数**

一棵子树与外界只有一条父边。子树多出或少了多少枚硬币，就至少有这么多枚要跨过这条边。先在子树内部平衡，再把净差交给父节点处理，恰好能达到这个下界。净差保留正负号，统计移动次数时才取绝对值。

每个节点访问一次，时间 O(N)。设树高为 h，递归栈和仍在使用的子树结果占 O(h) 额外空间。

## 伪代码

```text
统计(节点)：
    若节点为空，返回 (净余 0, 移动 0)
    分别统计左、右子树，得到 (L,左步数) 和 (R,右步数)
    净余 ← 节点硬币数 + L + R − 1
    移动 ← 左步数 + 右步数 + L 的绝对值 + R 的绝对值
    返回 (净余, 移动)
对根节点调用统计，返回其中的移动次数
```

## Solution

```java
class TreeNode {
    public int val;
    public TreeNode left, right;

    public TreeNode(int val) {
        this.val = val;
    }
}

class Solution {
    private record Balance(long excess, long moves) {}

    public int distributeCoins(TreeNode root) {
        return Math.toIntExact(count(root).moves);
    }

    private Balance count(TreeNode node) {
        if (node == null) return new Balance(0, 0);
        Balance left = count(node.left);
        Balance right = count(node.right);
        long excess = node.val + left.excess + right.excess - 1;
        long moves = left.moves + right.moves + Math.abs(left.excess) + Math.abs(right.excess);
        return new Balance(excess, moves);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    
    int steps = 0;
    public int distributeCoins(TreeNode root) {
        helper(root);
        
        return steps;
    }
    
    public int helper(TreeNode cur){
        if(cur == null) return 0;
        
        int left = helper(cur.left);
        int right = helper(cur.right);
        steps += Math.abs(left) + Math.abs(right);
        return cur.val + left + right -1;
    }
}
```
