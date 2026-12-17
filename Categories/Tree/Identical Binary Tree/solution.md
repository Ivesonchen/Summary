# Identical Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Check if two given binary trees are identical. Identical means the equal valued keys are at the same position in the two binary trees.

**Examples**

```text
        5
      /    \
    3        8
```

- and

```text
        5
      /    \
    3        8
```

- are identical trees.

## 推荐算法

**让两棵树沿相同的方向同步遍历**

从各自的根出发，走同一串左右方向，就到达要比较的两个位置。即使两棵树的前序值序列相同，一个位置有节点而另一个没有，也不能算相同。

两树大小为 m、n，树高为 h₁、h₂。最坏时间 O(1 + min(m, n))，递归栈空间 O(1 + min(h₁, h₂))。

## 伪代码

```text
比较两个根所在的位置：
    如果两边都空，返回真
    如果只有一边空，或者值不同，返回假
    递归比较两个左孩子，若不同，返回假
    再比较两个右孩子，把结果返回给上一层
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean isIdentical(TreeNode one, TreeNode two) {
		if (one == null && two == null) return true;
		if (one == null || two == null || one.key != two.key) return false;
		return isIdentical(one.left, two.left) && isIdentical(one.right, two.right);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isIdentical(TreeNode one, TreeNode two) {
      // Write your solution here
  
      if(one == null && two == null) return true;
      if(one == null || two == null) return false;
  
      return one.key == two.key && isIdentical(one.left, two.left) && isIdentical(one.right, two.right); 
    }
  }

  /**
   * check if they are exactly same
   * means same value on same position
   */
```
