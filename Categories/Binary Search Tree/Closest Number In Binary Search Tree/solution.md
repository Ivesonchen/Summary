# Closest Number In Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

In a binary search tree, find the node containing the closest number to the given target number.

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

**沿目标的搜索路径保留目前最近的键**

若当前键小于目标，左边的键只会更小、更远，比较当前键后就可以只看右边。大于目标时同理。距离相等时保留先遇到的键。先转成 long 再相减，避免两个极端整数的差溢出。

时间 O(h)，额外空间 O(1)，h 是树高。

## 伪代码

```text
用非空根的键初始化最佳值，从根开始查找
当前节点非空时：
    若当前键与目标的绝对差更小，更新最佳值
    若当前键恰好命中，返回当前键
    若当前键较小就向右走，否则向左走
走到空位置时返回最佳值
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int closest(TreeNode root, int target) {
		int best = root.key;
		TreeNode node = root;
		while (node != null) {
			if (Math.abs((long) node.key - target) < Math.abs((long) best - target)) {
				best = node.key;
			}
			if (node.key == target) return node.key;
			node = node.key < target ? node.right : node.left;
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int closest(TreeNode root, int target) {
      // Write your solution here
      int res = root.key;
      TreeNode cur = root;

      while(cur != null){
        int value = cur.key;
        if(Math.abs(value - target) < Math.abs(res - target)){
          res = value;
        }

        if(value < target){
          cur = cur.right;
        } else if(value > target){
          cur = cur.left;
        } else {
          return value;
        }
      }

      return res;
    }
}

public class Solution {
    public int closest(TreeNode root, int target) {
      // Write your solution here
      int high = Integer.MAX_VALUE;
      int low = Integer.MIN_VALUE;
  
      TreeNode cur = root;
  
      while(cur != null){
        int value = cur.key;
  
        if(value < target){
          low = Math.max(low, value);
          cur = cur.right;
        } else if(value > target){
          high = Math.min(high, value);
          cur = cur.left;
        } else {
          return value;
        }
      }
      if(high == Integer.MAX_VALUE) return low;
      if(low == Integer.MIN_VALUE) return high;
  
      if(high - target > target - low){
        return low;
      } else {
        return high;
      }
    }
}
```
