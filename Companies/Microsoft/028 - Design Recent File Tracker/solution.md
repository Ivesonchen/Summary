# Design Recent File Tracker

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67d448ff488516fd8ad5a0b9/practice?questionId=67d44fdf488516fd8ad5a0ba |

## Problem

Design a data structure that supports the operations of a File Manager system.

Implement the `FileStorageSystem` class:

- `storeFile(String file, String date)`: Create a new file record and store it in the system. The function accepts a file name and a date string in the format of `"yyyy-MM-dd"`.
- `getKthRecentFiles(int k)`: Retrieve the names of the `k` most recently stored files, sorted by storage date in descending order. If multiple files share the same storage date, order them alphabetically by name. If fewer than `k` files are available, return all of them.
- `returnAllFiles()`:  Return a list of all stored file names in the order they were **inserted**.

**Example:**
> **Input:**
>["FileStorageSystem", "storeFile", "storeFile", "getKthRecentFiles", "getKthRecentFiles", "storeFile", "getKthRecentFiles", "returnAllFiles"]
> [[], ["image.png", "2023-01-03"], ["data.txt", "2023-01-02"], [2], [1], ["docFile.doc", "2023-02-10"], [3], []]
> **Output:**
>[null, null, null, ["data.txt", "image.png"], ["data.txt"], null, ["docFile.doc", "data.txt", "image.png"], ["image.png", "data.txt", "docFile.doc"]]
> **Explanation:**
> - `FileStorageSystem fileSystem = new FileStorageSystem();`
> - `fileSystem.storeFile("image.png", "2023-01-03");`
> - `fileSystem.storeFile("data.txt", "2023-01-02");`
> - `fileSystem.getKthRecentFiles(2);`                    // Returns ["image.png", "data.txt"], sorted by storage date.
> - `fileSystem.getKthRecentFiles(1);`                    // Returns ["image.png"].
> - `fileSystem.storeFile("docFile.doc", "2023-02-10");`
> - `fileSystem.getKthRecentFiles(3);`                    // Returns ["docFile.doc", "image.png", "data.txt"].
> - `fileSystem.returnAllFiles();`                         // Returns ["image.png", "data.txt", "docFile.doc"].

## 推荐算法

**按写入顺序保存记录，查询最近文件时用限长堆筛选**

按日期查最近文件不能破坏插入顺序。日期格式固定为 yyyy-MM-dd，可直接比较字符串。让日期最早、同日文件名靠后的记录排在堆顶，堆满后就知道先淘汰谁。

设已存 n 条，h 为 k 与 n 的较小值，名字最长 L。存入摊还时间 O(1)，查最近时间 O(n(L+1) log(h+2))、额外空间 O(h+1)，查全部时间和输出空间 O(n)，存储空间 O(n) 个记录。

## 伪代码

```text
初始化空记录表，存文件时把名称与日期一起追加到表尾
查询最近 k 个文件时建空堆
    依次放入记录，日期早的优先出堆，同日则名称字典序大的优先出堆
    每放入一条，若堆中超过 k 条就移除堆顶
    依次取出所有文件名，再反转列表返回；不足 k 条时保留全部
查询全部文件时顺序读取记录表，按插入次序返回名称列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class FileRecord {
    String file;
    String date;

    public FileRecord(String file, String date) {
        this.file = file;
        this.date = date;
    }
}

class FileStorageSystem {
    private List<FileRecord> records = new ArrayList<>();

    public void storeFile(String file, String date) {
        records.add(new FileRecord(file, date));
    }

    public List<String> getKthRecentFiles(int k) {
        // Use a min-heap (by ascending date and descending file name),
        // so we can keep the top k most recent
        PriorityQueue<FileRecord> minHeap = new PriorityQueue<>( (a, b) -> {
            int dateCompare = a.date.compareTo(b.date);
            if (dateCompare != 0) {
                return dateCompare;
            }
            return b.file.compareTo(a.file);
        });
        for (FileRecord record : records) {
            minHeap.offer(record);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        // Now minHeap contains up to k most recent files, but in ascending order of dates
        List<String> topK = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            topK.add(minHeap.poll().file);
        }
        // Reverse to get descending by date (and correct alphabetical for same dates)
        Collections.reverse(topK);
        return topK;
    }

    public List<String> returnAllFiles() {
        // Return files in insertion order
        List<String> allFiles = new ArrayList<>();
        for (FileRecord rec : records) {
            allFiles.add(rec.file);
        }
        return allFiles;
    }
}
```

