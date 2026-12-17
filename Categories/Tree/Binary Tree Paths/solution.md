# Binary Tree Paths

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree, return all root-to-leaf paths from left to right.

For example, given the following binary tree:

```text
   1
 /   \
2     3
 \
  5
```

All root-to-leaf paths are:

```text
["1->2->5", "1->3"]
```

## 推荐算法

**先左后右枚举叶子，用同一段字符缓冲区维护路径**

每片叶子对应一条完整路径。进入节点时先记下字符串长度，退出时按这个长度截断，负数和多位数也能正确撤销。只在已有路径后插入箭头，首尾就不会多出分隔符。

设 L 是所有输出字符串的总长度，p 是叶子数，h 是树高。时间 O(n + L)，辅助空间 O(h + p)，包括栈、缓冲区和临时引用列表，输出占 O(L + p)。

## 伪代码

```text
准备空的路径字符串和空的结果列表
记录(节点)：
    为空时结束本次记录
    保存路径的原长度；若原长度大于 0，先追加 "->"
    追加当前节点值
    若是叶子，把此时的路径字符串存入结果
    否则先记录左子树，再记录右子树
    把路径截回原长度
从根开始记录，把结果按原顺序转为字符串数组并返回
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
	public String[] binaryTreePaths(TreeNode root) {
		List<String> paths = new ArrayList<>();
		visit(root, new StringBuilder(), paths);
		return paths.toArray(new String[0]);
	}

	private void visit(TreeNode node, StringBuilder path, List<String> paths) {
		if (node == null) return;
		int length = path.length();
		if (length > 0) path.append("->");
		path.append(node.key);
		if (node.left == null && node.right == null) {
			paths.add(path.toString());
		} else {
			visit(node.left, path, paths);
			visit(node.right, path, paths);
		}
		path.setLength(length);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String[] binaryTreePaths(TreeNode root) {
      // Write your solution here
      if(root == null) return new String[0];
      List<String> res = new ArrayList<>();
      
      StringBuilder sb = new StringBuilder();
      helper(res, sb, root);
      
      String[] re = new String[res.size()];
      for(int i = 0; i < res.size(); i++){
        re[i] = res.get(i);
      }
  
      return re;
    }
  
    public void helper(List<String> res, StringBuilder sb, TreeNode cur){
  
      int len = sb.length();
      sb.append(cur.key);
      if(cur.left == null && cur.right == null) {
        res.add(sb.toString());
      }
      sb.append("->");
      if(cur.left != null) helper(res, sb, cur.left);
      if(cur.right != null) helper(res, sb, cur.right);
      
      sb.setLength(len); //Backtrack
    }
  }
```
