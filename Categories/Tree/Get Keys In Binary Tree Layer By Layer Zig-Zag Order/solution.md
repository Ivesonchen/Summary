# Get Keys In Binary Tree Layer By Layer Zig-Zag Order

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 3 - Hard |

## Problem

Get the list of keys in a given binary tree layer by layer in zig-zag order.

**Examples**

```text
        5
      /    \
    3        8
  /   \        \
 1     4        11

the result is [5, 3, 8, 11, 4, 1]
```

**Corner Cases**

- What if the binary tree is null? Return an empty list in this case.
- How is the binary tree represented?

- We use the level order traversal sequence with a special symbol "#" denoting the null node.

- For Example:

```text
The sequence [1, 2, 3, #, #, 4] represents the following binary tree:

    1
  /   \
 2     3
      /
    4
```

## 推荐算法

**按正常层序入队，交替反转每层的输出**

按题例，根的下一层输出 3、8，再下一层输出 11、4、1。把根记作第 0 层，只反转偶数层的值。入队顺序始终是左、右，改变本层的读法不会打乱下一层。所有值接成一个列表。

时间 O(n)，每层至多反转一次。队列和本层列表共占 O(w) 辅助空间，输出占 O(n)，w 是最大层宽。

## 伪代码

```text
若树为空，返回空列表
根入队，层号 ← 0，结果 ← 空列表
队列非空时：
    记下队长，按这个数量出队，将键依次写入本层列表
    每次出队时，按左、右顺序把存在的孩子加入队尾
    若层号为偶数，反转本层列表
    把本层的所有键依次追加到结果，层号加一
返回结果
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
	public List<Integer> zigZag(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		if (root == null) return result;
		Queue<TreeNode> queue = new ArrayDeque<>();
		queue.add(root);
		int depth = 0;
		while (!queue.isEmpty()) {
			int size = queue.size();
			List<Integer> level = new ArrayList<>(size);
			for (int i = 0; i < size; i++) {
				TreeNode node = queue.remove();
				level.add(node.key);
				if (node.left != null) queue.add(node.left);
				if (node.right != null) queue.add(node.right);
			}
			if (depth % 2 == 0) Collections.reverse(level);
			result.addAll(level);
			depth++;
		}
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
有点蠢   逻辑很难捋清楚
```

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> zigZag(TreeNode root) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
  
      if(root == null) return res;
  
      Deque<TreeNode> dq = new LinkedList<>();
      dq.offerLast(root);
  
      boolean direction = false;  // false means left, true means right
  
      while(!dq.isEmpty()){
        List<Integer> temp = new ArrayList<>();
        int size = dq.size();
        for(int i = 0; i < size; i ++){
          TreeNode cur = new TreeNode(-1);
          if(direction) cur = dq.pollLast();
          else cur = dq.pollFirst();
  
          temp.add(cur.key);
          if(direction){
            if(cur.left != null) dq.offerFirst(cur.left);
            if(cur.right != null) dq.offerFirst(cur.right);
          } else {
            if(cur.right != null) dq.offerLast(cur.right);
            if(cur.left != null) dq.offerLast(cur.left); 
          }
        }
        direction = direction ? false : true;
        res.addAll(temp);
      }
      return res;
    }
  }
```
