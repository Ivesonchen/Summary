# Recover Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/recover-binary-search-tree/> |

## Problem

Given a Binary Search Tree with only two nodes swapped. Try to find them and recover the binary search tree.

**Input**

```text
                4
              /   \
             2      6
            / \    / \
           1   5  3   7

Output:            4
                  /  \
                 2    6
               /  \   / \
               1  3   5  7
```

- https://leetcode.com/problems/recover-binary-search-tree/

## 推荐算法

**中序找出第一次下降的前项和最后一次下降的后项**

正常的搜索树按中序访问时键值递增。交换两个相邻键只会出现一次下降，交换两个不相邻键则会出现两次。第一次下降时前一个键过大，最后一次下降时后一个键过小。遍历完再交换这两个值，树的连接关系不变。

时间 O(n)，中序栈空间 O(h)，h 是树高。除栈外只需保存几个节点引用。

## 伪代码

```text
前一个节点、过大节点、过小节点都设为空
从根开始，只要还有当前节点或栈中还有节点：
    先沿左链压栈，再弹出下一个中序节点
    若前一个节点存在且键大于刚弹出的键：
        若这是第一次下降，就将前一个节点记为过大节点
        每次都把刚弹出的节点记为过小节点
    更新前一个节点，转向刚弹出节点的右子树
若找到下降，交换过大节点和过小节点的键
返回原根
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
	public TreeNode recover(TreeNode root) {
		Deque<TreeNode> stack = new ArrayDeque<>();
		TreeNode previous = null, large = null, small = null;
		TreeNode node = root;
		while (node != null || !stack.isEmpty()) {
			while (node != null) {
				stack.push(node);
				node = node.left;
			}
			node = stack.pop();
			if (previous != null && previous.key > node.key) {
				if (large == null) large = previous;
				small = node;
			}
			previous = node;
			node = node.right;
		}
		if (large != null) {
			int temp = large.key;
			large.key = small.key;
			small.key = temp;
		}
		return root;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode recover(TreeNode root) {
      // Write your solution here
      Stack<TreeNode> stack = new Stack<>();
      TreeNode first = null;
      TreeNode second = null;
  
      TreeNode cur = root;
  
      TreeNode pre = null;
  
      while(!stack.isEmpty() || cur != null){
        while(cur != null){
          stack.push(cur);
          cur = cur.left;
        }
  
        cur = stack.pop();
  
        if(pre != null && cur.key < pre.key){
          second = cur;
  
          if(first == null) first = pre;
        }
        pre = cur;
        cur = cur.right;
      }
  
      int temp = first.key;
      first.key = second.key;
      second.key = temp;
  
      return root;
    }
  }
```
