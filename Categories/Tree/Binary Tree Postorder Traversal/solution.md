# Binary Tree Postorder Traversal

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

```text
       root
     左    右

post order:    左 右 root
```

## 推荐算法

**先按根、右、左遍历，再反转整个列表**

后序要求左子树在右子树之前，根最后出现。把这个顺序倒过来，恰好能在弹出根时立刻记录它。先压左孩子让右孩子先出栈，最后只反转一次，避免反复在数组开头插入。

时间 O(n)，辅助栈空间 O(h)，结果占 O(n)。h 是树高，反转直接在结果中完成。

## 伪代码

```text
根非空时把根压入空栈，结果初始为空
栈中还有节点时：
    弹出一个节点，把它的值写到结果末尾
    先压入非空的左孩子，再压入非空的右孩子
把得到的根、右、左序列原地反转
返回反转后的列表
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
	public List<Integer> postOrder(TreeNode root) {
		List<Integer> order = new ArrayList<>();
		Deque<TreeNode> stack = new ArrayDeque<>();
		if (root != null) stack.push(root);
		while (!stack.isEmpty()) {
			TreeNode node = stack.pop();
			order.add(node.key);
			if (node.left != null) stack.push(node.left);
			if (node.right != null) stack.push(node.right);
		}
		Collections.reverse(order);
		return order;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
树结构 从上往下走 注定了 先处理root那一层的数值   所以要用 addFirst
然后处理 右部分  到底    要使用stack
stack 处理     先入左部分   后入右部分
```

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> postOrder(TreeNode root) {
      // Write your solution here
  
      List<Integer> res = new ArrayList<>();
      if(root == null) return res;
  
      Deque<TreeNode> stack = new ArrayDeque<>();
      stack.push(root);
  
      while(!stack.isEmpty()) {
        TreeNode cur = stack.pop();
        res.add(0, cur.key);
  
        if(cur.left != null) {
          stack.push(cur.left);
        }
  
        if(cur.right != null) {
          stack.push(cur.right);
        }
      }
  
      return res;
    }
  }

/**
 * Stack
- 双stack的思想, 需要在图纸上画一画
- 原本需要的顺序是: 先leftChild, rightChild, currNode.
- 营造一个stack, reversely process: 先currNode, 再rightChild, 再leftChild
- 这样出来的结果是reverse的, 那么翻转一下就可以了.
- v1做的时候用了stack1, stack2, 因为根据这个双stack的思想而来
- v2简化, 可以放在一个stack里面, 每次record result 的时候: rst.add(0, item);

#### Recursive
trivial, 先加left recursively, 再加right recursively, 然后组成头部.
 */

 // Method2, Iterative, Option2: regular sequence add to stack: add curr, right, left
// only process curr if its children is processed
class Solution {
  public List<Integer> postorderTraversal(TreeNode root) {
      List<Integer> rst = new ArrayList<>();
      if (root == null) return rst;
      Stack<TreeNode> stack = new Stack<>();
      Set<TreeNode> set = new HashSet<>();
      stack.push(root);
      
      while (!stack.isEmpty()) {
          TreeNode node = stack.peek();
          if (validate(set, node)) {
              stack.pop();
              rst.add(node.val);
              set.add(node);
              continue;
          }
          if (node.right != null) stack.push(node.right);
          if (node.left != null) stack.push(node.left);
      }
      return rst;
  }
  
  private boolean validate(Set<TreeNode> set, TreeNode node) {
      if(node.left == null && node.right == null) return true;
      boolean left = set.contains(node.left), right = set.contains(node.right);
      if (left && right) return true;
      if ((node.left == null && right) || (node.right == null && left)) return true;
      return false;
  }
}
```
