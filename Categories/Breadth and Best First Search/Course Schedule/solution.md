# Course Schedule

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

There are `numCourses` courses labeled `0` to `numCourses - 1`. The array `prerequisites` contains pairs `[a, b]` meaning course `b` must be taken before course `a`. Return `true` if it is possible to finish all courses, i.e. the prerequisite graph contains no cycle.

**Assumptions**

- Prerequisite pairs are unique.

**Examples**

```text
numCourses = 2, prerequisites = [[1,0]]         -> true  (take 0, then 1)
numCourses = 2, prerequisites = [[1,0],[0,1]]   -> false (cyclic dependency)
```

## 推荐算法

**用入度队列逐门消去没有先修要求的课程**

把 [a,b] 画成 b 指向 a 的边，入度就是还没修完的先修课数。只有入度降到 0 的课才能入队。若队列空了还有课没修，每门剩下的课都依赖另一门剩下的课，沿依赖追下去必然遇到环。

设课程数为 V，先修关系数为 E。建图和遍历共需 O(V+E) 时间，邻接表、入度和队列共占 O(V+E) 额外空间。

## 伪代码

```text
为每门课建空的后续课程表，入度全部置 0
对每对 [a,b]，把 a 加到 b 的后续表，入度[a] 加 1
将所有入度为 0 的课程入队，已修门数 ← 0
当队列不空：
    取出课程 b，已修门数加 1
    对 b 的每门后续课 a：
        入度[a] 减 1，若变成 0 则将 a 入队
返回 已修门数是否等于课程总数
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> next = new ArrayList<>();
        int[] degree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) next.add(new ArrayList<>());
        for (int[] pair : prerequisites) {
            next.get(pair[1]).add(pair[0]);
            degree[pair[0]]++;
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (degree[i] == 0) ready.add(i);
        }
        int finished = 0;
        while (!ready.isEmpty()) {
            int course = ready.remove();
            finished++;
            for (int after : next.get(course)) {
                if (--degree[after] == 0) ready.add(after);
            }
        }
        return finished == numCourses;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public boolean canFinish(int numCourses, int[][] prerequisites) {
      int[] inDegree = new int[numCourses];
      Map<Integer, List<Integer>> adjcent = new HashMap<>();
      Set<Integer> seen = new HashSet<>();
      
      for(int[] line : prerequisites) {
          inDegree[line[0]] ++;
          List<Integer> temp = adjcent.getOrDefault(line[1], new ArrayList<>());
          temp.add(line[0]);
          adjcent.put(line[1], temp);
      }
      
      Queue<Integer> queue = new LinkedList<>();
      
      for(int i = 0; i < inDegree.length; i++) {
          if(inDegree[i] == 0) queue.offer(i);
      }
      
      while(!queue.isEmpty()) {
          int cur = queue.poll();
          seen.add(cur);
          List<Integer> ad = adjcent.get(cur);
          if(ad == null) continue;
          for(int i = 0; i < ad.size(); i++) {
              if(--inDegree[ad.get(i)] == 0) queue.offer(ad.get(i));
          }
      }
      
      return seen.size() == numCourses;
  }
}
```
