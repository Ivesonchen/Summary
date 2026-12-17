# Design Unix Find Command

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | RECURSION |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/683e7b308d3dfb7c9bd756aa/practice?questionId=683e86418d3dfb7c9bd756ab |

## Problem

Design a miniature Unix find command inside an in-memory file system. The system should allow users to add files (with sizes and extensions) and later search any directory and sub-directory using size, extension, or name-prefix filters.

Given the following abstract `Filter` class:

```java
abstract class Filter {
    // Returns true if the given file satisfies this filter's criterion
    abstract boolean apply(File file);
}
```

You need to implement three filter types and return a list of filenames that meet the provided filtering criteria. Your design should be **extensible**, allowing easy support for additional filter types in the future.

The system must support the following filter types:

* **Size Filter**:
  Matches files whose size **exceeds** the threshold derived from `filterParam`. Valid units are `"KB"`, `"MB"`, and `"GB"`.
     - For example, a filter with `filterParam` of `"2MB"` means files with size  `"5MB"` and `"1GB"` are qualified, but `"500KB"` is not.

* **Extension Filter**:
  Matches files whose extension (the substring after the dot) exactly equals `filterParam`.
  - For example, if `filterParam` is `"xml"`, then `"config.xml"` qualifies, but `"config.yml"` does not.

* **Prefix Filter**:
  Matches files whose base name (the substring before the dot) starts with `filterParam`.
   - For example, a `filterParam` of `"doc"` matches `"doc.pdf"` and `"document.txt"`, but not `"adoc.pdf"`.

Implement the `FileSystem` class:
- `FileSystem()` Create an empty file system whose root path is `"/"`.
- `String addFile(String fileName, String size, String path)` Add a new file named `fileName` of the given `size` into a directory `path`.
  * On success, return the original `fileName`.
  * If a file with the **same full name** already exists in that directory, return an empty string.
  * Directory components that do not yet exist must be created automatically.
- `List<String> applyFilter(String path, String filterType, String filterParam)` Recursively list **all** files under `path` that satisfy the filter. And you may return the qualified filenames in any order.
  * If `filterType` is `"SIZE"`, then `filterParam` is a size string (e.g., `"5MB"`). Return files whose size is **strictly greater** than that value.
  * If `filterType` is `"EXTENSION"`, then `filterParam` is an extension string (e.g., `"xml"`). Return files whose extension equals `filterParam`.
  * If `filterType` is `"PREFIX"`, then `filterParam` is a filename prefix (ignore the extension). Return files whose base name starts with `filterParam`.

**Constrains**
* File and directory names contain only lowercase letters plus exactly one dot (`"."`) in each file name, separating name and extension.
* Valid size units are `"KB"`, `"MB"`, `"GB"`, and all size values are positive integers.
* Path `"/"` denotes the root directory.

**Example**

> **Input:**
> ["FileSystem","addFile","addFile","addFile","addFile","addFile","applyFilter","applyFilter","applyFilter","addFile"]
>
> [[],["doc.pdf","5MB","/home/user/docs"],["img.jpg","2MB","/home/user/photos"],["script.sh","10KB","/home/user/bin"],["config.xml","1KB","/home/user/config"],["backup.zip","100MB","/home/user/backup"],["/home/user","SIZE","1MB"],["/home","EXTENSION","xml"],["/","PREFIX","doc"],["doc.pdf","10MB","/home/user/docs"]]
>
> **Output:**
> [null,"doc.pdf","img.jpg","script.sh","config.xml","backup.zip",["backup.zip","doc.pdf","img.jpg"],["config.xml"],["doc.pdf"],""]
>
> **Explanation:**
>
> * `FileSystem fs = new FileSystem();`
> * `fs.addFile("doc.pdf","5MB","/home/user/docs");` // Returns "doc.pdf".
> * `fs.addFile("img.jpg","2MB","/home/user/photos");` // Returns "img.jpg".
> * `fs.addFile("script.sh","10KB","/home/user/bin");` // Returns "script.sh".
> * `fs.addFile("config.xml","1KB","/home/user/config");` // Returns "config.xml".
> * `fs.addFile("backup.zip","100MB","/home/user/backup");` // Returns "backup.zip".
> * `fs.applyFilter("/home/user","SIZE","1MB");` // Returns ["backup.zip","doc.pdf","img.jpg"] as all these files larger than 1 MB with the given directory path.
> * `fs.applyFilter("/home","EXTENSION","xml");` // Returns ["config.xml]".
> * `fs.applyFilter("/","PREFIX","doc");` // Returns ["doc.pdf"].
> * `fs.addFile("doc.pdf","10MB","/home/user/docs");` // Returns "", since this is a duplicate filename in the given directory path.

