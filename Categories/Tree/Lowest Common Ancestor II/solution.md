# Lowest Common Ancestor II

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given two nodes in a binary tree (with parent pointer available), find their lowest common ancestor.

**Assumptions**

- There is parent pointer for the nodes in the binary tree

- The given two nodes are not guaranteed to be in the binary tree

**Examples**

```text
        5
      /   \
     9     12
   /  \      \
  2    3      14
```

- The lowest common ancestor of 2 and 14 is 5

- The lowest common ancestor of 2 and 9 is 9

- The lowest common ancestor of 2 and 8 is null (8 is not in the tree)

- some node can be not in this tree;
- Parent node existing

## 推荐算法

**沿父指针核对所属的根，再对齐深度向上找交点**

从每个目标向上数到指定根的边数。若先遇到空指针，该目标不在这棵树里，即使两个目标在另一棵树中有公共祖先也得返回空。把较深的节点移到同一深度后，两者第一次重合的位置就是最近公共祖先。

两条父链走过的长度分别为 a、b。时间 O(a + b + 1)，额外空间 O(1)。

## 伪代码

```text
若指定根为空，返回空
分别从两个目标沿父指针走到指定根，记下深度 a 和 b
若任一条链到达根之前就变空，返回空
当 a 大于 b，令第一个节点上移一步，a 减一
当 b 大于 a，令第二个节点上移一步，b 减一
只要两个节点不是同一对象：
    两者同时移到各自的父节点
返回相遇的节点
```

## Solution

```java
class ParentTreeNode {
	int key;
	ParentTreeNode left, right, parent;
	ParentTreeNode(int key) { this.key = key; }
}

class Solution {
	public ParentTreeNode lowestCommonAncestorII(ParentTreeNode root,
	                                            ParentTreeNode a, ParentTreeNode b) {
		if (root == null) return null;
		int da = depth(a, root);
		int db = depth(b, root);
		if (da < 0 || db < 0) return null;
		while (da > db) {
			a = a.parent;
			da--;
		}
		while (db > da) {
			b = b.parent;
			db--;
		}
		while (a != b) {
			a = a.parent;
			b = b.parent;
		}
		return a;
	}

	private int depth(ParentTreeNode node, ParentTreeNode root) {
		int distance = 0;
		while (node != root) {
			if (node == null) return -1;
			node = node.parent;
			distance++;
		}
		return distance;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ParentTreeNode lowestCommonAncestorII(ParentTreeNode root,
                                    ParentTreeNode A,ParentTreeNode B) {
        if (root == null || (A == null && B == null)) {
            return null;
        } else if (A == null || B == null) {
            return A == null ? B : A;
        }
        //Populate listA, listB
        ArrayList<ParentTreeNode> listA = new ArrayList<ParentTreeNode>();
        ArrayList<ParentTreeNode> listB = new ArrayList<ParentTreeNode>();

        while (A != root) {
            listA.add(0, A);
            A = A.parent;
        }
        listA.add(0, A);
        while (B != root) {
            listB.add(0, B);
            B = B.parent;
        }
        listB.add(0, B);

        int size = listA.size() > listB.size() ? listB.size() : listA.size();

        for (int i = 0; i < size; i++) {
            if (listA.get(i) != listB.get(i)) {
                return listA.get(i).parent;
            }
        }

        return listA.get(size - 1);
    }
}

public class Solution {
    public TreeNodeP lowestCommonAncestor(TreeNodeP one, TreeNodeP two) {
      // Write your solution here.
      int height1 = getHeight(one);
      int height2 = getHeight(two);
  
      if(height1 > height2){
        int diff = height1 - height2;
        while(diff > 0){
          one = one.parent;
          diff--;
        }
      } else if(height1 < height2){
        int diff = height2 - height1;
        while(diff > 0){
          two = two.parent;
          diff--;
        }
      }
      while(one != null && two != null && one != two){
        one = one.parent;
        two = two.parent;
      }
      return one;
    }
  
    public int getHeight(TreeNodeP one){
      int result = 0;
      while(one != null){
        result++;
        one = one.parent;
      }
      return result;
    }
  }

 /**
  * 给一个Binary Tree root, 以及两个node A, B. 特点: node里面存了parent pointer. 找 lowest common ancestor

#### Hash Set
- 这个题有个奇葩的地方, 每个node还有一个parent, 所以可以自底向上.
- save visited in hashset. 第一个duplicate, 就是A B 的 lowest common ancestor

#### Save in lists
- 自底向上。利用parent往root方向返回
- 把所有parent存下来, 然后在两个list里面找最后一个 common node

#### 注意
- 无法从root去直接搜target node 而做成两个list. 因为根本不是Binary Search Tree！
*/
```
