# File System

## Problem

设计内存文件系统。ls 列出目录下的名称或文件自身的名字，mkdir 递归建目录，addContentToFile 创建文件或追加内容，readContentFromFile 读出全文。按题设，访问路径合法且文件和目录不重名。

## 推荐算法

**按路径分段建树，目录保留有序的子项**

路径中的每个名字只在当前目录内有意义。用一棵树共享相同的目录前缀，每个目录按名称排序，就可以直接按顺序列出子项。用独立的内容缓冲区区分文件与目录，即使文件为空也不会混淆。

路径长 L、最大目录宽度 d 时，定位时间 O(L log(d + 2))。列目录另需 O(子项数)，读写另计内容长度。空间为所有名称与内容的总长度加节点数。

## 伪代码

```text
根目录起初为空，每个节点按名字有序地保存子项
定位路径：从根开始，依次进入每个非空路径段
    只在创建模式下补建缺失的节点
创建目录只需以创建模式走完整条路径
追加文件时定位或创建末端节点，首次写入先创建内容缓冲区，再追加
读取文件时定位到节点并返回缓冲区全文
列目录时，文件只返回自己的名字，目录则返回排好序的直接子项名称
```

## Solution

```java
import java.util.*;

class FileSystem {
    private static class Node {
        final Map<String, Node> children = new TreeMap<>();
        StringBuilder content;
    }
    private final Node root = new Node();

    private Node locate(String path, boolean create) {
        Node node = root;
        for (String name : path.split("/")) {
            if (name.isEmpty()) continue;
            node = create ? node.children.computeIfAbsent(name, k -> new Node())
                          : node.children.get(name);
            if (node == null) throw new IllegalArgumentException(path);
        }
        return node;
    }

    public void mkdir(String path) {
        locate(path, true);
    }

    public void addContentToFile(String filePath, String content) {
        Node file = locate(filePath, true);
        if (file.content == null) file.content = new StringBuilder();
        file.content.append(content);
    }

    public String readContentFromFile(String filePath) {
        return locate(filePath, false).content.toString();
    }

    public List<String> ls(String path) {
        Node node = locate(path, false);
        if (node.content != null) return List.of(path.substring(path.lastIndexOf('/') + 1));
        return new ArrayList<>(node.children.keySet());
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