## 推荐算法

**用目录树表示层次，把匹配规则与遍历分开**

定位目录只需要沿路径逐段进入，搜索则必须检查该子树内的文件。把大小、扩展名和名称前缀分别封装成判断条件，不论选哪条规则，都能复用同一种递归遍历。

按路径长度 L、目标子树节点数 V、深度 h 计，固定长度文件名下，添加平均时间 O(L)，查找平均时间 O(L + V)，递归空间 O(h)，另需目录、路径索引和结果空间。

## 伪代码

```text
创建内存根目录，另用完整路径集合识别重复文件
添加时先判重，若已存在就返回空串，否则逐层补齐缺失目录
    拆分名称和扩展名，把大小换算为 KB，登记文件并返回文件名
查询时沿路径找到起始目录，若不存在或规则无效则返回空列表
    依据查询种类创建判定条件：大小严格大于阈值、扩展名相同或名称以指定前缀开始
    递归进入子目录，只对普通文件应用条件，命中就收集带扩展名的文件名
返回匹配列表，目录结构保持不变
```

## Solution

```java
import java.util.*;
import java.math.*;

// Abstract Filter class
abstract class Filter {
    abstract boolean apply(Directory file);
}

class SizeFilter extends Filter {
    private long minSizeInKB;

    public SizeFilter(long minSizeInKB) {
        this.minSizeInKB = minSizeInKB;
    }

    @Override
    boolean apply(Directory file) {
        return !file.isDirectory && file.sizeInKB > minSizeInKB;
    }
}

class ExtensionFilter extends Filter {
    private String extension;

    public ExtensionFilter(String extension) {
        this.extension = extension;
    }

    @Override
    boolean apply(Directory file) {
        if (file.isDirectory)
            return false;
        return file.extension != null && file.extension.equals(extension);
    }
}

class PrefixFilter extends Filter {
    private String prefix;

    public PrefixFilter(String prefix) {
        this.prefix = prefix;
    }

    @Override
    boolean apply(Directory file) {
        return !file.isDirectory && file.name.startsWith(prefix);
    }
}

class Directory {
    String name;
    String extension; // Only for files, null for directories
    long sizeInKB;
    boolean isDirectory;
    Map<String, Directory> children;

    public Directory(String name, String extension, long sizeInKB, boolean isDirectory) {
        this.name = name;
        this.extension = extension;
        this.sizeInKB = sizeInKB;
        this.isDirectory = isDirectory;
        if (isDirectory) {
            this.children = new HashMap<>();
        }
    }
}

public class FileSystem {
    private Directory root;
    private Set<String> existingFiles; // Track full file paths to prevent duplicates

    public FileSystem() {
        this.root = new Directory("/", null, 0, true);
        this.existingFiles = new HashSet<>();
    }

    private long convertToKB(String size) {
        if (size.endsWith("KB")) {
            return Long.parseLong(size.substring(0, size.length() - 2));
        } else if (size.endsWith("MB")) {
            return Long.parseLong(size.substring(0, size.length() - 2)) * 1024;
        } else {
            return Long.parseLong(size.substring(0, size.length() - 2)) * 1024 * 1024; // GB
        }
    }

    public String addFile(String fileName, String size, String path) {
        // Check if file already exists
        String fullPath = path + "/" + fileName;
        if (existingFiles.contains(fullPath)) {
            return "";
        }

        // Create directory structure if needed
        Directory directory;
        if (path.equals("/")) {
            directory = root;
        } else {
            String[] parts = path.split("/");
            Directory current = root;

            for (String part : parts) {
                if (part.isEmpty())
                    continue;

                if (!current.children.containsKey(part)) {
                    current.children.put(part, new Directory(part, null, 0, true));
                }
                current = current.children.get(part);
            }
            directory = current;
        }

        // Parse filename and extension
        int dotIndex = fileName.indexOf('.');
        String name = fileName.substring(0, dotIndex);
        String extension = fileName.substring(dotIndex + 1);

        // Convert size and create file
        long sizeInKB = convertToKB(size);
        Directory newFile = new Directory(name, extension, sizeInKB, false);

        // Add file to directory
        directory.children.put(fileName, newFile);
        existingFiles.add(fullPath);

        return fileName;
    }

    public List<String> applyFilter(String path, String filterType, String filterParam) {
        // Find directory by path
        Directory directory;
        if (path.equals("/")) {
            directory = root;
        } else {
            String[] parts = path.split("/");
            Directory current = root;

            for (String part : parts) {
                if (part.isEmpty())
                    continue;

                if (!current.children.containsKey(part)) {
                    return new ArrayList<>(); // Directory not found
                }
                current = current.children.get(part);
            }
            directory = current;
        }

        if (directory == null || !directory.isDirectory) {
            return new ArrayList<>();
        }

        Filter filter = createFilter(filterType, filterParam);
        if (filter == null) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        findFilesRecursively(directory, filter, result);
        return result;
    }

    // Create appropriate filter based on type
    private Filter createFilter(String filterType, String filterParam) {
        switch (filterType) {
            case "SIZE":
                return new SizeFilter(convertToKB(filterParam));
            case "EXTENSION":
                return new ExtensionFilter(filterParam);
            case "PREFIX":
                return new PrefixFilter(filterParam);
            default:
                return null;
        }
    }

    private void findFilesRecursively(Directory directory, Filter filter, List<String> result) {
        if (directory.children == null)
            return;

        for (Map.Entry<String, Directory> entry : directory.children.entrySet()) {
            Directory file = entry.getValue();
            if (file.isDirectory) {
                findFilesRecursively(file, filter, result);
            } else {
                if (filter.apply(file)) {
                    result.add(file.name +  "." + file.extension);
                }
            }
        }
    }
}
```

