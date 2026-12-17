# Reconstruct Binary Search Tree With Level Order Traversal

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 3 - Hard |

## Problem

Given the levelorder traversal sequence of a binary search tree, reconstruct the original tree.

**Assumptions**

- The given sequence is not null
- There are no duplicate keys in the binary search tree

**Examples**

```text
levelorder traversal = {5, 3, 8, 1, 4, 11}
```

- the corresponding binary search tree is

```text
        5

      /    \

    3        8

  /   \        \

1      4        11
```

## 推荐算法

**把父节点和允许的键值范围一起入队，按层试填左右孩子**

层序省去了空孩子。队首父节点的两个孩子必须按先左后右的次序出现，而且受全部祖先的上下界限制。若下一键不符合某个位置的范围，这个位置就是空的。保留该键继续尝试下一个位置。

时间 O(n)，每个父节点最多检查两个位置。队列空间 O(w)，w 为最大层宽，输出树占 O(n)。

## 伪代码

```text
若层序为空，返回空
取首键建根，把根和覆盖全部 int 键的开区间入队
还有未读键时：
    出队得到父节点及范围 (下界, 上界)，记父键为 x
    若下一键位于 (下界, x)：
        消耗该键建左孩子，把左孩子与 (下界, x) 入队
    若仍有下一键且它位于 (x, 上界)：
        消耗该键建右孩子，把右孩子与 (x, 上界) 入队
返回根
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
	private record Parent(TreeNode node, long low, long high) {}

	public TreeNode reconstruct(int[] level) {
		if (level.length == 0) return null;
		TreeNode root = new TreeNode(level[0]);
		Queue<Parent> queue = new ArrayDeque<>();
		queue.add(new Parent(root, Long.MIN_VALUE, Long.MAX_VALUE));
		int i = 1;
		while (i < level.length) {
			Parent parent = queue.remove();
			TreeNode node = parent.node();
			if (parent.low() < level[i] && level[i] < node.key) {
				node.left = new TreeNode(level[i++]);
				queue.add(new Parent(node.left, parent.low(), node.key));
			}
			if (i < level.length && node.key < level[i] && level[i] < parent.high()) {
				node.right = new TreeNode(level[i++]);
				queue.add(new Parent(node.right, node.key, parent.high()));
			}
		}
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

DFS

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode reconstruct(int[] level) {
      // Write your solution here
      Queue<Integer> queue = new LinkedList<>();
  
      for(int i = 0; i < level.length; i++){
        queue.offer(level[i]);
      }
  
      return helper(queue);
    }
  
    public TreeNode helper(Queue<Integer> queue){
      if(queue.isEmpty()) return null;
  
      Queue<Integer> left = new LinkedList<>();
      Queue<Integer> right = new LinkedList<>();
  
      int val = queue.poll();
  
      for(Integer ele : queue){
        if(ele < val){
          left.offer(ele);
        } else {
          right.offer(ele);
        }
      }
  
      TreeNode root = new TreeNode(val);
  
      root.left = helper(left);
      root.right = helper(right);
  
      return root;
    }
  }
```
