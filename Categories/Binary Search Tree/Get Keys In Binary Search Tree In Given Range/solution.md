# Get Keys In Binary Search Tree In Given Range

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 2 - Medium |

## Problem

```text
Get the list of keys in a given binary search tree in a given range[min, max] in ascending order, both min and max are inclusive.
```

**Examples**

```text
        5

      /    \

    3        8

  /   \        \

 1     4        11

get the keys in [2, 5] in ascending order, result is  [3, 4, 5]
```

**Corner Cases**

- What if there are no keys in the given range? Return an empty list in this case.

## 推荐算法

**按中序输出闭区间内的键，跳过不可能命中的子树**

若当前键已经等于下界，左子树就全在区间外，但当前键仍要输出。上界和右子树同理。因此决定是否递归时用严格比较，决定是否收录时包含等号。先左后根再右，自然得到升序。

设 h 为树高，k 为命中数。时间 O(h + k)，除结果外只需检查两条边界路径。递归栈空间 O(h)，输出占 O(k)。

## 伪代码

```text
准备空列表，若下界大于上界，直接返回空列表
收集(节点)：
    若为空，结束
    若当前键大于下界，先收集左子树
    若下界 ≤ 当前键 ≤ 上界，把键追加到结果
    若当前键小于上界，再收集右子树
从根开始收集，返回结果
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
	public List<Integer> getRange(TreeNode root, int min, int max) {
		List<Integer> keys = new ArrayList<>();
		if (min <= max) collect(root, min, max, keys);
		return keys;
	}

	private void collect(TreeNode node, int min, int max, List<Integer> keys) {
		if (node == null) return;
		if (node.key > min) collect(node.left, min, max, keys);
		if (min <= node.key && node.key <= max) keys.add(node.key);
		if (node.key < max) collect(node.right, min, max, keys);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> getRange(TreeNode root, int min, int max) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
  
      helper(root, min, max, res);
      return res;
    }
  
    public void helper(TreeNode cur, int min, int max, List<Integer> res){
      if(cur == null) return;
      if(cur.key > min){                // 以这个条件 避免进入不必要的递归
        helper(cur.left, min, max, res);
      }
  
      if(cur.key >= min && cur.key <= max){
        res.add(cur.key);
      }
      if(cur.key < max){
        helper(cur.right, min, max, res);
      }
    }
}
```
