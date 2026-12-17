# Level Order Task Scheduling

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/6938fd66b03e15724c2174bb/practice?questionId=693903ffb03e15724c2174c5 |

## Problem

*(This question is a variation of the LeetCode question [210. Course Schedule II](https://leetcode.com/problems/course-schedule-ii/). If you haven't completed that question yet, it is recommended to solve it first.)*

A company is asked to efficiently schedule a set of tasks, each identified by a unique, non-empty lowercase string. Tasks have dependencies: each dependency is a pair `[fromTask, toTask]`, meaning `fromTask` must finish before `toTask` can begin.

The company has **unlimited machines** available, so at any given time, all tasks that are ready (no unmet dependencies) can be run in parallel. Your job is to determine the schedule by grouping tasks that can be executed together at each time step. The schedule should be a list of groups, where:
- Each group contains all tasks that start at the same time.
- The order of groups reflects the overall execution order (earlier groups must finish before later groups can begin).
- Within each group, tasks must be ordered in **lexicographic** order.

Return an empty list if it's not possible to finish all tasks.

**Constraints:**
- 1 ≤ `dependencies.length` ≤ 10<sup>4</sup>
- Each dependency is a pair of two non-empty lowercase strings.
- Task names are unique across all dependencies.

**Example 1:**
> **Input:** dependencies = [["a", "b"], ["c", "d"], ["e", "f"]]
> **Output:** [["a", "c", "e"], ["b", "d", "f"]]
> **Explanation:** Tasks "a", "c", and "e" do not depend on any other task, so they can all start at the same time in the first group. "b" depends on "a", "d" depends on "c", and "f" depends on "e", so all three can only be started after their respective prerequisites have completed. They form the second group and can be run together.

**Example 2:**
> **Input:** dependencies = [["a", "b"], ["c", "b"]]
> **Output:** [["a", "c"], ["b"]]

**Example 3:**
> **Input:** dependencies = [["a", "b"], ["b", "a"]]
> **Output:** []

## 推荐算法

**按层做拓扑排序，每轮只安排轮初已就绪的任务**

入度表示还没完成的前置任务数，入度为零的任务可以一起执行。先固定这一轮的任务数，新解锁的任务就会留到下一轮。若还有任务却没有任何就绪项，剩余依赖中一定有环。

设任务数为 V，依赖数为 E，按固定长度任务名计。建图、遍历和各层排序的平均总时间 O(E+V log(V+1))，空间 O(V+E)。

## 伪代码

```text
对每条前置关系登记两个任务，建立从前置任务到后继的边并增加后继的入度
把所有入度为 0 的任务加入队列，已排任务数设为 0
队列非空时，记住轮初的队列长度
    恰好取出这么多项，加入本轮并累计已排任务数
    每取出一项，就将各后继的入度减 1，刚归零的后继排到队尾
    按字典序排列本轮的任务名，把这一组加入日程
若已排任务数不足任务总数，返回空列表，否则返回分组日程
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> parallelTaskOrder(List<List<String>> dependencies) {
        Map<String, List<String>> graph = new HashMap<>();
        Map<String, Integer> inDegree = new HashMap<>();

        for (List<String> dep : dependencies) {
            String from = dep.get(0);
            String to = dep.get(1);

            if (!graph.containsKey(from)) {
                graph.put(from, new ArrayList<>());
            }
            graph.get(from).add(to);

            if (!inDegree.containsKey(from)) {
                inDegree.put(from, 0);
            }
            if (!inDegree.containsKey(to)) {
                inDegree.put(to, 0);
            }
            int currentDegree = inDegree.get(to);
            inDegree.put(to, currentDegree + 1);
        }

        Set<String> allTasks = new HashSet<>();
        for (List<String> dep : dependencies) {
            allTasks.add(dep.get(0));
            allTasks.add(dep.get(1));
        }

        // Add tasks with no dependencies
        for (String task : allTasks) {
            if (!inDegree.containsKey(task)) {
                inDegree.put(task, 0);
            }
        }

        Queue<String> queue = new LinkedList<>();
        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }

        List<List<String>> result = new ArrayList<>();
        int processedCount = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<String> currentLevel = new ArrayList<>();

            // Process all tasks at current level
            for (int i = 0; i < levelSize; i++) {
                String task = queue.poll();
                currentLevel.add(task);
                processedCount++;

                // Process neighbors
                List<String> neighbors = graph.get(task);
                if (neighbors != null) {
                    for (String neighbor : neighbors) {
                        int currentNeighborDegree = inDegree.get(neighbor);
                        inDegree.put(neighbor, currentNeighborDegree - 1);
                        if (inDegree.get(neighbor) == 0) {
                            queue.offer(neighbor);
                        }
                    }
                }
            }

            Collections.sort(currentLevel);
            result.add(currentLevel);
        }

        if (processedCount != allTasks.size()) {
            return new ArrayList<>();
        }

        return result;
    }


}
```

## Signature

```java
public List<List<String>> parallelTaskOrder(List<List<String>> dependencies)
```

## Test cases

**Case 1**

```
Input:    dependencies = [["a", "b"], ["c", "d"], ["e", "f"]]
Expected: [["a", "c", "e"], ["b", "d", "f"]]
```

**Case 2**

```
Input:    dependencies = [["a", "b"], ["c", "b"]]
Expected: [["a", "c"], ["b"]]
```

**Case 3**

```
Input:    dependencies = [["a", "b"], ["b", "a"]]
Expected: []
```

**Case 4**

```
Input:    dependencies = [["a", "b"], ["b", "c"], ["a", "c"]]
Expected: [["a"], ["b"], ["c"]]
```

**Case 5**

```
Input:    dependencies = [["a", "b"], ["a", "c"], ["b", "d"], ["c", "d"], ["d", "e"]]
Expected: [["a"], ["b", "c"], ["d"], ["e"]]
```

**Case 6**

```
Input:    dependencies = [["x", "y"]]
Expected: [["x"], ["y"]]
```

**Case 7**

```
Input:    dependencies = []
Expected: []
```

**Case 8**

```
Input:    dependencies = [["a", "b"], ["b", "c"], ["c", "d"], ["d", "a"]]
Expected: []
```