## Signature

```java
public String addFile(String fileName, String size, String path)
public List<String> applyFilter(String path, String filterType, String filterParam)
```

## Test cases

**Case 1**

```
# FileSystem
Expected: null
# addFile
Input:    fileName = "doc.pdf"
Input:    size = "5MB"
Input:    path = "/home/user/docs"
Expected: "doc.pdf"
# addFile
Input:    fileName = "img.jpg"
Input:    size = "2MB"
Input:    path = "/home/user/photos"
Expected: "img.jpg"
# addFile
Input:    fileName = "script.sh"
Input:    size = "10KB"
Input:    path = "/home/user/bin"
Expected: "script.sh"
# addFile
Input:    fileName = "config.xml"
Input:    size = "1KB"
Input:    path = "/home/user/config"
Expected: "config.xml"
# addFile
Input:    fileName = "backup.zip"
Input:    size = "100MB"
Input:    path = "/home/user/backup"
Expected: "backup.zip"
# applyFilter
Input:    path = "/home/user"
Input:    filterType = "SIZE"
Input:    filterParam = "1MB"
Expected: ["backup.zip", "doc.pdf", "img.jpg"]
# applyFilter
Input:    path = "/home"
Input:    filterType = "EXTENSION"
Input:    filterParam = "xml"
Expected: ["config.xml"]
# applyFilter
Input:    path = "/"
Input:    filterType = "PREFIX"
Input:    filterParam = "doc"
Expected: ["doc.pdf"]
# addFile
Input:    fileName = "doc.pdf"
Input:    size = "10MB"
Input:    path = "/home/user/docs"
Expected: ""
```