## Signature

```java
public void storeFile(String file, String date)
public List<String> getKthRecentFiles(int k)
public List<String> returnAllFiles()
```

## Test cases

**Case 1**

```
# FileStorageSystem
Expected: null
# storeFile
Input:    file = "image.png"
Input:    date = "2023-01-03"
Expected: null
# storeFile
Input:    file = "data.txt"
Input:    date = "2023-01-02"
Expected: null
# getKthRecentFiles
Input:    k = 2
Expected: ["image.png", "data.txt"]
# getKthRecentFiles
Input:    k = 1
Expected: ["image.png"]
# storeFile
Input:    file = "docFile.doc"
Input:    date = "2023-02-10"
Expected: null
# getKthRecentFiles
Input:    k = 3
Expected: ["docFile.doc", "image.png", "data.txt"]
# returnAllFiles
Expected: ["image.png", "data.txt", "docFile.doc"]
```

**Case 2**

```
# FileStorageSystem
Expected: null
# storeFile
Input:    file = "singleFile.log"
Input:    date = "2022-12-31"
Expected: null
# returnAllFiles
Expected: ["singleFile.log"]
# getKthRecentFiles
Input:    k = 1
Expected: ["singleFile.log"]
# getKthRecentFiles
Input:    k = 2
Expected: ["singleFile.log"]
```

**Case 3**

```
# FileStorageSystem
Expected: null
# storeFile
Input:    file = "backup.bak"
Input:    date = "2021-05-01"
Expected: null
# storeFile
Input:    file = "config.json"
Input:    date = "2023-01-01"
Expected: null
# storeFile
Input:    file = "archivedFile.zip"
Input:    date = "2023-06-30"
Expected: null
# getKthRecentFiles
Input:    k = 1
Expected: ["archivedFile.zip"]
# getKthRecentFiles
Input:    k = 2
Expected: ["archivedFile.zip", "config.json"]
# returnAllFiles
Expected: ["backup.bak", "config.json", "archivedFile.zip"]
```

**Case 4**

```
# FileStorageSystem
Expected: null
# returnAllFiles
Expected: []
# getKthRecentFiles
Input:    k = 1
Expected: []
```

**Case 5**

```
# FileStorageSystem
Expected: null
# storeFile
Input:    file = "readme.md"
Input:    date = "2022-11-11"
Expected: null
# storeFile
Input:    file = "code.java"
Input:    date = "2023-01-01"
Expected: null
# storeFile
Input:    file = "music.mp3"
Input:    date = "2023-06-01"
Expected: null
# getKthRecentFiles
Input:    k = 2
Expected: ["music.mp3", "code.java"]
# storeFile
Input:    file = "oldFile.tmp"
Input:    date = "2022-01-01"
Expected: null
# getKthRecentFiles
Input:    k = 3
Expected: ["music.mp3", "code.java", "readme.md"]
# returnAllFiles
Expected: ["readme.md", "code.java", "music.mp3", "oldFile.tmp"]
```

**Case 6**

```
# FileStorageSystem
Expected: null
# storeFile
Input:    file = "z.file"
Input:    date = "2023-05-15"
Expected: null
# storeFile
Input:    file = "b.file"
Input:    date = "2023-05-15"
Expected: null
# storeFile
Input:    file = "a.file"
Input:    date = "2023-05-15"
Expected: null
# storeFile
Input:    file = "c.file"
Input:    date = "2023-05-15"
Expected: null
# getKthRecentFiles
Input:    k = 4
Expected: ["a.file", "b.file", "c.file", "z.file"]
# returnAllFiles
Expected: ["z.file", "b.file", "a.file", "c.file"]
```
