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
