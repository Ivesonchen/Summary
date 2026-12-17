# File System Permissions

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d184e717b72775cc49c04d/practice?questionId=69d184ef17b72775cc49c04e |

## Problem

Design a file system permission management system that models a hierarchical structure of **Team**, **Folder**, and **File** entities:
- A Team is a top-level organizational unit that can directly contain folders and files.
- A Folder can contain sub-folders and files, and may itself be contained within a team or another folder.
- A File is a leaf entity with no children.

Each entity has a unique identifier (`uuid`) and an array of user IDs (`userIds`) representing users with direct access. Access follows an inheritance rule: if a user has direct access to any entity, they automatically gain access to **all** descendants of that entity, recursively.

The system is initialized from three arrays representing the entity types. Each entity is serialized as an array:
- Team: `[uuid, folderIds, fileIds, userIds]`
- Folder: `[uuid, folderIds, fileIds, userIds]`
- File: `[uuid, userIds]`

Implement the `FileSystemPermissions` class:

- `FileSystemPermissions(List<Team> teams, List<Folder> folders, List<File> files)` Initializes the file system hierarchy from the given entities. The hierarchy forms a valid forest where each folder or file has at most one parent.

- `List<String> getTopmostAccessibleNodes(String userId)` Returns the **minimum** set of entity UUIDs whose subtrees together cover every entity the user can access (directly or by inheritance). Each returned UUID must correspond to an entity where the user has **direct** access. Returns an empty array if the user has no access to any entity.

**Constraints:**
- 1 ≤ total number of entities (teams + folders + files) ≤ `$$10^4$$`
- All `uuid` values are unique, non-empty strings
- All IDs referenced in `folderIds` and `fileIds` are guaranteed to exist
- The hierarchy forms a valid forest (no cycles)
- `getTopmostAccessibleNodes` may be called multiple times with different user IDs

**Example:**

> **Input:**
> ["FileSystemPermissions", "getTopmostAccessibleNodes", "getTopmostAccessibleNodes"]
>
> teams = [["Team1", ["Folder1", "Folder2"], [], []]]
>
> folders = [["Folder1", [], ["File1", "File2"], ["userA"]], ["Folder2", ["Folder3"], [], []], ["Folder3", [], [], ["userA"]]]
>
> files = [["File1", ["userA"]], ["File2", []]]
>
> [[teams, folders, files], ["userA"], ["userB"]]
>
> **Output:**
> [null, ["Folder1", "Folder3"], []]
>
> **Explanation:**
> <img src="https://assets.hack2hire.com/post/69d184e717b72775cc49c04d/030700dc-cc65-4702-add6-3e0baaf79fcc_20260508.png" alt="" height="250" width="470" />
> * `FileSystemPermissions fsp = new FileSystemPermissions(teams, folders, files);` // Initializes the hierarchy with "Team1" at the root, "Folder1" and "Folder2" as its children, "File1" and "File2" under "Folder1", and "Folder3" under "Folder2".
> * `fsp.getTopmostAccessibleNodes("userA");` // Returns ["Folder1", "Folder3"]. "userA" has direct access to "Folder1", "File1", and "Folder3". "File1" is a child of "Folder1", so "Folder1" already covers "File1" through inheritance. "Folder1" and "Folder3" are in separate subtrees, so both are needed.
> * `fsp.getTopmostAccessibleNodes("userB");` // Returns []. "userB" has no direct access to any entity.

## 推荐算法

**在权限森林中从根往下找每条路径上首个直接授权节点**

用户在某个节点有直接权限，就能访问整个子树。选中它后再返回任一后代都是多余的。反过来，如果祖先都没授权，子树中的授权也不能覆盖当前节点，所以当前节点一旦直接授权就必须选。

设实体数 n，直接授权记录共 a 条。建表平均时间和空间 O(n + a)。查询访问 v 个节点时平均时间 O(v)，栈和结果空间最坏 O(n)。

## 伪代码

```text
为每个实体登记直接授权用户集合和子节点列表，文件没有子节点
收集所有被列为子节点的编号，其余实体就是各棵树的根
查询时把所有根放入待查栈，准备空结果
    弹出一个节点，若用户在直接授权集合中，记录该编号，不再访问其后代
    否则按逆序把直接子节点压栈，继续逐个检查
栈空时返回记录的编号，没有任何授权则返回空列表
```

## Solution

