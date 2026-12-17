# Tree Iterator

## Problem

给定每个节点都带有正确 parent 指针的二叉树，根的 parent 为空。实现 hasNext 和 next，按中序返回节点。遍历结束后再调用 next 要抛出异常。

## 推荐算法

**利用父指针寻找中序后继**

中序遍历按左子树、根、右子树的顺序访问。若有右子树，下一个节点是其中最靠左的节点。否则要向上找到第一位“刚访问完它的左子树”的祖先。父指针代替了显式栈。

树高为 h。初始化和单次 next 最坏时间 O(h)，遍历整棵树共 O(n)，每步均摊 O(1)。额外空间 O(1)。

## 伪代码

```text
初始化：从根一路向左，得到第一个待返回节点
hasNext：判断待返回节点是否存在
next：若已结束则报错，否则记住当前节点
    若有右子树，就从右孩子一路向左，找到后继
    否则沿着“自己是右孩子”的边向上走
        停下时的父节点就是后继；没有父节点表示结束
    更新待返回节点，返回之前记住的节点
```

## Solution

```java
import java.util.*;

class Node {
    int value;
    Node left, right, parent;
    Node(int value) { this.value = value; }
}

class TreeIterator {
    private Node upcoming;

    public TreeIterator(Node root) { upcoming = leftmost(root); }

    private Node leftmost(Node node) {
        while (node != null && node.left != null) node = node.left;
        return node;
    }

    public boolean hasNext() { return upcoming != null; }

    public Node next() {
        if (!hasNext()) throw new NoSuchElementException();
        Node result = upcoming;
        if (result.right != null) {
            upcoming = leftmost(result.right);
        } else {
            Node cur = result;
            while (cur.parent != null && cur == cur.parent.right) cur = cur.parent;
            upcoming = cur.parent;
        }
        return result;
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
