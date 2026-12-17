# Print Folder Path Given Node ID

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e8733480f69c7a0170688f/practice?questionId=68e8736a80f69c7a01706891 |

## Problem

You are given a folder hierarchy represented by three arrays: `idList`, `children`, and `nameList`, along with a `targetId`.

- `idList`: An array of distinct folder IDs.
- `children`: An array where `children[i]` contains the IDs of the direct children of the folder `idList[i]`.
- `nameList`: An array where `nameList[i]` is the name of the folder with ID `idList[i]`.
- `targetId`: The ID of the folder for which you need to find the full path.

The folders form a forest (a collection of trees). Folders that are not listed as children of any other folder are considered top-level folders. Your task is to find the path from a top-level folder down to the folder with the `targetId`.

The path should be returned as a single string, with folder names ordered from the top-level parent to the target folder, separated by commas. For instance, a path through "Users", "john", and "Documents" should be formatted as `"Users,john,Documents"`.

If the `targetId` is not found in the folder hierarchy, an empty string `""` should be returned.

**Constraints:**
- 1 ≤ `idList.length` = `children.length` = `nameList.length` ≤ 10⁵
- All `idList` values are unique.
- The folder structure is a valid forest with no cycles.

**Example 1:**
> **Input:** idList = [0, 3, 8, 9, 7, 5], children = [[7, 3, 8], [], [9], [], [], []], nameList = ["rootA", "docs3", "media8", "photo9", "tmp7", "archive5"], targetId = 9
> **Output:** "rootA,media8,photo9"
> **Explanation:** Folder 9 ("photo9") is inside folder 8 ("media8"), and folder 8 is inside folder 0 ("rootA"). Since "rootA" isn't a child of any other folder, it's a top-level root. The full path is the folder names from root to target: "rootA,media8,photo9".
>
> ```
>└─ id 0 : "rootA"
>    ├── id 7 : "tmp7"
>    ├── id 3 : "docs3"
>    └── id 8 : "media8"
>        └── id 9 : "photo9"

**Example 2:**
> **Input:** idList = [1, 2, 3], children = [[2], [3], []], nameList = ["Documents", "Work", "Report2024"], targetId = 3
> **Output:** "Documents,Work,Report2024"

**Example 3:**
> **Input:** idList = [0, 3, 8, 9, 7, 5], children = [[7, 3, 8], [], [9], [], [], []], nameList = ["folderR1", "folder3", "folder8", "folder9", "folder7", "folder5"], targetId = 5
> **Output:** "folder5"

## 推荐算法

**反向建立父目录索引，从目标逐层回溯**

目录构成森林，每个非顶层目录恰有一个父目录。因此不必从每棵树的根搜索。将孩子指回父目录后，从目标出发得到的是唯一的逆序路径，翻转一次即可输出。

共有 n 个目录，目标路径深度 h，输出长 L。建表和回溯平均时间 O(n + h)，总时间 O(n + L)，含结果空间 O(n + L)。

## 伪代码

```text
用对齐的编号表和名称表建立「目录编号 → 名称」索引
逐个读取孩子列表，把每个孩子的编号映射到当前目录编号
若目标编号不在名称表中，返回空字符串
从目标目录开始逐级向上
    收集当前目录名，若查不到父目录就停在顶层
    否则将父目录设为当前目录
把收集到的名字反转，用逗号连接并返回，不添加额外空格
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String findFolderPath(List<Integer> idList, List<List<Integer>> children, List<String> nameList, int targetId) {
        int n = idList.size();
        Map<Integer, String> idToName = new HashMap<>();
        Map<Integer, Integer> parentMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int nodeId = idList.get(i);
            idToName.put(nodeId, nameList.get(i));
        }

        // Build parent map
        for (int i = 0; i < n; i++) {
            int nodeId = idList.get(i);
            for (int childId : children.get(i)) {
                parentMap.put(childId, nodeId);
            }
        }

        // Check if targetId exists
        if (!idToName.containsKey(targetId)) {
            return "";
        }

        // Find path from targetId to root by backtracking
        List<String> path = new ArrayList<>();
        int currentId = targetId;

        while (idToName.containsKey(currentId)) {
            path.add(idToName.get(currentId));
            if (!parentMap.containsKey(currentId)) {
                // Reached a root node
                break;
            }
            currentId = parentMap.get(currentId);
        }

        // Reverse to get root-to-target path
        Collections.reverse(path);

        return String.join(",", path);
    }
}
```

## Signature

```java
public String findFolderPath(List<Integer> idList, List<List<Integer>> children, List<String> nameList, int targetId)
```

## Test cases

**Case 1**

```
Input:    idList = [0, 3, 8, 9, 7, 5]
Input:    children = [[7, 3, 8], [], [9], [], [], []]
Input:    nameList = ["rootA", "docs3", "media8", "photo9", "tmp7", "archive5"]
Input:    targetId = 9
Expected: "rootA,media8,photo9"
```

**Case 2**

```
Input:    idList = [1, 2, 3]
Input:    children = [[2], [3], []]
Input:    nameList = ["Documents", "Work", "Report2024"]
Input:    targetId = 3
Expected: "Documents,Work,Report2024"
```

**Case 3**

```
Input:    idList = [0, 3, 8, 9, 7, 5]
Input:    children = [[7, 3, 8], [], [9], [], [], []]
Input:    nameList = ["folderR1", "folder3", "folder8", "folder9", "folder7", "folder5"]
Input:    targetId = 5
Expected: "folder5"
```

**Case 4**

```
Input:    idList = [1, 2, 3, 4, 5, 6, 7]
Input:    children = [[2, 3], [4], [], [5, 6], [], [7], []]
Input:    nameList = ["Users", "john", "jane", "Documents", "Photos", "Work", "Invoice2024.pdf"]
Input:    targetId = 7
Expected: "Users,john,Documents,Work,Invoice2024.pdf"
```

**Case 5**

```
Input:    idList = [10, 20, 30, 40, 50]
Input:    children = [[20, 30], [40], [], [], []]
Input:    nameList = ["projects", "backend", "frontend", "api", "standalone"]
Input:    targetId = 40
Expected: "projects,backend,api"
```

**Case 6**

```
Input:    idList = [1, 2, 3]
Input:    children = [[2], [3], []]
Input:    nameList = ["home", "downloads", "archive"]
Input:    targetId = 99
Expected: ""
```

**Case 7**

```
Input:    idList = [100]
Input:    children = [[]]
Input:    nameList = ["Desktop"]
Input:    targetId = 100
Expected: "Desktop"
```

**Case 8**

```
Input:    idList = [0, 3, 8, 9, 7, 5]
Input:    children = [[7, 3, 8], [], [9], [], [], []]
Input:    nameList = ["folderR1", "folder3", "folder8", "folder9", "folder7", "folder5"]
Input:    targetId = 0
Expected: "folderR1"
```
