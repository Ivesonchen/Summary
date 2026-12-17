# Largest Number Smaller In Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

In a binary search tree, find the node containing the largest number smaller than the given target number.

If there is no such number, return -2^31.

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

- largest number smaller than 1 is Integer.MIN_VALUE(Java) or INT_MIN(c++)

- largest number smaller than 10 is 6

- largest number smaller than 6 is 5

## 推荐算法

**只记录严格小于目标的键，再往右找更大的候选**

当前键小于目标时，它比左子树所有键都合适。记住它，再到右子树试着改进。当前键等于目标也不能选，此时和大于目标一样，只能去左边找。

时间 O(h)，额外空间 O(1)，h 是树高。没有合法候选时返回 Integer.MIN_VALUE。

## 伪代码

```text
候选 ← Integer.MIN_VALUE，当前节点 ← 根
沿树向下，直到当前节点为空：
    若当前键严格小于目标：
        用当前键替换候选，移到右孩子
    否则移到左孩子，不更新候选
返回候选
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int largestSmaller(TreeNode root, int target) {
		int best = Integer.MIN_VALUE;
		TreeNode node = root;
		while (node != null) {
			if (node.key < target) {
				best = node.key;
				node = node.right;
			} else {
				node = node.left;
			}
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int largestSmaller(TreeNode root, int target) {
      // Write your solution here
      int res = Integer.MIN_VALUE;
  
      TreeNode cur = root;
  
      while(cur != null){
        int value = cur.key;
  
        if(value < target){
          res = Math.max(res, value);
          cur = cur.right;
        } else if(value >= target){
          cur = cur.left;
        }
      }
  
      return res;
    }
  }
```
