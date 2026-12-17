# Group Elements by Shared Properties

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/678969df11318cc872dd83e9/practice?questionId=67896bfb11318cc872dd83ea |

## Problem

Given a fixed-length list of data, where each element has a unique ID and three distinct properties. Two elements are considered duplicates if they share *any* of these properties.

Group elements based on shared properties, ensuring that each group contains all IDs connected through common properties. If an element has no shared properties with others, it forms its own separate group. You may return the groups in any order.

**Constraints:**
- Each element has exactly one unique ID and three string properties.
- The given input list should not be empty.

**Example 1:**

> **Input:** data = [["id1","p1","p2","p3"], ["id2","p1","p4","p5"], ["id3","p6","p7","p8"]]
> **Output:** [["id2","id1"],["id3"]]
> **Explanation:**
> - E1 and E2 share the property "p1", so they form one group: ["id2","id1"].
> - E3 does not share any property with E1 or E2, so it stands alone as ["id3"].

**Example 2:**
>  **Input:** data = [["id1","p1","p2","p3"], ["id2","p1","p4","p5"], ["id3","p5","p7","p8"]]
> **Output:** [["id1","id2","id3"]]

**Example 3:**
> **Input:** data = [["id1","p1","p2","p3"],["id2","p3","p4","p5"],["id3","p6","p7","p8"],["id4","p8","p9","p10"],["id5","p11","p12","p13"]]
> **Output:** [["id2","id1"],["id4","id3"],["id5"]]

## 推荐算法

**建立属性倒排表，用并查集合并间接相连的编号**

同一个属性值无论出现在三列中的哪一列，都能连接这些编号。让每个编号只与这组的第一个编号合并，就能达到两两相连的效果。一个编号同时属于多个属性组时，并查集会把这些组连起来。

有 n 条记录，每条含三个定长属性。按哈希平均常数时间计，只有路径压缩、未按秩合并的总时间上界为 O(n log(n + 1))，空间 O(n)。

## 伪代码

```text
把每个编号初始化成单独的集合
逐行读取三个属性，将编号加入每个属性值对应的名单
对每份名单，把第一个编号与其余编号逐个合并
    找到双方的根，沿途节点直接指向各自的根
    若根不同，就让其中一个根指向另一个根
再次遍历所有编号，按最终的根收集成员
返回所有组，未与别人共享属性的编号单独成组
```

## Solution

```java
import java.util.*;

class UnionFind {
    private Map<String, String> parent;

    public UnionFind(List<String> ids) {
        parent = new HashMap<>();
        for (String id : ids) {
            parent.put(id, id);
        }
    }

    public String find(String x) {
        if (!parent.get(x).equals(x)) {
            parent.put(x, find(parent.get(x))); // Path compression
        }
        return parent.get(x);
    }

    public void union(String x, String y) {
        String rootX = find(x);
        String rootY = find(y);
        if (!rootX.equals(rootY)) {
            parent.put(rootX, rootY);
        }
    }

    public Map<String, List<String>> getGroups() {
        Map<String, List<String>> groups = new HashMap<>();
        for (String id : parent.keySet()) {
            String rootId = find(id);
            groups.computeIfAbsent(rootId, k -> new ArrayList<>()).add(id);
        }
        return groups;
    }
}

class Solution {
    public List<List<String>> findDuplicates(String[][] data) {
        // Extract all IDs
        List<String> ids = new ArrayList<>();
        for (String[] row : data) {
            ids.add(row[0]);
        }

        // Initialize UnionFind with all IDs
        UnionFind uf = new UnionFind(ids);

        // Map each property to the list of element IDs that have it
        Map<String, List<String>> propertyMap = new HashMap<>();
        for (String[] row : data) {
            String id = row[0];
            for (int i = 1; i < row.length; i++) {
                String prop = row[i];
                propertyMap
                        .computeIfAbsent(prop, k -> new ArrayList<>())
                        .add(id);
            }
        }

        // Union elements that share properties
        for (List<String> samePropIds : propertyMap.values()) {
            for (int i = 1; i < samePropIds.size(); i++) {
                uf.union(samePropIds.get(0), samePropIds.get(i));
            }
        }

        // Collect groups of duplicates
        Map<String, List<String>> groupsMap = uf.getGroups();
        List<List<String>> duplicates = new ArrayList<>();
        for (List<String> group : groupsMap.values()) {
            // Convert each group to a List instead of a Set
            duplicates.add(new ArrayList<>(group));
        }

        return duplicates;
    }
}
```

## Signature

```java
public List<List<String>> findDuplicates(String[][] data)
```

## Test cases

**Case 1**

```
Input:    data = [["id1", "p1", "p2", "p3"], ["id2", "p1", "p4", "p5"], ["id3", "p6", "p7", "p8"]]
Expected: [["id2", "id1"], ["id3"]]
```

**Case 2**

```
Input:    data = [["id1", "p1", "p2", "p3"], ["id2", "p1", "p4", "p5"], ["id3", "p5", "p7", "p8"]]
Expected: [["id1", "id2", "id3"]]
```

**Case 3**

```
Input:    data = [["id1", "p1", "p2", "p3"], ["id2", "p3", "p4", "p5"], ["id3", "p6", "p7", "p8"], ["id4", "p8", "p9", "p10"], ["id5", "p11", "p12", "p13"]]
Expected: [["id2", "id1"], ["id4", "id3"], ["id5"]]
```

**Case 4**

```
Input:    data = [["id1", "p1", "p2", "p3"], ["id2", "p1", "p4", "p5"], ["id3", "p5", "p7", "p8"]]
Expected: [["id1", "id2", "id3"]]
```

**Case 5**

```
Input:    data = [["id1", "p1", "p2", "p3"], ["id2", "p4", "p5", "p6"], ["id3", "p7", "p8", "p9"]]
Expected: [["id1"], ["id2"], ["id3"]]
```
