# Search Autocomplete System

## Problem

连续输入字符时返回当前前缀下最多三条历史句子，按频次降序，同频按字典序升序。输入 # 时记录这句话，清空输入并返回空列表。

## 推荐算法

**在前缀树的每个节点缓存最热的三句话**

输入一个字符只会把搜索范围缩小到一个子节点。提交句子时只有这句话的次数增加，所以每个相关前缀只需在原前三名和这句话之间重新排名。其他句子不可能突然进入前三。

普通字符平均时间 O(1)，提交长度 L 的句子最多比较 O(L) 组候选；计入长度最多 M 的字符串比较，提交平均时间 O(LM)。总空间 O(S)，S 是已存句子的总长度加当前输入长度。

## 伪代码

```text
用初始历史建立频次表和前缀树，让游标从根开始
记录句子时，累加它的次数，沿句子依次经过每个前缀：
    新建缺失的节点，把该句加入候选但不重复添加
    先按次数从高到低，再按字典序从小到大排列，只留前三名
输入普通字符时，追加到当前句子，让游标沿对应分支前进一步
    没有路径则返回空列表，否则返回该节点缓存的前三名副本
输入 # 时，把非空句子的次数加一，清空输入，让游标回到根并返回空列表
```

## Solution

```java
import java.util.*;

class AutocompleteSystem {
    private static class Node {
        Map<Character, Node> children = new HashMap<>();
        List<String> top = new ArrayList<>();
    }
    private final Node root = new Node();
    private Node cursor = root;
    private final Map<String, Integer> count = new HashMap<>();
    private final StringBuilder input = new StringBuilder();

    public AutocompleteSystem(String[] sentences, int[] times) {
        for (int i = 0; i < sentences.length; i++) add(sentences[i], times[i]);
    }

    private void add(String sentence, int times) {
        count.merge(sentence, times, Integer::sum);
        Node node = root;
        for (int i = 0; i < sentence.length(); i++) {
            node = node.children.computeIfAbsent(sentence.charAt(i), c -> new Node());
            if (!node.top.contains(sentence)) node.top.add(sentence);
            node.top.sort((a, b) -> {
                int byCount = Integer.compare(count.get(b), count.get(a));
                return byCount != 0 ? byCount : a.compareTo(b);
            });
            if (node.top.size() > 3) node.top.remove(3);
        }
    }

    public List<String> input(char c) {
        if (c == '#') {
            if (input.length() > 0) add(input.toString(), 1);
            input.setLength(0);
            cursor = root;
            return List.of();
        }
        input.append(c);
        if (cursor != null) cursor = cursor.children.get(c);
        return cursor == null ? List.of() : List.copyOf(cursor.top);
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
