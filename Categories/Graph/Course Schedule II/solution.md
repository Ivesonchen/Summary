# Course Schedule II

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 3 - Hard |

## Problem

There are a total of n courses you have to take, labeled from 0 to n - 1.

```text
Some courses may have prerequisites, for example to take course 0 you have to first take course 1, which is expressed as a pair: [0,1]
```

Given the total number of courses and a list of prerequisite pairs, return the ordering of courses you should take to finish all courses.

There may be multiple correct orders, you just need to return one of them. If it is impossible to finish all courses, return an empty array.

For example:

```text
2, [[1,0]]
There are a total of 2 courses to take. To take course 1 you should have finished course 0. So the correct course order is [0,1]

4, [[1,0],[2,0],[3,1],[3,2]]
```

There are a total of 4 courses to take. To take course 3 you should have finished both courses 1 and 2.

```text
Both courses 1 and 2 should be taken after you finished course 0. So one correct course order is [0,1,2,3].
 Another correct ordering is[0,2,1,3].
```

**Note**

- The input prerequisites is a graph represented by a list of edges, not adjacency matrices. Read more about how a graph is represented.
- You may assume that there are no duplicate edges in the input prerequisites.

## 推荐算法

**按拓扑顺序输出课程，只在全部排完时交出课表**

先修课 b 修完，才能减少后续课 a 的待修条件，所以 [a,b] 对应 b 到 a 的有向边。每次取一门入度为 0 的课写入答案，它的所有先修课必然已经排在前面。多门课同时可选时任取一门即可。若环阻止了部分课程入队，不能把半张课表当成答案。

课程数 V，先修关系数 E。时间 O(V+E)，图、队列和入度表占 O(V+E) 额外空间，返回数组占 O(V) 空间。

## 伪代码

```text
为每门课记录后续课程和入度，边的方向是先修课到后续课
把所有入度为 0 的课程入队，课表的写入位置 ← 0
当还有可以修的课：
    从队首取出课程 u，写入课表，写入位置加 1
    对每门依赖 u 的课 v：
        入度[v] 减 1，恰好降为 0 时入队
若写入的课程数等于总数，返回课表
否则返回空数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> after = new ArrayList<>();
        int[] pending = new int[numCourses];
        for (int i = 0; i < numCourses; i++) after.add(new ArrayList<>());
        for (int[] pair : prerequisites) {
            after.get(pair[1]).add(pair[0]);
            pending[pair[0]]++;
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (pending[i] == 0) ready.add(i);
        }
        int[] order = new int[numCourses];
        int size = 0;
        while (!ready.isEmpty()) {
            int course = ready.remove();
            order[size++] = course;
            for (int v : after.get(course)) {
                if (--pending[v] == 0) ready.add(v);
            }
        }
        return size == numCourses ? order : new int[0];
    }
}
```

## 原有笔记与解法

### 原始笔记

基于 course schedule II 的 BFS 做法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
      // Write your solution here
      List<List<Integer>> graph = new ArrayList<>();
      for(int i = 0; i < numCourses; i++){
        graph.add(new ArrayList<Integer>());
      }
  
      int[] inDegree = new int[numCourses];
      List<Integer> res = new ArrayList<>();
  
      for(int[] edge : prerequisites){
        graph.get(edge[1]).add(edge[0]);
        inDegree[edge[0]]++;
      }
      Queue<Integer> queue = new LinkedList<>();
  
      for(int i = 0; i < numCourses; i++){
        if(inDegree[i] == 0) queue.offer(i);
      }
  
      while(!queue.isEmpty()){
        int cur = queue.poll();
        res.add(cur);
        for(Integer item : graph.get(cur)){
          inDegree[item]--;
          if(inDegree[item] == 0) queue.offer(item);
        }
      }
  
      if(res.size() != numCourses) res.clear();
      
      int[] resArray = new int[res.size()];
      for(int i = 0; i < res.size(); i++){
        resArray[i] = res.get(i);
      }
      return resArray;
    }
  }
```
