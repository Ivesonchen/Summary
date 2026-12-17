# Design Path Key Value Store

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | TRIE, STRING |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/678334c4d0faf7ec64cc3ad7/practice?questionId=678365c4d0faf7ec64cc3ad9 |

## Problem

Implement a hierarchical key-value store where each path follows a directory-like structure (e.g., `/a/b/c`). The store begins with a root path `/`, which always exists with a string value `"root"`. Operations include creating paths under existing parents, setting values on existing paths, retrieving values, and deleting leaf paths only (except the root).

Implement the `PathKeyValueStore` with the specified behaviors:

- `PathKeyValueStore()`: Initialize the hierarchical path key-value store.
- `String create(String path, String value)`: Creates a new key-value pair in the hierarchy.
    - The `path` must have a valid parent path that already exists.
    - The `path` must not already exist.
    - For a successful operation, return the key; otherwise, return an empty string.

- `String set(String path, String value)`: Updates the value associated with an existing path.
    - The `path` must already exist.
    - For a successful operation, return the key; otherwise, return an empty string.

- `String get(String path)`: Retrieves the value associated with the specified `path`.
    - The `path` must already exist.
    - For a successful operation, return the value; otherwise, return an empty string.

- `String remove(String path)`: Removes the specified `path` if it has no children.
    - The `path` must already exist.
    - The `path` must have no children to be removed.
    - The root path `/` cannot be removed.
    - For a successful operation, return the key; otherwise, return an empty string.

**Note:**

1. The root path `/` always exists and its value is initialized to `"root"`.
2. Path keys are case-sensitive and unique.

**Constraints:**
- All path strings are valid and follow the hierarchical format.
- Operations must be optimized for efficiency.

**Example 1:**
> **Input:**
> ["PathKeyValueStore", "create", "create", "create", "get", "create", "set", "get", "remove", "remove", "remove"]
>
> [[], ["/foo", "foo"], ["/foo/bar/quz", "quz"], ["/foo/bar", "bar"], ["/foo/bar"], ["/foo/bar/quz", "quz"], ["/foo/bar", "bar2"], ["/foo/bar"], ["/"], ["/foo"], ["/foo/bar/quz"]]
>
>**Output:**
> [null, "/foo", "", "/foo/bar", "bar", "/foo/bar/quz", "/foo/bar", "bar2", "", "", "/foo/bar/quz"]
>
> **Explanation:**
> - `PathKeyValueStore store = new PathKeyValueStore();`
> - `store.create("/foo", "foo");` // Returns "/foo".
> - `store.create("/foo/bar/quz", "quz");` // Returns "" because parent "/foo/bar" doesn’t exist.
> - `store.create("/foo/bar", "bar");` // Returns "/foo/bar".
> - `store.get("/foo/bar");` // Returns "bar".
> - `store.create("/foo/bar/quz", "quz");` // Returns "/foo/bar/quz".
> - `store.set("/foo/bar", "bar2");` Returns "/foo/bar".
> - `store.get("/foo/bar");` // Returns "bar2".
> - `store.remove("/");` // Returns "" because the root cannot be removed.
> - `store.remove("/foo");` // Returns "" because "/foo" is not a leaf path.
> - `store.remove("/foo/bar/quz");` // Returns "/foo/bar/quz".

## 推荐算法

**按路径分段建树，每个节点用哈希表索引直接子节点**

路径的最后一段是否存在、上一级是否存在，是两个不同的问题。创建和删除时停在父节点，就能检查同名子项并只改一条连接。读取或改值则要走完整条路径。名字区分大小写。

设一次路径长 L，已有节点名称和保存的值共占 S 个字符，共 n 个节点。各操作平均时间 O(L)，拆分路径临时空间 O(L)，树的总空间 O(n + S)。

## 伪代码

