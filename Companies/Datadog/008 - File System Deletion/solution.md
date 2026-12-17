# File System Deletion

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/6962cbc7f731aa3969ef5175/practice?questionId=6962cbcef731aa3969ef5176 |

## Problem

You are given access to a simplified file system through three helper functions that allow you to inspect and delete files or directories. Each path represents either a file or a directory, and directories may contain other files or subdirectories, forming a hierarchical structure.

You are given the `FileSystem` API:
```java
/* This is a provided API class. */
class FileSystem {

    public FileSystem(List<String> dirs, List<List<String>> edges, List<String> files)

    /**
     * Deletes the file or an empty directory at the given path.
     */
    public boolean delete(String path)

    /**
     * Returns whether the given path represents a directory.
     */
    public boolean isDirectory(String path)

    /**
     * Returns all files and directories directly contained within the directory at the given path. The result is **not recursive**, and all paths are absolute.
     */
    public List<String> getAllFiles(String path)
}
```

Your task is to implement a function `deleteAllFilesAndDir(path)` that deletes the file or directory specified by path. This behavior should be similar to the Unix command `rm -rf`:
* If path is a file, delete it directly.
* If path is a directory, you need to delete **all its contents recursively** before deleting the directory itself.
* If the path does not exist, it does nothing.

The function should return a list containing all paths that were successfully deleted, or an empty list if the path does **not** exist. And you should **only** use the provided API to access the file system.

**Constraints:**
* The input path is in a valid file or directory format.
* Each file or directory can be deleted only once it is eligible for deletion.

**Example 1:**
> **Input:**
> ["FileSystem", "deleteAllFilesAndDir", "deleteAllFilesAndDir", "deleteAllFilesAndDir",]
> [[["/dir"], [["/dir", "/dir/file1"], ["/dir", "/dir/file2"]], [],], ["/dir/file1"], ["/dir/file2"], ["/dir"]]
> **Output:** ["", ["/dir/file1"], ["/dir/file2"], ["/dir"]]
> ```
> /
>└── dir/
>    ├── file1
>    └── file2
> ```
> - `FileSystem fs = new FileSystem(["/dir"], [["/dir", "/dir/file1"], ["/dir", "/dir/file2"]], []);` // Initializes the file system.
> - `deleteAllFilesAndDir("/dir/file1");` // Returns "/dir/file1".
> - `deleteAllFilesAndDir("/dir/file2");` // Returns "/dir/file2".
> - `deleteAllFilesAndDir("/dir");` // Returns "/dir".  Since the directory is now empty, only the directory is deleted.

**Example 2:**
> **Input:**
> ["FileSystem", "deleteAllFilesAndDir"]
> [[["/empty"], [], []], ["/empty"]]
> **Output:** ["", ["/empty"]]
> **Explanation:** The directory is empty and can be deleted immediately.
> ```
> /
>└── empty/
> ```

**Example 3:**
> **Input:**
> ["FileSystem", "deleteAllFilesAndDir"]
> [[[], [], ["/file.txt"]], ["/file.txt"]]
> **Output:** ["", ["/file.txt"]]
> **Explanation:** The path refers to a file, which is deleted directly.
> ```
> /
>└── file.txt
> ```

## 推荐算法

**在模拟文件系统中按后序访问，先处理子项再删除目录**

目录必须清空才允许删除，因此按接口给出的顺序逐个处理直接子项，当前目录排在所有后代之后。普通文件和不存在的路径都可交给删除接口判断，只有接口返回成功才记入结果。

设访问 n 个虚拟条目，树高 h。接口按条目平均常数时间计，递归逐层合并列表会重复复制路径引用，最坏时间 O(nh)，同时保留的列表和调用栈共占 O(n + h) 空间。

## 伪代码

```text
处理一个虚拟路径时先准备空的成功列表
若接口判定它是目录，就列出它的直接子项
    按列表顺序递归处理每个子项，把返回的成功路径依次追加到本层列表
向模拟接口请求删除当前路径，无论它是文件还是已清空的目录
    仅在删除成功时把当前路径追加到末尾
返回列表；路径不存在时列表为空
```

## Solution

