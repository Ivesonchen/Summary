# Implement Trie

## Problem

实现小写英文字母的前缀树，支持插入单词、精确查询单词和查询前缀。

## 推荐算法

**前缀树，分开表示路径存在与单词结束**

公共前缀只需存一份。插入 apple 后，沿着 app 的路径可以走通，但并不代表已经插入过 app。因此每个节点还要记录是否有单词恰好在此结束。

词长为 L 时，插入和查询时间 O(L)。固定 26 个小写字母时，空间 O(P)，P 为不同前缀的数量。

## 伪代码

```text
从表示空前缀的根节点开始
插入：按字母向下走，缺少分支就创建，在最后一个节点标记单词结束
查找路径：逐字母沿已有分支前进，分支缺失就返回空
查询前缀时，只要求整条路径存在
查询完整单词时，还要求路径终点有结束标记
```

## Solution

```java
class Trie {
    private static class Node {
        Node[] children = new Node[26];
        boolean end;
    }
    private final Node root = new Node();

    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int k = word.charAt(i) - 'a';
            if (node.children[k] == null) node.children[k] = new Node();
            node = node.children[k];
        }
        node.end = true;
    }

    private Node find(String text) {
        Node node = root;
        for (int i = 0; i < text.length(); i++) {
            node = node.children[text.charAt(i) - 'a'];
            if (node == null) return null;
        }
        return node;
    }

    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.end;
    }

    public boolean startsWith(String prefix) { return find(prefix) != null; }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
