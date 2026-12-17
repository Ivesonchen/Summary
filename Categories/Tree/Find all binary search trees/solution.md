# Find all binary search trees

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Given an integer n, generate all structurally unique BST's (binary search trees) that store values 1 ... n.

**Example**

- Input: 3

**Output**

```text
[
  [1,null,3,2],
  [3,2,null,1],
  [3,1,null,null,2],
  [2,1,3],
  [1,null,2,null,3]
]
```

**Explanation**

- The above output corresponds to the 5 unique BST's shown below:

```text
   1         3     3      2      1
    \       /     /      / \      \
     3     2     1      1   3      2
    /     /       \                 \
   2     1         2                 3
```

## 推荐算法

**按节点数枚举树形，再按中序给每棵树填入 1 到 n**

固定左子树的节点数后，右子树大小也就确定了。左右形状的每种配对都对应一种不同树形，空子树也算一种选择。每种形状只有一种递增的中序赋值。枚举时共享不变的形状，赋值时重新创建节点，这样改动一棵结果树不会影响另一棵。

令 Cₙ 为 n 个节点的不同树形数，即第 n 个卡特兰数。n 为正时，时间和输出空间均为 O(n·Cₙ)，各规模的形状表共占 O(Cₙ)，赋值时递归栈至多占 O(n)。

## 伪代码

```text
若 n 不为正，返回空列表
形状表[0] ← 仅含空树的一种选择
对大小 s 从 1 到 n：
    枚举左侧大小 a 从 0 到 s − 1，右侧大小 b ← s − 1 − a
        将形状表[a] 与形状表[b] 的每一对左右形状接到新根，放入形状表[s]
对形状表[n] 中的每种形状，把下一个键重设为 1，按以下规则建树：
    空形状返回空，否则先递归建左子树
    用下一个键创建根，键加一，再递归建右子树
    把两棵子树接回根并返回根
收集各次建树的根并返回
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
	private record Shape(Shape left, Shape right) {}

	public List<TreeNode> generateTrees(int n) {
		List<TreeNode> result = new ArrayList<>();
		if (n <= 0) return result;
		List<List<Shape>> shapes = new ArrayList<>();
		shapes.add(Collections.singletonList(null));
		for (int size = 1; size <= n; size++) {
			List<Shape> current = new ArrayList<>();
			for (int a = 0; a < size; a++) {
				int b = size - 1 - a;
				for (Shape left : shapes.get(a)) {
					for (Shape right : shapes.get(b)) {
						current.add(new Shape(left, right));
					}
				}
			}
			shapes.add(current);
		}
		for (Shape shape : shapes.get(n)) {
			result.add(label(shape, new int[] {1}));
		}
		return result;
	}

	private TreeNode label(Shape shape, int[] next) {
		if (shape == null) return null;
		TreeNode left = label(shape.left(), next);
		TreeNode root = new TreeNode(next[0]++);
		root.left = left;
		root.right = label(shape.right(), next);
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

I start by noting that 1..n is the in-order traversal for any BST with nodes 1 to n. So if I pick i-th node as my root, the left subtree will contain elements 1 to (i-1), and the right subtree will contain elements (i+1) to n. I use recursive calls to get back all possible trees for left and right subtrees and combine them in all possible ways with the root.

### 原始代码（仅供对照）

```java
class Solution {
    public List<TreeNode> generateTrees(int n) {
        if(n == 0) return new ArrayList<TreeNode>();
        return genTreeList(1, n);
    }
    
    public List<TreeNode> genTreeList(int start, int end) {
        List<TreeNode> list = new ArrayList<>();
        if(start > end) {
            list.add(null);
        }
        
        for(int i = start; i <= end; i ++){
            List<TreeNode> leftList = genTreeList(start, i - 1);
            List<TreeNode> rightList = genTreeList(i + 1, end);
            for(TreeNode left : leftList){
                for(TreeNode right : rightList){
                    TreeNode root = new TreeNode(i);
                    root.left = left;
                    root.right = right;
                    list.add(root);
                }
            }
        }
        return list;
    }
}
```
