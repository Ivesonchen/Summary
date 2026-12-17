# Cloud Storage System

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/689cf808aee746eb1c84ba37/practice?questionId=689cf810aee746eb1c84ba38 |

## Problem

The cloud storage system should support operations to add files, copy files, and retrieve files stored on the system.

* `boolean addFile(String name, int size)` — should add a new file name to the storage. size is the amount of memory required in bytes.
  - The current operation fails if a file with the same name **already exists**.
  - Returns `true` if the file was added successfully or false otherwise.

* `boolean copyFile(String nameFrom, String nameTo)` — should copy the file at `nameFrom` to `nameTo`.
  - The operation fails if `nameFrom` points to a file that does not exist or points to a directory.
  - The operation fails if the specified file already exists at `nameTo`.
  - Returns `true` if the file was copied successfully or false otherwise.

* `int getFilesize(String name)` — should return the size of the file name if it exists, or `-1` otherwise.

**Constraints:**

* Each file name `name` is a non-empty string and may include any visible ASCII characters (including `/`).
* There is no separate concept of directories; every `name` is treated as a distinct file.
* At most `$$10^5$$` operations will be performed.
* All file sizes `size` fit within a 32-bit signed integer.

**Example**
> **Input:**
> ["CloudStorage", "addFile", "copyFile", "copyFile", "addFile", "copyFile", "getFileSize", "getFileSize"]
>
> [[], ["/dir1/dir2/file.txt", 10], ["/not-existing.file", "/dir1/file.txt"], ["/dir1/dir2/file.txt", "/dir1/file.txt"], ["/dir1/file.txt", 15], ["/dir1/file.txt", "/dir1/dir2/file.txt"], ["/dir1/file.txt"], ["/not-existing.file"]]
>
> **Output:**
> [null, true, false, true, false, false, 10, -1]
>
> **Explanation:**
> * `CloudStorage cloudStorage = new CloudStorage();`
> * `cloudStorage.addFile("/dir1/dir2/file.txt", 10);` // Returns true; adds file "/dir1/dir2/file.txt" of 10 bytes.
> * `cloudStorage.copyFile("/not-existing.file", "/dir1/file.txt");` // Returns false; the file "/not-existing.file" does not exist.
> * `cloudStorage.copyFile("/dir1/dir2/file.txt", "/dir1/file.txt");` // Returns true; adds file "/dir1/file.txt" of 10 bytes.
> * `cloudStorage.addFile("/dir1/file.txt", 15);` // Returns false; the file "/dir1/file.txt" exists already.
> * `cloudStorage.copyFile("/dir1/file.txt", "/dir1/dir2/file.txt");` // Returns false; the file "/dir1/dir2/file.txt" exists already.
> * `cloudStorage.getFileSize("/dir1/file.txt");` // Returns 10. The file size.
> * `cloudStorage.getFileSize("/not-existing.file");` // Returns -1; the file "/not-existing.file" does not exist.

## 推荐算法

**用完整文件名索引大小，复制前检查两端**

按约束，这一版没有目录对象。名字中的斜杠只是字符串的一部分，有 `x/y` 不代表有名为 `x` 的文件。复制只需把源文件大小写到未使用的目标名下，不必复制任何实际字节。

文件数 n，全部名称总长 S，一次操作涉及的名称总长 L。计入字符串哈希，新增、复制、查询的平均时间 O(L)，存储空间 O(n + S)。

## 伪代码

```text
初始化一个从完整名字到字节数的空表
新增时，名字已存在就返回假，否则存入大小并返回真
复制时，若源名不存在或目标名已存在，返回假
    其余情况把源大小写入目标名，保留源记录，返回真
查询时，返回该名字对应的大小，查不到就返回 −1
```

## Solution

```java
import java.util.*;

public class CloudStorage {
    // Store file name to its size
    private Map<String, Integer> files;

    public CloudStorage() {
        files = new HashMap<>();
    }

    public boolean addFile(String name, int size) {
        if (files.containsKey(name)) {
            return false;
        }
        files.put(name, size);
        return true;
    }

    public boolean copyFile(String nameFrom, String nameTo) {
        if (!files.containsKey(nameFrom) || files.containsKey(nameTo)) {
            return false;
        }
        files.put(nameTo, files.get(nameFrom));
        return true;
    }

    public int getFileSize(String name) {
        return files.containsKey(name) ? files.get(name) : -1;
    }
}
```

