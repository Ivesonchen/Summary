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