```java
import java.util.*;

// ---- Provided API class ----
class FileSystem {
    private Map<String, List<String>> fs;
    private Set<String> dirs;

    public FileSystem(List<String> dirs, List<List<String>> edges, List<String> files) {
        this.fs = new HashMap<>();
        this.dirs = new HashSet<>();

        for (String d : dirs) {
            this.dirs.add(d);
            this.fs.putIfAbsent(d, new ArrayList<>());
        }

        for (String f : files) {
            this.fs.putIfAbsent(f, new ArrayList<>());
        }

        for (List<String> edge : edges) {
            String parent = edge.get(0);
            String child = edge.get(1);
            this.dirs.add(parent);
            this.fs.putIfAbsent(parent, new ArrayList<>());
            this.fs.get(parent).add(child);
            this.fs.putIfAbsent(child, new ArrayList<>());
        }
    }

    public boolean delete(String path) {
        boolean existed = this.fs.containsKey(path) || this.dirs.contains(path);
        if (!existed) {
            return false;
        }

        this.fs.remove(path);
        this.dirs.remove(path);
        return true;
    }

    public boolean isDirectory(String path) {
        return this.dirs.contains(path);
    }

    public List<String> getAllFiles(String path) {
        return this.fs.getOrDefault(path, new ArrayList<>());
    }
}

public class Solution {
    public List<String> deleteAllFilesAndDir(FileSystem fs, String path) {
        List<String> deleted = new ArrayList<>();

        if (fs.isDirectory(path)) {
            // delete children first
            for (String child : fs.getAllFiles(path)) {
                deleted.addAll(deleteAllFilesAndDir(fs, child));
            }

            // delete the directory itself
            if (fs.delete(path)) {
                deleted.add(path);
            }

            return deleted;
        }

        if (fs.delete(path)) {
            deleted.add(path);
        }

        return deleted;
    }

    public static void testCase1() {
        System.out.println("==== Test Case 1 ====");
        FileSystem fs = new FileSystem(
            List.of("/dir"),
            List.of(
                List.of("/dir", "/dir/file1"),
                List.of("/dir", "/dir/file2")
            ),
            List.of()
        );
        Solution sol = new Solution();

        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/dir/file1");

        List<String> out2 = sol.deleteAllFilesAndDir(fs, "/dir/file2");

        List<String> out3 = sol.deleteAllFilesAndDir(fs, "/dir");

        System.out.println(out1); // Expected: ["/dir/file1"]
        System.out.println(out2); // Expected: ["/dir/file2"]
        System.out.println(out3); // Expected: ["/dir"]
    }

    public static void testCase2() {
        System.out.println("==== Test Case 2 ====");
        FileSystem fs = new FileSystem(List.of("/empty"), List.of(), List.of());
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/empty");
        System.out.println(out1); // Expected: ["/empty"]
    }

    public static void testCase3() {
        System.out.println("==== Test Case 3 ====");
        FileSystem fs = new FileSystem(List.of(), List.of(), List.of("/file.txt"));
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/file.txt");
        System.out.println(out1); // Expected: ["/file.txt"]
    }

    public static void testCase4() {
        System.out.println("==== Test Case 4 ====");
        FileSystem fs = new FileSystem(
            List.of("/a", "/a/b"),
            List.of(
                List.of("/a", "/a/b"),
                List.of("/a", "/a/file3"),
                List.of("/a/b", "/a/b/file1")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/a");
        System.out.println(out1); // Expected: ["/a/b/file1", "/a/b", "/a/file3", "/a"]
    }

    public static void testCase5() {
        System.out.println("==== Test Case 5 ====");
        FileSystem fs = new FileSystem(
            List.of("/root", "/root/x", "/root/x/y"),
            List.of(
                List.of("/root", "/root/x"),
                List.of("/root/x", "/root/x/y"),
                List.of("/root/x/y", "/root/x/y/file")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/root");
        System.out.println(out1); // Expected: ["/root/x/y/file", "/root/x/y", "/root/x", "/root"]
    }

    public static void testCase6() {
        System.out.println("==== Test Case 6 ====");
        FileSystem fs = new FileSystem(
            List.of("/mix", "/mix/a"),
            List.of(
                List.of("/mix", "/mix/a"),
                List.of("/mix", "/mix/b.txt"),
                List.of("/mix/a", "/mix/a/c.txt")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/mix");
        System.out.println(out1); // Expected: ["/mix/a/c.txt", "/mix/a", "/mix/b.txt", "/mix"]
    }

    public static void testCase7() {
        System.out.println("==== Test Case 7 ====");
        FileSystem fs = new FileSystem(
            List.of("/top"),
            List.of(
                List.of("/top", "/top/file")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/top/file");
        System.out.println(out1); // Expected: ["/top/file"]
    }

    public static void testCase8() {
        System.out.println("==== Test Case 8 ====");
        FileSystem fs = new FileSystem(
            List.of("/dir"),
            List.of(
                List.of("/dir", "/dir/file1"),
                List.of("/dir", "/dir/file2")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/dir");
        System.out.println(out1); // Expected: ["/dir/file1", "/dir/file2", "/dir"]
    }

    public static void testCase9() {
        System.out.println("==== Test Case 9 ====");
        FileSystem fs = new FileSystem(List.of("/a"), List.of(), List.of());
        Solution sol = new Solution();
        List<String> out = sol.deleteAllFilesAndDir(fs, "/not_exist");
        System.out.println(out);  // Expected: []
    }

    public static void main(String[] args) {
        testCase1();
        testCase2();
        testCase3();
        testCase4();
        testCase5();
        testCase6();
        testCase7();
        testCase8();
        testCase9();
    }
}
```
