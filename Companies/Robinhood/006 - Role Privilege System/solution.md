# Role Privilege System

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | GRAPH, SORTING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/6801bfbd6cd5d6c88778f209/practice?questionId=6801c3b66cd5d6c88778f20c |

## Problem

In an access‑control system, each role may have privileges explicitly **allowed** or **disallowed**, and can **inherit** privileges from other roles. Given a hierarchy of roles (a **Directed Acyclic Graph**) and per‑role allowed/disallowed privilege lists, determine the final set of privileges each role is permitted.

You are given:
- An integer `n` (roles are labeled `0` to `n-1`).
- A list `grants` of pairs `[from, to]`, meaning role `to` inherits from role `from`.
- `allowedList`: list of privileges (letters `'A'` - `'Z'`) explicitly allowed for roles in order.
- `disallowedList`: list of privileges explicitly disallowed for roles in order.

Return an array `answer` of length `n`, where `answer[i]` is the **sorted** list of effective privileges for role `i` after inheritance and removing any disallowed ones.

**Constraints:**
- 1 <= `n` <= 1000
- 0 <= `grants.length` <= `$$10^{\text{4}}$$`
- 0 <= `allowedList[i].length`, `disallowedList[i].length` <= 26
- No cycles in `grants` (the graph is a DAG).

**Example 1**
> **Input:** n = 3, grants = [[0, 1], [1, 2]], allowedList = [["B"], ["A"], []], disallowedList = [[], [], ["B"]]
> **Output:** [["B"], ["A", "B"], ["A"]]
> **Explanation:**
> - Role 0 only has privilege "B".
> - Role 1 inherits "B" and also has "A", so its privileges are ["A", "B"].
> - Role 2 inherits ["A", "B"] but has "B" disallowed, leaving only ["A"].

**Example 2**
> **Input:** n = 3, grants = [[0, 1], [0, 2]], allowedList = [["B"], ["A"], []], disallowedList = [[], [], ["B"]]
> **Output:** [["B"], ["A", "B"], []]

**Example 3**
> **Input:** n = 4, grants = [[0, 1], [1, 2], [1, 3]], allowedList = [["A", "B"], ["C"], ["D"], ["E"]], disallowedList = [[], ["B"], [], ["A"]]
> **Output:**  [["A", "B"], ["A", "C"], ["A", "C", "D"], ["C", "E"]]

## 推荐算法

**沿拓扑序分别传递允许集和禁止集，最后做差**

一个角色可能从多个父角色继承同一权限。如果只传每个父角色剩下的允许项，就会丢掉某条路径带来的禁止信息。等所有父角色都处理完，再把两类集合分别并入后代，最终任何来源的禁止都优先。

设有 n 个角色、m 条继承关系。权限固定为 26 种，每次集合合并和排序都有常数上界，平均时间 O(n + m)，空间 O(n + m)。

## 伪代码

```text
按授予方到继承方建边并统计入度，给每个角色建立自己的允许集和禁止集
把入度为 0 的角色入队
反复取出队首角色，追加到拓扑序中
    将每个直接继承者的入度减 1，降到 0 时入队
按拓扑序依次处理角色
    将该角色已汇总的允许集、禁止集分别并入每个直接继承者的对应集合
按角色编号从小到大，用允许集减去禁止集，把剩下的权限按字母升序排列
返回每个角色的权限列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> resolvePrivileges(int n, List<List<Integer>> grants, List<List<String>> allowedList, List<List<String>> disallowedList) {
        // Construct adjacency list, mapping each node to its adjacent nodes
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (List<Integer> grant : grants) {
            int frm = grant.get(0), to = grant.get(1);
            graph.get(frm).add(to);
            indegree[to]++;
        }

        // Initialize privilege sets
        List<Set<String>> allowedSets = new ArrayList<>();
        for (List<String> list : allowedList) {
            allowedSets.add(new HashSet<>(list));
        }
        List<Set<String>> disallowedSets = new ArrayList<>();
        for (List<String> list : disallowedList) {
            disallowedSets.add(new HashSet<>(list));
        }

        // Topological sort
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        List<Integer> topoOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            topoOrder.add(node);
            for (int neighbor : graph.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        // Propagate allowed privileges
        for (int node : topoOrder) {
            for (int neighbor : graph.get(node)) {
                // Inherit privileges from node to neighbor
                allowedSets.get(neighbor).addAll(allowedSets.get(node));
                // Update disallowed privileges from node to neighbor
                disallowedSets.get(neighbor).addAll(disallowedSets.get(node));
            }
        }

        // Apply disallowed privileges
        List<List<String>> answer = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Set<String> finalPrivs = new TreeSet<>(allowedSets.get(i));
            finalPrivs.removeAll(disallowedSets.get(i));
            answer.add(new ArrayList<>(finalPrivs));
        }
        return answer;
    }
}
```

## Signature

```java
public List<List<String>> resolvePrivileges(int n, List<List<Integer>> grants, List<List<String>> allowedList, List<List<String>> disallowedList)
```

## Test cases

**Case 1**

```
Input:    n = 3
Input:    grants = [[0, 1], [1, 2]]
Input:    allowedList = [["B"], ["A"], []]
Input:    disallowedList = [[], [], ["B"]]
Expected: [["B"], ["A", "B"], ["A"]]
```

**Case 2**

```
Input:    n = 3
Input:    grants = [[0, 1], [0, 2]]
Input:    allowedList = [["B"], ["A"], []]
Input:    disallowedList = [[], [], ["B"]]
Expected: [["B"], ["A", "B"], []]
```

**Case 3**

```
Input:    n = 4
Input:    grants = [[0, 1], [1, 2], [1, 3]]
Input:    allowedList = [["A", "B"], ["C"], ["D"], ["E"]]
Input:    disallowedList = [[], ["B"], [], ["A"]]
Expected: [["A", "B"], ["A", "C"], ["A", "C", "D"], ["C", "E"]]
```

**Case 4**

```
Input:    n = 5
Input:    grants = [[0, 1], [0, 2], [1, 3], [2, 4]]
Input:    allowedList = [["A", "B", "C"], ["D"], ["E"], ["F"], []]
Input:    disallowedList = [[], ["B"], ["C"], ["A", "E"], ["D"]]
Expected: [["A", "B", "C"], ["A", "C", "D"], ["A", "B", "E"], ["C", "D", "F"], ["A", "B", "E"]]
```

**Case 5**

```
Input:    n = 6
Input:    grants = [[0, 1], [0, 2], [1, 3], [2, 4], [4, 5]]
Input:    allowedList = [["A", "B"], [], [], ["C"], ["D"], []]
Input:    disallowedList = [[], ["A"], [], [], [], ["B"]]
Expected: [["A", "B"], ["B"], ["A", "B"], ["B", "C"], ["A", "B", "D"], ["A", "D"]]
```
