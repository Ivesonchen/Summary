# Add And Search Word

## Problem

实现单词字典，支持添加小写英文单词。查询串中的点号匹配任意一个字母，必须完整匹配已添加的某个单词。

## 推荐算法

**前缀树配合按需分支的深度优先搜索**

普通字母决定下一步走哪条边，只有通配符才需要尝试多个分支。每次恰好消耗一个字符，模式用完时还要检查单词结束标记，避免把较长单词的前缀误判成答案。

插入长度 L 的词需 O(L) 时间。查询时间 O(V)，V 为实际访问的节点数，多个点号可能遍历整棵树。树空间 O(P)，P 为前缀数，递归空间 O(L)。

## 伪代码

```text
插入时逐字母创建缺失的路径，终点标记为完整单词
查找从根节点和模式的第 0 位开始：
    模式读完时，返回当前节点的结束标记
    若当前位是普通字母，只沿对应分支匹配下一位；没有这条边就失败
    若当前位是点号，尝试每一个存在的孩子
        只要某个孩子能匹配余下部分，立刻成功
    所有分支都失败才返回假
```

## Solution

```java
class WordDictionary {
    private static class Node {
        Node[] children = new Node[26];
        boolean end;
    }
    private final Node root = new Node();

    public void addWord(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int k = word.charAt(i) - 'a';
            if (node.children[k] == null) node.children[k] = new Node();
            node = node.children[k];
        }
        node.end = true;
    }

    public boolean search(String word) { return matches(root, word, 0); }

    private boolean matches(Node node, String word, int i) {
        if (i == word.length()) return node.end;
        char c = word.charAt(i);
        if (c != '.') {
            Node next = node.children[c - 'a'];
            return next != null && matches(next, word, i + 1);
        }
        for (Node next : node.children) {
            if (next != null && matches(next, word, i + 1)) return true;
        }
        return false;
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
