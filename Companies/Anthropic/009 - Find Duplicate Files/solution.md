# Find Duplicate Files

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | RECURSION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/6934db5e5f306485cc5f08b9/practice?questionId=6934db665f306485cc5f08ba |

## Problem

*(This question is a variation of the LeetCode question [609. Find Duplicate File in System](https://leetcode.com/problems/find-duplicate-file-in-system/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You need to find groups of duplicate files with **identical binary content** in a simulated file system. The system is rooted at the directory `"/"`.

Two files are considered duplicates if and only if their complete binary contents are **exactly the same**, file names and paths do **not** matter.
File content may be large and is accessible only as a binary stream, and you do **not** have direct string content access. You are asked to design an **efficient** approach that can find duplicate files within a large number of files and directories.

Implement the `DuplicateFileFinder` class:

  - `DuplicateFileFinder(FileSystem fs)`
    Initializes the file system with a list of files set up in the system.

  - `List<List<String>> findDuplicateFiles()`
    Traverses the file system starting from the root (`"/"`) and returns a list of groups:

      - Each group must contain **two or more** file paths that have identical content.
      - The order of the groups and the order of file paths within a group do not matter.

A simulated file system API is available, giving you access to functions for interacting with the file system and retrieving binary data streams. You should **not** modify these functions:

```java
class FileSystem {
    /* List all files in the directory */
    List<String> listFiles(String path){...}

    /* Check if the path is a directory */
    boolean isDirectory(String path){...}

    /* Get the size of the file in bytes */
    int getFileSize(String path){...}

    /* Open the file and return a binary stream */
    InputStream openStream(String path){...}
}

```

**Constraints:**
* All files are under the root directory `"/"`.
* No two files with different sizes have identical content.
* 1 ≤ *number of files* ≤ 10⁶
* 1 ≤ *file size* ≤ 10⁹ (in bytes)
* Only files with identical content and size must be grouped as duplicates.
* You may assume standard hash utilities are **collision-free** for this problem.

**Example:**

> **Input:**
> ["DuplicateFileFinder", "findDuplicateFiles"]
> [[["/a/x.txt", "hello world"], ["/c/y.txt", "hello world"], ["/b/z.txt", "unique content"]]], []]
>
> **Output:**
> [null, [["/a/x.txt", "/c/y.txt"]]]
>
> **Explanation:**
> | File Path  | Content        |
> | ---------- | -------------- |
> | "/a/x.txt" | "hello world"    |
> | "/c/y.txt" | "hello world"    |
> | "/b/z.txt" | "unique content" |
>
> - `DuplicateFileFinder finder = new DuplicateFileFinder(fs);` // Initialize with a file system containing the specified files.
> - `finder.findDuplicateFiles();` // Returns [["/a/x.txt", "/c/y.txt"]].

## 推荐算法

**先按文件大小分组，再分块计算内容摘要**

大小不同的文件一定不同。只有大小重复的文件才值得读取内容。题目允许假设哈希无碰撞，因此同大小、同摘要就能归到一组。每次只读一小块，不必把整个文件装进额外的数组。

文件数 n，所有访问路径总长度 P，候选文件共 B 字节，最长路径长 L。含组内排序的平均时间上界 O(P + B + Ln log(n + 1))，辅助空间 O(P + 4096)，不计模拟文件系统本身。

## 伪代码

```text
从模拟根目录 / 出发，遇目录就遍历子项，遇文件就收集完整路径
按文件字节数分组，跳过只有一个文件的组
对每个仍有候选的大小组，另建摘要到路径列表的映射
    为每个文件打开模拟字节流，分块读取并更新 SHA-256 摘要
    到达流尾后关闭流，把路径加入对应摘要的列表
    仅将至少有两条路径的列表排序后放入结果
返回所有重复组，不要求组间顺序
```

## Solution

```java
import java.io.*;
import java.security.*;
import java.util.*;

/*
 * Node representing either a directory or file in the simulated file system
 */
class FSNode {
    boolean isDir;
    byte[] content; // stored as bytes (non-human-readable)
    Map<String, FSNode> children;

    FSNode(boolean isDir) {
        this.isDir = isDir;
        if (isDir) {
            this.children = new HashMap<>();
        }
    }

    FSNode(byte[] content) {
        this.isDir = false;
        this.content = content;
    }
}

/*
 * In-memory file system implementation
 */
class FileSystem {
    private FSNode root;

    public FileSystem() {
        root = new FSNode(true);
    }

    // Add a file from string content
    public void addFile(String path, String content) {
        addFileBytes(path, content.getBytes());
    }

    // Add a file from raw bytes
    public void addFileBytes(String path, byte[] content) {
        String[] parts = splitPath(path);
        FSNode curr = root;

        for (int i = 0; i < parts.length - 1; i = i + 1) {
            String part = parts[i];
            if (!curr.children.containsKey(part)) {
                curr.children.put(part, new FSNode(true));
            }
            curr = curr.children.get(part);
        }
        String fileName = parts[parts.length - 1];
        curr.children.put(fileName, new FSNode(content));
    }

    public List<String> listFiles(String path) {
        FSNode node = getNode(path);
        if (node == null || !node.isDir) {
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();
        String prefix = path.endsWith("/") ? path : path + "/";
        for (String name : node.children.keySet()) {
            result.add(prefix + name);
        }
        return result;
    }

    public boolean isDirectory(String path) {
        FSNode node = getNode(path);
        return node != null && node.isDir;
    }

    public int getFileSize(String path) {
        FSNode node = getNode(path);
        if (node == null || node.isDir) {
            return 0;
        }
        return node.content.length;
    }

    public InputStream openStream(String path) {
        FSNode node = getNode(path);
        if (node == null || node.isDir) {
            return new ByteArrayInputStream(new byte[0]);
        }
        return new ByteArrayInputStream(node.content);
    }

    private FSNode getNode(String path) {
        if (path.equals("/")) {
            return root;
        }
        String[] parts = splitPath(path);
        FSNode curr = root;
        for (String part : parts) {
            if (curr == null || !curr.isDir || !curr.children.containsKey(part)) {
                return null;
            }
            curr = curr.children.get(part);
        }
        return curr;
    }

    private String[] splitPath(String path) {
        String cleaned = path;
        if (cleaned.startsWith("/")) {
            cleaned = cleaned.substring(1);
        }
        if (cleaned.endsWith("/")) {
            cleaned = cleaned.substring(0, cleaned.length() - 1);
        }
        if (cleaned.isEmpty()) {
            return new String[0];
        }
        return cleaned.split("/");
    }
}

class DuplicateFileFinder {
    private FileSystem fs;

    public DuplicateFileFinder(FileSystem fs) {
        this.fs = fs;
    }

    public List<List<String>> findDuplicateFiles() {
        // Collect all file paths via DFS traversal
        List<String> allFiles = new ArrayList<>();
        collectFiles("/", allFiles);

        // Group files by size (only same-size files can be duplicates)
        Map<Integer, List<String>> sizeMap = new HashMap<>();
        for (String filePath : allFiles) {
            int size = fs.getFileSize(filePath);
            if (!sizeMap.containsKey(size)) {
                sizeMap.put(size, new ArrayList<>());
            }
            sizeMap.get(size).add(filePath);
        }

        // For each size group with 2+ files, compute hash and group by hash
        List<List<String>> result = new ArrayList<>();
        for (List<String> sizeGroup : sizeMap.values()) {
            if (sizeGroup.size() < 2) {
                continue;
            }
            Map<String, List<String>> hashMap = new HashMap<>();
            for (String filePath : sizeGroup) {
                String hash = computeHash(filePath);
                if (!hashMap.containsKey(hash)) {
                    hashMap.put(hash, new ArrayList<>());
                }
                hashMap.get(hash).add(filePath);
            }
            // Collect groups with 2+ files
            for (List<String> group : hashMap.values()) {
                if (group.size() >= 2) {
                    Collections.sort(group);
                    result.add(group);
                }
            }
        }

        return result;
    }

    private void collectFiles(String path, List<String> files) {
        if (!fs.isDirectory(path)) {
            files.add(path);
            return;
        }
        List<String> children = fs.listFiles(path);
        for (String child : children) {
            collectFiles(child, files);
        }
    }

    private String computeHash(String filePath) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            InputStream stream = fs.openStream(filePath);
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = stream.read(buffer)) != -1) {
                md.update(buffer, 0, bytesRead);
            }
            stream.close();
            byte[] digest = md.digest();

            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        FileSystem fs = new FileSystem();
        fs.addFile("/a/x.txt", "hello world");
        fs.addFile("/c/y.txt", "hello world");
        fs.addFile("/b/z.txt", "unique content");

        DuplicateFileFinder finder = new DuplicateFileFinder(fs);
        System.out.println(finder.findDuplicateFiles());
        // Expected: [["/a/x.txt", "/c/y.txt"]]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        FileSystem fs = new FileSystem();
        fs.addFile("/dir1/a.txt", "content A");
        fs.addFile("/dir2/b.txt", "content A");
        fs.addFile("/dir3/c.txt", "content A");
        String largeContent = "This is a longer piece of content for testing hash computation with more data.";
        fs.addFile("/docs/report.txt", largeContent);
        fs.addFile("/backup/report_copy.txt", largeContent);
        fs.addFile("/unique/file1.txt", "unique 1");
        fs.addFile("/unique/file2.txt", "unique 2");

        DuplicateFileFinder finder = new DuplicateFileFinder(fs);
        System.out.println(finder.findDuplicateFiles());
        // Expected: [["/backup/report_copy.txt", "/docs/report.txt"], ["/dir1/a.txt", "/dir2/b.txt", "/dir3/c.txt"]]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        FileSystem fs = new FileSystem();
        fs.addFile("/empty/a.txt", "");
        fs.addFile("/empty/b.txt", "");
        fs.addFile("/empty/c.txt", "");
        fs.addFile("/same_size/x.txt", "abc");
        fs.addFile("/same_size/y.txt", "xyz");
        fs.addFile("/solo/only.txt", "I am alone");

        DuplicateFileFinder finder = new DuplicateFileFinder(fs);
        System.out.println(finder.findDuplicateFiles());
        // Expected: [["/empty/a.txt", "/empty/b.txt", "/empty/c.txt"]]
    }
}
```