```text
建立根节点 /，初值为 root，每个节点保存值和直接子节点表
从根按路径各段向下查找，若所需节点缺失，操作返回空字符串
创建时只走到父节点，目标不能是根，末段不能已存在
    在父节点下加入带给定值的新节点，返回完整路径
读取时走到目标节点，返回其值；设置时改写该值，返回完整路径
删除时拒绝根路径，找到父节点并检查末段
    仅当目标存在且没有子节点才移除它并返回完整路径
其他未满足条件的操作均返回空字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class PathNode {
    String value;
    Map<String, PathNode> children;

    PathNode(String value) {
        this.value = value;
        this.children = new HashMap<>();
    }
}

class PathKeyValueStore {
    private PathNode root;

    public PathKeyValueStore() {
        root = new PathNode("root"); // Initialize the root path '/'
    }

    public String create(String path, String value) {
        if (path.equals("/") || path.isEmpty()) return "";

        String[] parts = path.split("/");
        PathNode current = root;
        for (int i = 1; i < parts.length - 1; i++) {
            if (!current.children.containsKey(parts[i])) {
                return "";
            }
            current = current.children.get(parts[i]);
        }

        String lastPart = parts[parts.length - 1];
        if (current.children.containsKey(lastPart)) {
            return "";
        }

        current.children.put(lastPart, new PathNode(value));
        return path;
    }

    public String set(String path, String value) {
        PathNode node = getNode(path);
        if (node == null) return "";
        node.value = value;
        return path;
    }

    public String get(String path) {
        PathNode node = getNode(path);
        if (node == null) return "";
        return node.value;
    }

    public String remove(String path) {
        if (path.equals("/") || path.isEmpty()) return "";

        String[] parts = path.split("/");
        PathNode current = root;
        for (int i = 1; i < parts.length - 1; i++) {
            if (!current.children.containsKey(parts[i])) {
                return "";
            }
            current = current.children.get(parts[i]);
        }
        String lastPart = parts[parts.length - 1];

        if (!current.children.containsKey(lastPart)) {
            return "";
        }

        PathNode target = current.children.get(lastPart);
        if (!target.children.isEmpty()) {
            return "";
        }

        current.children.remove(lastPart);
        return path;
    }

    private PathNode getNode(String path) {
        if (path.equals("/")) return root;

        String[] parts = path.split("/");
        PathNode current = root;
        for (int i = 1; i < parts.length; i++) {
            if (!current.children.containsKey(parts[i])) {
                return null;
            }
            current = current.children.get(parts[i]);
        }
        return current;
    }
}
```

## Signature

```java
public String create(String path, String value)
public String set(String path, String value)
public String get(String path)
public String remove(String path)
```

## Test cases

**Case 1**

```
# PathKeyValueStore
Expected: null
# create
Input:    path = "/foo"
Input:    value = "foo"
Expected: "/foo"
# create
Input:    path = "/foo/bar/quz"
Input:    value = "quz"
Expected: ""
# create
Input:    path = "/foo/bar"
Input:    value = "bar"
Expected: "/foo/bar"
# get
Input:    path = "/foo/bar"
Expected: "bar"
# create
Input:    path = "/foo/bar/quz"
Input:    value = "quz"
Expected: "/foo/bar/quz"
# set
Input:    path = "/foo/bar"
Input:    value = "bar2"
Expected: "/foo/bar"
# get
Input:    path = "/foo/bar"
Expected: "bar2"
# remove
Input:    path = "/"
Expected: ""
# remove
Input:    path = "/foo"
Expected: ""
# remove
Input:    path = "/foo/bar/quz"
Expected: "/foo/bar/quz"
```

**Case 2**

```
# PathKeyValueStore
Expected: null
# create
Input:    path = "/a"
Input:    value = "a1"
Expected: "/a"
# create
Input:    path = "/a/b"
Input:    value = "b1"
Expected: "/a/b"
# set
Input:    path = "/a/c"
Input:    value = "c1"
Expected: ""
# remove
Input:    path = "/a/b"
Expected: "/a/b"
# get
Input:    path = "/a/b"
Expected: ""
# create
Input:    path = "/a/b"
Input:    value = "b2"
Expected: "/a/b"
# create
Input:    path = "/a/c"
Input:    value = "c2"
Expected: "/a/c"
# set
Input:    path = "/a/b"
Input:    value = "b3"
Expected: "/a/b"
# get
Input:    path = "/a/c"
Expected: "c2"
# get
Input:    path = "/a/b"
Expected: "b3"
```

**Case 3**

```
# PathKeyValueStore
Expected: null
# create
Input:    path = "/x/y/z"
Input:    value = "Z"
Expected: ""
# create
Input:    path = "/x"
Input:    value = "X"
Expected: "/x"
# create
Input:    path = "/x/y"
Input:    value = "Y"
Expected: "/x/y"
# set
Input:    path = "/x"
Input:    value = "NewX"
Expected: "/x"
# get
Input:    path = "/x"
Expected: "NewX"
# remove
Input:    path = "/x/y"
Expected: "/x/y"
# remove
Input:    path = "/x"
Expected: "/x"
# remove
Input:    path = "/"
Expected: ""
# get
Input:    path = "/x"
Expected: ""
# get
Input:    path = "/"
Expected: "root"
```