## Signature

```java
public boolean addFile(String name, int size)
public boolean copyFile(String nameFrom, String nameTo)
public int getFileSize(String name)
```

## Test cases

**Case 1**

```
# CloudStorage
Expected: null
# addFile
Input:    name = "/dir1/dir2/file.txt"
Input:    size = 10
Expected: true
# copyFile
Input:    nameFrom = "/not-existing.file"
Input:    nameTo = "/dir1/file.txt"
Expected: false
# copyFile
Input:    nameFrom = "/dir1/dir2/file.txt"
Input:    nameTo = "/dir1/file.txt"
Expected: true
# addFile
Input:    name = "/dir1/file.txt"
Input:    size = 15
Expected: false
# copyFile
Input:    nameFrom = "/dir1/file.txt"
Input:    nameTo = "/dir1/dir2/file.txt"
Expected: false
# getFileSize
Input:    name = "/dir1/file.txt"
Expected: 10
# getFileSize
Input:    name = "/not-existing.file"
Expected: -1
```

**Case 2**

```
# CloudStorage
Expected: null
# addFile
Input:    name = "file1.txt"
Input:    size = 5
Expected: true
# addFile
Input:    name = "file2.txt"
Input:    size = 3
Expected: true
# getFileSize
Input:    name = "file1.txt"
Expected: 5
# copyFile
Input:    nameFrom = "file1.txt"
Input:    nameTo = "file1_copy.txt"
Expected: true
# getFileSize
Input:    name = "file1_copy.txt"
Expected: 5
```

**Case 3**

```
# CloudStorage
Expected: null
# addFile
Input:    name = "/projects/app/main.java"
Input:    size = 1500
Expected: true
# addFile
Input:    name = "/projects/app/utils.java"
Input:    size = 800
Expected: true
# addFile
Input:    name = "/projects/config/settings.xml"
Input:    size = 200
Expected: true
# copyFile
Input:    nameFrom = "/projects/app/main.java"
Input:    nameTo = "/backup/main.java"
Expected: true
# copyFile
Input:    nameFrom = "/projects/config/settings.xml"
Input:    nameTo = "/backup/settings.xml"
Expected: true
# getFileSize
Input:    name = "/backup/main.java"
Expected: 1500
# getFileSize
Input:    name = "/backup/settings.xml"
Expected: 200
# copyFile
Input:    nameFrom = "/projects/app/utils.java"
Input:    nameTo = "/backup/main.java"
Expected: false
```

**Case 4**

```
# CloudStorage
Expected: null
# addFile
Input:    name = "database.db"
Input:    size = 1000000
Expected: true
# addFile
Input:    name = "video.mp4"
Input:    size = 5000000
Expected: true
# addFile
Input:    name = "archive.zip"
Input:    size = 2500000
Expected: true
# copyFile
Input:    nameFrom = "database.db"
Input:    nameTo = "database_backup.db"
Expected: true
# copyFile
Input:    nameFrom = "video.mp4"
Input:    nameTo = "video_copy.mp4"
Expected: true
# getFileSize
Input:    name = "database_backup.db"
Expected: 1000000
# getFileSize
Input:    name = "video_copy.mp4"
Expected: 5000000
# addFile
Input:    name = "database.db"
Input:    size = 999999
Expected: false
```

**Case 5**

```
# CloudStorage
Expected: null
# addFile
Input:    name = ""
Input:    size = 10
Expected: true
# addFile
Input:    name = ""
Input:    size = 20
Expected: false
# getFileSize
Input:    name = ""
Expected: 10
# addFile
Input:    name = "empty.txt"
Input:    size = 0
Expected: true
# getFileSize
Input:    name = "empty.txt"
Expected: 0
# copyFile
Input:    nameFrom = "empty.txt"
Input:    nameTo = "empty_copy.txt"
Expected: true
# getFileSize
Input:    name = "empty_copy.txt"
Expected: 0
# copyFile
Input:    nameFrom = "nonexistent1.txt"
Input:    nameTo = "nonexistent2.txt"
Expected: false
# getFileSize
Input:    name = "does_not_exist.txt"
Expected: -1
# addFile
Input:    name = "file@#$.txt"
Input:    size = 100
Expected: true
# copyFile
Input:    nameFrom = "file@#$.txt"
Input:    nameTo = "copy@#$.txt"
Expected: true
# getFileSize
Input:    name = "copy@#$.txt"
Expected: 100
```
