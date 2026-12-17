# File System Directory Size Sum

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/696442b33b4797da7459a054/practice?questionId=696442bb3b4797da7459a055 |

## Problem

A company's application uses a virtual file system represented as a tree of file entries. Each entry is an instance of the class `FileEntry`, which can be either a file or a directory:

* A **file** has a non-negative integer size.
* A **directory** contains a list of child `FileEntry` objects, which may themselves be files or directories.


```java
/* This is a provided API class. */
class FileEntry {

    String name; // The name of the file or directory
}

class File extends FileEntry {

    int size; // A non-negative integer representing the file size
}

class Directory extends FileEntry {

    List<FileEntry> entries;
}

class FileSystem {

    FileEntry root;

    FileSystem(List<String> dirs, List<Object[]> files, List<String[]> edges, String root)
}

```
Implement a function `getTotalSize` that computes the total size of files for a given file system entry.

**Constraints:**
- 1 ≤ `file.size` ≤ `$$10^9$$`
- 0 ≤ total number of files < `$$10^6$$`
- All file and directory objects are created and registered in advance.
- Each file or directory can be uniquely identified by its `name`.

**Example 1:**

> **Input:** filePath = "a.txt"
> **Output:** 7
> **Explanation:** The name refers to a single file with size 7, so the total size is 7.
> ```
>root
>|── a.txt (size = 7)
> ```

**Example 2:**
> **Input:** filePath = "root2"
> **Output:** 30
> **Explanation:** The entry "root2" refers to a directory containing two files, f1 and f2. Their sizes are 10 and 15 respectively, so the total size is 10 + 20 = 30.
> ```
>root2
>├── f1 (size = 10)
>└── f2 (size = 20)
> ```

**Example 3:**
> **Input:** filePath = "root3"
> **Output:** 20
> ```
> root3
> └── sub
>     ├── a (size = 5)
>     └── b (size = 15)
> ```

## 推荐算法

**在虚拟目录树中按名称定位，再遍历目标子树累加文件大小**

目录本身不占题目所计的文件大小，空目录贡献零。名称唯一，所以从根找到目标后只遍历它的后代。用长整数累加，示例二按树中 10 和 20 得到 30。超出 int 的结果由 getTotalSizeLong 返回，原整数接口会明确报溢出。

设虚拟树有 n 个节点，查询前定位检查 a 个节点，目标子树有 b 个节点。建树平均时间 O(n)，查询时间 O(a + b)，树和遍历队列的空间上界为 O(n)。

## 伪代码

```text
把文件和目录按名称登记，按给出的父子关系把子项挂到目录下
从指定根开始，用队列逐层找名称等于查询值的节点
    若队列耗尽仍找不到，抛出路径不存在的异常
把目标单独入队，64 位总大小置零
    每次取出一项，若是文件则加上它的大小
    若是目录则把所有直接子项放入队尾
返回总大小；调用原整数接口时检查转换范围
```

## Solution

```java
import java.util.*;

abstract class FileEntry {
    String name;
    public FileEntry(String name) {
        this.name = name;
    }
}

class File extends FileEntry {
    int size;
    public File(String name, int size) {
        super(name);
        this.size = size;
    }
}

class Directory extends FileEntry {
    List<FileEntry> entries;
    public Directory(String name, List<FileEntry> entries) {
        super(name);
        this.entries = entries;
    }
}

class FileSystem {
    FileEntry root;

    public FileSystem(List<String> dirs, List<List<Object>> files,
                      List<List<String>> edges, String root) {
        Map<String, FileEntry> nodes = new HashMap<>();
        for (String name : dirs) nodes.put(name, new Directory(name, new ArrayList<>()));
        for (List<Object> data : files) {
            String name = (String) data.get(0);
            nodes.put(name, new File(name, (Integer) data.get(1)));
        }
        for (List<String> edge : edges) {
            if (!(nodes.get(edge.get(0)) instanceof Directory parent)) {
                throw new IllegalArgumentException("Parent must be directory");
            }
            parent.entries.add(nodes.get(edge.get(1)));
        }
        this.root = nodes.get(root);
        if (this.root == null) throw new IllegalArgumentException("Root not found");
    }

    public FileEntry findNode(FileEntry node, String filePath) {
        Deque<FileEntry> todo = new ArrayDeque<>();
        todo.push(node);
        while (!todo.isEmpty()) {
            FileEntry entry = todo.pop();
            if (entry.name.equals(filePath)) return entry;
            if (entry instanceof Directory dir) todo.addAll(dir.entries);
        }
        return null;
    }

    private long subtreeSize(FileEntry node) {
        long total = 0;
        Deque<FileEntry> todo = new ArrayDeque<>();
        todo.add(node);
        while (!todo.isEmpty()) {
            FileEntry entry = todo.remove();
            if (entry instanceof File file) total += file.size;
            else todo.addAll(((Directory) entry).entries);
        }
        return total;
    }

    public long getTotalSizeLong(String filePath) {
        FileEntry target = findNode(root, filePath);
        if (target == null) throw new IllegalArgumentException("Path not found");
        return subtreeSize(target);
    }

    public int getTotalSize(String filePath) {
        return Math.toIntExact(getTotalSizeLong(filePath));
    }

    public int computeSubtreeSize(FileEntry node) {
        return Math.toIntExact(subtreeSize(node));
    }
}
```
