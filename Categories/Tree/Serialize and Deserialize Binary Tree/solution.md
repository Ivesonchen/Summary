# Serialize and Deserialize Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Definition for a binary tree node.

```text
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}
```

## 推荐算法

**按前序写入节点和空位，再按同一顺序读回**

只有节点值无法区分缺左孩子和缺右孩子。沿用原格式，空树写成 none，每一项后面都写逗号。读到数值就要接着读完两棵子树，读到 none 就结束当前子树。每次解码都从新的迭代器开始。

设编码长 L，树高 h。编码和解码时间均为 O(L)，递归栈空间 O(h)。编码缓冲区和输出各占 O(L)，解码切分占 O(L)，还原的 n 个节点占 O(n)。

## 伪代码

```text
编码(节点)：
    若为空，写入 "none," 并返回
    写入节点值和逗号，依次编码左孩子和右孩子
对根编码，返回累积的字符串
解码时若输入为空，返回空树；否则按逗号切分并从头开始读
读子树()：
    取下一项，若为 "none" 就返回空
    用该整数建根，先读一棵子树接到左侧，再读一棵接到右侧
    返回根
返回第一次读子树的结果
```

## Solution

```java
import java.util.*;

class TreeNode {
	int val;
	TreeNode left, right;
	TreeNode(int val) { this.val = val; }
}

class Codec {
	public String serialize(TreeNode root) {
		StringBuilder out = new StringBuilder();
		write(root, out);
		return out.toString();
	}

	private void write(TreeNode node, StringBuilder out) {
		if (node == null) {
			out.append("none,");
			return;
		}
		out.append(node.val).append(',');
		write(node.left, out);
		write(node.right, out);
	}

	public TreeNode deserialize(String data) {
		if (data == null || data.isEmpty()) return null;
		return read(Arrays.asList(data.split(",")).iterator());
	}

	private TreeNode read(Iterator<String> tokens) {
		String token = tokens.next();
		if (token.equals("none")) return null;
		TreeNode node = new TreeNode(Integer.parseInt(token));
		node.left = read(tokens);
		node.right = read(tokens);
		return node;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Codec {
  // Encodes a tree to a single string.
  int index = 0;
  
  public String serialize(TreeNode root) {
      StringBuilder sb = new StringBuilder();
      dfs(root, sb);
      
      return sb.toString();
  }
  
  public void dfs(TreeNode cur, StringBuilder sb) {
      if(cur == null) {
          sb.append("none" + ",");
          return;
      }
      
      sb.append(cur.val + ",");
      dfs(cur.left, sb);
      dfs(cur.right, sb);
  }

  // Decodes your encoded data to tree.
  public TreeNode deserialize(String data) {
      String[] order = data.split(",");
      
      return helper(order);
  }
  
  public TreeNode helper(String[] order){
      String st = order[index];
      
      if(order[index].equals("none")) {
          index++;
          return null;
      }
      
      TreeNode cur = new TreeNode(Integer.valueOf(order[index]));
      index++;

      cur.left = helper(order);
      cur.right = helper(order);
      return cur;
  }
}
```
