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