```java
import java.util.*;

class Team {
    String uuid;
    List<String> folderIds, fileIds, userIds;

    Team(String uuid, List<String> folderIds, List<String> fileIds, List<String> userIds) {
        this.uuid = uuid;
        this.folderIds = folderIds;
        this.fileIds = fileIds;
        this.userIds = userIds;
    }
}

class Folder {
    String uuid;
    List<String> folderIds, fileIds, userIds;

    Folder(String uuid, List<String> folderIds, List<String> fileIds, List<String> userIds) {
        this.uuid = uuid;
        this.folderIds = folderIds;
        this.fileIds = fileIds;
        this.userIds = userIds;
    }
}

class File {
    String uuid;
    List<String> userIds;
    File(String uuid, List<String> userIds) {
        this.uuid = uuid;
        this.userIds = userIds;
    }
}

class FileSystemPermissions {
    private final Map<String, Set<String>> direct = new LinkedHashMap<>();
    private final Map<String, List<String>> children = new HashMap<>();
    private final List<String> roots = new ArrayList<>();

    public FileSystemPermissions(List<Team> teams, List<Folder> folders, List<File> files) {
        for (Team t : teams) register(t.uuid, t.folderIds, t.fileIds, t.userIds);
        for (Folder f : folders) register(f.uuid, f.folderIds, f.fileIds, f.userIds);
        for (File f : files) register(f.uuid, List.of(), List.of(), f.userIds);

        Set<String> hasParent = new HashSet<>();
        for (List<String> childIds : children.values()) hasParent.addAll(childIds);
        for (String id : direct.keySet()) if (!hasParent.contains(id)) roots.add(id);
    }

    private void register(String id, List<String> folders, List<String> files, List<String> users) {
        direct.put(id, new HashSet<>(users));
        List<String> childIds = new ArrayList<>(folders);
        childIds.addAll(files);
        children.put(id, childIds);
    }

    public List<String> getTopmostAccessibleNodes(String userId) {
        List<String> result = new ArrayList<>();
        Deque<String> pending = new ArrayDeque<>(roots);
        while (!pending.isEmpty()) {
            String id = pending.pop();
            if (direct.get(id).contains(userId)) {
                result.add(id);
                continue;
            }
            List<String> childIds = children.get(id);
            for (int i = childIds.size() - 1; i >= 0; i--) pending.push(childIds.get(i));
        }
        return result;
    }
}
```

## Signature

```java
public List<String> getFewest(String userId)
```

## Test cases

**Case 1**

```
# FileSystemPermissions
Input:    arg0 = [{"uuid":"Team1","folderIds":["Folder1","Folder2"],"fileIds":[],"userIds":[]}]
Input:    arg1 = [{"uuid":"Folder1","folderIds":[],"fileIds":["File1","File2"],"userIds":["userA"]}, {"uuid":"Folder2","folderIds":["Folder3"],"fileIds":[],"userIds":[]}, {"uuid":"Folder3","folderIds":[],"fileIds":[],"userIds":["userA"]}]
Input:    arg2 = [{"uuid":"File1","userIds":["userA"]}, {"uuid":"File2","userIds":[]}]
Expected: null
# getFewest
Input:    userId = "userA"
Expected: ["Folder1", "Folder3"]
# getFewest
Input:    userId = "userB"
Expected: []
```

**Case 2**

```
# FileSystemPermissions
Input:    arg0 = [{"uuid":"Team1","folderIds":["Folder1","Folder2"],"fileIds":[],"userIds":["userA"]}]
Input:    arg1 = [{"uuid":"Folder1","folderIds":[],"fileIds":["File1"],"userIds":["userA"]}, {"uuid":"Folder2","folderIds":[],"fileIds":[],"userIds":[]}]
Input:    arg2 = [{"uuid":"File1","userIds":["userA"]}]
Expected: null
# getFewest
Input:    userId = "userA"
Expected: ["Team1"]
```

**Case 3**

```
# FileSystemPermissions
Input:    arg0 = [{"uuid":"T1","folderIds":["F1"],"fileIds":[],"userIds":["admin"]}]
Input:    arg1 = [{"uuid":"F1","folderIds":[],"fileIds":["FileA","FileB"],"userIds":["userA"]}]
Input:    arg2 = [{"uuid":"FileA","userIds":["userB"]}, {"uuid":"FileB","userIds":[]}]
Expected: null
# getFewest
Input:    userId = "admin"
Expected: ["T1"]
# getFewest
Input:    userId = "userA"
Expected: ["F1"]
# getFewest
Input:    userId = "userB"
Expected: ["FileA"]
# getFewest
Input:    userId = "nobody"
Expected: []
```

**Case 4**

```
# FileSystemPermissions
Input:    arg0 = [{"uuid":"TeamA","folderIds":["FA1"],"fileIds":[],"userIds":[]}, {"uuid":"TeamB","folderIds":["FB1"],"fileIds":[],"userIds":[]}]
Input:    arg1 = [{"uuid":"FA1","folderIds":[],"fileIds":["FileA1"],"userIds":["user1"]}, {"uuid":"FB1","folderIds":[],"fileIds":["FileB1"],"userIds":[]}]
Input:    arg2 = [{"uuid":"FileA1","userIds":[]}, {"uuid":"FileB1","userIds":["user1"]}]
Expected: null
# getFewest
Input:    userId = "user1"
Expected: ["FA1", "FileB1"]
```

**Case 5**

```
# FileSystemPermissions
Input:    arg0 = [{"uuid":"T","folderIds":["F1"],"fileIds":[],"userIds":[]}]
Input:    arg1 = [{"uuid":"F1","folderIds":["F2"],"fileIds":[],"userIds":[]}, {"uuid":"F2","folderIds":["F3"],"fileIds":[],"userIds":["userX"]}, {"uuid":"F3","folderIds":[],"fileIds":["File1"],"userIds":[]}]
Input:    arg2 = [{"uuid":"File1","userIds":["userX"]}]
Expected: null
# getFewest
Input:    userId = "userX"
Expected: ["F2"]
```
