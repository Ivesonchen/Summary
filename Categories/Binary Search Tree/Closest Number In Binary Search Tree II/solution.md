# Closest Number In Binary Search Tree II

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 2 - Medium |

## Problem

In a binary search tree, find k nodes containing the closest numbers to the given target number. return them in sorted array

**Assumptions**

- The given root is not null.
- There are no duplicate keys in the binary search tree.

**Examples**

```text
    5

  /    \

2      11

     /    \

    6     14
```

- closest number to 4 is 5

- closest number to 10 is 11

- closest number to 6 is 6

## 推荐算法

**从目标两侧依次取最近的键，用双端列表保持升序**

一个栈按降序提供不大于目标的键，另一个按升序提供大于目标的键。下一项一定是两个栈顶中更近的那个，等距优先小键。小侧取出的键越来越小，放在表头；大侧取出的键越来越大，放在表尾。这样结果按键升序，而不是按距离排列。

设 h 为树高，m 为实际取出的节点数。初始化和取数共用 O(h + m) 时间，两栈占 O(h) 辅助空间，输出占 O(m)。

## 伪代码

```text
建立小侧栈、大侧栈和空双端列表
从根沿查找路径向下：
    键不大于目标时，压入小侧栈并向右走；否则压入大侧栈并向左走
当结果不足 k 个且至少一个栈非空：
    若只有小侧可取，或两侧都有且目标不超过两个栈顶的中点：
        弹出小侧栈顶，键放入表头；从它的左孩子起沿右链压入小侧栈
    否则弹出大侧栈顶，键放入表尾；从它的右孩子起沿左链压入大侧栈
返回列表，k 非正时列表为空
```

## Solution

```java
import java.util.*;

class TreeNode {
	int val;
	TreeNode left, right;
	TreeNode(int val) { this.val = val; }
}

class Solution {
	public List<Integer> closestKValues(TreeNode root, double target, int k) {
		LinkedList<Integer> result = new LinkedList<>();
		Deque<TreeNode> lower = new ArrayDeque<>();
		Deque<TreeNode> upper = new ArrayDeque<>();
		TreeNode node = root;
		while (node != null) {
			if (node.val <= target) {
				lower.push(node);
				node = node.right;
			} else {
				upper.push(node);
				node = node.left;
			}
		}
		while (result.size() < k && (!lower.isEmpty() || !upper.isEmpty())) {
			if (upper.isEmpty() || (!lower.isEmpty()
					&& target <= ((long) lower.peek().val + upper.peek().val) / 2.0)) {
				TreeNode pick = lower.pop();
				result.addFirst(pick.val);
				for (node = pick.left; node != null; node = node.right) lower.push(node);
			} else {
				TreeNode pick = upper.pop();
				result.addLast(pick.val);
				for (node = pick.right; node != null; node = node.left) upper.push(node);
			}
		}
		return result;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public List<Integer> closestKValues(TreeNode root, double target, int k) {
        Stack<TreeNode> stack = new Stack<>();

        Queue<Integer> queue = new LinkedList<>();

        TreeNode cur = root;

        while(!stack.isEmpty() || cur != null){
          while(cur != null){
            stack.push(cur);
            cur = cur.left;
          }

          cur = stack.pop();

          if(queue.size() < k){
            queue.offer(cur.val);
          } else {
            if(Math.abs(queue.peek() - target) > Math.abs(cur.val - target)){
              queue.poll();
              queue.offer(cur.val);
            }
          }
          cur = cur.right;
        }
        

        return (List<Integer>) queue;
    }
}
```
