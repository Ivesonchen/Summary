# Check If Binary Tree Is Completed

| Field | Value |
| --- | --- |
| Category | Tree |
| Source | <https://leetcode.com/problems/check-completeness-of-a-binary-tree/> |

## Problem

Check if a given binary tree is completed. A complete binary tree is one in which every level of the binary tree is completely filled except possibly the last level. Furthermore, all nodes are as far left as possible.

**Examples**

```text
        5
      /    \
    3        8
  /   \
1      4
```

- is completed.

```text
        5
      /    \
    3        8
  /   \        \
1      4        11
```

- is not completed.

**Corner Cases**

- What if the binary tree is null? Return true in this case. https://leetcode.com/problems/check-completeness-of-a-binary-tree/

## 推荐算法

**按层从左到右检查第一个空位之后有没有孩子**

完全二叉树的节点占满层序排列的前一段位置。一旦某个孩子位置为空，后续位置都必须为空，即使已经换层也不能重置标记。先查左再查右还能识别只有右孩子的节点。

时间 O(n)，队列空间 O(w)，w 是最大层宽。

## 伪代码

```text
若根为空，返回真
根入队，见过空位 ← 假
当队列非空：
    取出队首，依次检查它的左、右两个孩子位置：
        若位置为空，把见过空位设为真
        若位置非空但之前已有空位，返回假
        否则将这个孩子入队
遍历结束，返回真
```

## Solution

```java
import java.util.*;

class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean isCompleted(TreeNode root) {
		if (root == null) return true;
		Queue<TreeNode> queue = new ArrayDeque<>();
		queue.add(root);
		boolean gap = false;
		while (!queue.isEmpty()) {
			TreeNode node = queue.remove();
			for (TreeNode child : new TreeNode[] {node.left, node.right}) {
				if (child == null) {
					gap = true;
				} else if (gap) {
					return false;
				} else {
					queue.add(child);
				}
			}
		}
		return true;
	}
}
```

## 原有笔记与解法

### 原始笔记

Idea is if we do a level order traversal and we see a non emptyNode followed by an empty node, it isn't a complete binary tree.

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isCompleted(TreeNode root) {
      // Write your solution here
      if(root == null) return true;
  
      Queue<TreeNode> queue = new LinkedList<>();
      queue.offer(root);
  
      boolean seenEmpty = false;
      while(!queue.isEmpty()){
  
        TreeNode cur = queue.poll();
  
        if(cur == null) seenEmpty = true;
        else if(seenEmpty){
          return false;
        } else {
          queue.offer(cur.left);
          queue.offer(cur.right);
        }
      }
      return true;
    }
}
```
