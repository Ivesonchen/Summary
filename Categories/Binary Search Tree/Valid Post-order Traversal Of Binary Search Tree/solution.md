# Valid Post-order Traversal Of Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 3 - Hard |

## Problem

Given an array with integers, determine whether the array contains a valid postorder traversal sequence a BST.

**Assumptions**

- The given postorder traversal array is not null.

**Examples**

```text
{ 3, 5, 4 }  is valid
{ 3,  6,  2,  5,  4} is not valid
```

## 推荐算法

**倒读后序，用单调栈记录何时转入左子树**

倒读时按根、右、左访问。若新键比栈顶小，说明已经离开栈顶的右侧，可能还要退过好几个祖先。最后弹出的键就是接下来不能达到的上界。栈内从底到顶严格递增，碰到相等的键也要拒绝。

每个键至多进栈、出栈各一次，时间 O(n)，最坏栈空间 O(n)。

## 伪代码

```text
上界 ← 大于全部 int 键的值，栈初始为空
从数组末尾向前取每个键 x：
    若 x 大于或等于上界，返回假
    当栈非空且 x 小于栈顶：
        弹出栈顶，把弹出的键设为新上界
    若栈仍非空且栈顶等于 x，返回假
    把 x 压入栈中
所有键都通过检查，返回真，空序列也合法
```

## Solution

```java
import java.util.*;

class Solution {
	public boolean validPostOrder(int[] post) {
		long upper = Long.MAX_VALUE;
		Deque<Integer> stack = new ArrayDeque<>();
		for (int i = post.length - 1; i >= 0; i--) {
			int key = post[i];
			if (key >= upper) return false;
			while (!stack.isEmpty() && key < stack.peek()) {
				upper = stack.pop();
			}
			if (!stack.isEmpty() && key == stack.peek()) return false;
			stack.push(key);
		}
		return true;
	}
}
```

## 原有笔记与解法

### 原始笔记

We don't need to actually construct the BST. We don't need any Node class. We can modify the method to construct BST a little bit and recursively scan the whole array to check if it can be a valid BST postorder traversal. Detail steps:

```text
1, Use a private recursive helper method which takes three arguments: the array nodes[], int start, int end.
```

start and end set the current range of nodes in the array for current sub-tree. 2, In the helper method, if start<=end, that means this sub-tree is empty or has only one node, then it must be a valid BST. So directly return true.

```text
3, If start>end, first get the root value of current sub-tree which is the last node in current range, nodes[end]. Then traverse
back from nodes[end] to nodes[start] while i>=start && nodes[i]>nodes[end]. Then after the while loop, i will stay at the partition
```

point for the left and right sub-tree. In other words, i will be at the nearest node that is smaller than root, which is also the last node in left sub-tree.

```text
4, Then store the partition index i to another variable left and keep moving i to the left while i>=start && nodes[i]<nodes[end].
```

After the while loop, i should stay at the start-1 index. Because we just move i through all nodes belonging to left sub-tree. 5, Then check i to see if it is equal to start-1, if it's not, then we know there are values that don't satisfy BST, return false. 6, If i is equal to start-1, then for the current sub-tree, it could be a valid BST. So we recursively check for the left subtree and the right subtree. For left subtree: start = start, end = left For right subtree: start = left+1, end = end-1. 7, if both of left and right subtree are valid BST, return true. Otherwise, return false. Time complexity: O(nlogn)  Space complexity: O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean validPostOrder(int[] post) {
      // Write your solution here
      return helper(post, 0, post.length - 1);
    }
  
    public boolean helper(int[] post, int start, int end){
      if(end <= start) return true;
  
      int root = post[end];
      int i = end - 1;
      while(i >= start && post[i] > root) i--;
  
      int div = i;
  
      while(i >= start && post[i] < root) i--;
  
      if(i != start - 1) return false;
  
      return helper(post, start, div) && helper(post, div + 1, end - 1);
    }
  }
```