**Case 2**

```
# FileSystem
Expected: null
# addFile
Input:    fileName = "tiny.log"
Input:    size = "1KB"
Input:    path = "/var/log/app/debug"
Expected: "tiny.log"
# addFile
Input:    fileName = "medium.log"
Input:    size = "5MB"
Input:    path = "/var/log/app/info"
Expected: "medium.log"
# addFile
Input:    fileName = "large.log"
Input:    size = "50MB"
Input:    path = "/var/log/app/error"
Expected: "large.log"
# addFile
Input:    fileName = "huge.log"
Input:    size = "2GB"
Input:    path = "/var/log/system"
Expected: "huge.log"
# addFile
Input:    fileName = "app.jar"
Input:    size = "20MB"
Input:    path = "/opt/app/lib"
Expected: "app.jar"
# addFile
Input:    fileName = "config.properties"
Input:    size = "2KB"
Input:    path = "/opt/app/config"
Expected: "config.properties"
# applyFilter
Input:    path = "/var"
Input:    filterType = "SIZE"
Input:    filterParam = "10MB"
Expected: ["huge.log", "large.log"]
# applyFilter
Input:    path = "/"
Input:    filterType = "EXTENSION"
Input:    filterParam = "jar"
Expected: ["app.jar"]
# applyFilter
Input:    path = "/opt"
Input:    filterType = "SIZE"
Input:    filterParam = "1MB"
Expected: ["app.jar"]
# applyFilter
Input:    path = "/var"
Input:    filterType = "PREFIX"
Input:    filterParam = "la"
Expected: ["large.log"]
# applyFilter
Input:    path = "/abc"
Input:    filterType = "SIZE"
Input:    filterParam = "1KB"
Expected: []
```

**Case 3**

```
# FileSystem
Expected: null
# addFile
Input:    fileName = "readme.txt"
Input:    size = "5KB"
Input:    path = "/"
Expected: "readme.txt"
# addFile
Input:    fileName = "setup.exe"
Input:    size = "50MB"
Input:    path = "/"
Expected: "setup.exe"
# addFile
Input:    fileName = "data.json"
Input:    size = "2MB"
Input:    path = "/config"
Expected: "data.json"
# applyFilter
Input:    path = "/"
Input:    filterType = "SIZE"
Input:    filterParam = "1MB"
Expected: ["setup.exe", "data.json"]
# applyFilter
Input:    path = "/"
Input:    filterType = "EXTENSION"
Input:    filterParam = "txt"
Expected: ["readme.txt"]
# applyFilter
Input:    path = "/"
Input:    filterType = "PREFIX"
Input:    filterParam = "setup"
Expected: ["setup.exe"]
# addFile
Input:    fileName = "setup.bat"
Input:    size = "1KB"
Input:    path = "/"
Expected: "setup.bat"
# addFile
Input:    fileName = "readme.txt"
Input:    size = "10KB"
Input:    path = "/"
Expected: ""
# addFile
Input:    fileName = "backup.zip"
Input:    size = "100MB"
Input:    path = "/storage"
Expected: "backup.zip"
# addFile
Input:    fileName = "settings.json"
Input:    size = "500KB"
Input:    path = "/config"
Expected: "settings.json"
# applyFilter
Input:    path = "/"
Input:    filterType = "SIZE"
Input:    filterParam = "1MB"
Expected: ["setup.exe", "data.json", "backup.zip"]
# applyFilter
Input:    path = "/"
Input:    filterType = "EXTENSION"
Input:    filterParam = "txt"
Expected: ["readme.txt"]
# applyFilter
Input:    path = "/"
Input:    filterType = "PREFIX"
Input:    filterParam = "setup"
Expected: ["setup.exe", "setup.bat"]
```
