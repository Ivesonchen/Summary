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
