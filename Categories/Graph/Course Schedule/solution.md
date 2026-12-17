# Course Schedule

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 3 - Hard |
| Source | <https://github.com/grandyang/leetcode/issues/207> |

## Problem

There are a total of n courses you have to take, labeled from 0 to n - 1.

```text
Some courses may have prerequisites, for example to take course 0 you have to first take course 1, which is expressed as a pair: [0,1]
```

Given the total number of courses and a list of prerequisite pairs, is it possible for you to finish all courses?

For example:

```text
2, [[1,0]]
```

There are a total of 2 courses to take. To take course 1 you should have finished course 0. So it is possible.

```text
2, [[1,0],[0,1]]
```

There are a total of 2 courses to take. To take course 1 you should have finished course 0, and to take course 0 you should also have finished course 1. So it is impossible.

**Note**

- The input prerequisites is a graph represented by a list of edges, not adjacency matrices. Read more about how a graph is represented.
- You may assume that there are no duplicate edges in the input prerequisites.

- https://github.com/grandyang/leetcode/issues/207

## 推荐算法

**沿先修依赖做三色 DFS，区分正在检查和已经完成**

从课程 a 指向它必须先修的 b，沿边追问还缺哪门课。走回当前搜索栈中的课程才说明循环依赖。若遇到已检查完的课程，说明不同课程共用一门先修课，可以直接跳过。用栈和每门课的下一个邻居下标模拟递归，避免长链耗尽调用栈。

设有 V 门课、E 对先修关系。每门课入栈一次，每条依赖只看一次，时间 O(V+E)，含邻接表的额外空间 O(V+E)。

## 伪代码

```text
对每对 [a,b]，把 b 加入 a 的先修表；所有课初始为未检查
遍历每门未检查的课，将它设为检查中并压栈
    当栈不空：
        看栈顶课程 u
        若 u 的先修课都已查看，标为已完成，弹栈，继续
        取 u 的下一门先修课 v，并把 u 的查看位置向后移一格
        若 v 正在检查，返回假
        若 v 未检查，标为检查中并压栈；已完成的 v 直接跳过
所有依赖都查完，返回真
```

## Solution

```java
import java.util.*;

class Solution {
    private enum State { NEW, ACTIVE, DONE }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> needs = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) needs.add(new ArrayList<>());
        for (int[] pair : prerequisites) needs.get(pair[0]).add(pair[1]);
        State[] state = new State[numCourses];
        Arrays.fill(state, State.NEW);
        int[] next = new int[numCourses];
        Deque<Integer> path = new ArrayDeque<>();
        for (int start = 0; start < numCourses; start++) {
            if (state[start] != State.NEW) continue;
            state[start] = State.ACTIVE;
            path.push(start);
            while (!path.isEmpty()) {
                int u = path.peek();
                if (next[u] == needs.get(u).size()) {
                    state[u] = State.DONE;
                    path.pop();
                    continue;
                }
                int v = needs.get(u).get(next[u]++);
                if (state[v] == State.ACTIVE) return false;
                if (state[v] == State.NEW) {
                    state[v] = State.ACTIVE;
                    path.push(v);
                }
            }
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始笔记

BFS

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
      // Write your solution here
      List<List<Integer>> graph = new ArrayList<>(numCourses);
      for(int i = 0; i < numCourses; i++){
        graph.add(new ArrayList<Integer>());
      }
      int[] inDegree = new int[numCourses];
  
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
        for(Integer item : graph.get(cur)){
          inDegree[item] --;
          if(inDegree[item] == 0) queue.offer(item);
        }
      }
  
      for(int i = 0; i < numCourses; i++){
        if(inDegree[i] != 0) return false;
      }
      return true;
    }
  }

  // DFS
  class Solution {
    public:
        bool canFinish(int numCourses, vector<vector<int>>& prerequisites) {
            vector<vector<int>> graph(numCourses, vector<int>());
            vector<int> visit(numCourses);
            for (auto a : prerequisites) {
                graph[a[1]].push_back(a[0]);
            }
            for (int i = 0; i < numCourses; ++i) {
                if (!canFinishDFS(graph, visit, i)) return false;
            }
            return true;
        }
        bool canFinishDFS(vector<vector<int>>& graph, vector<int>& visit, int i) {
            if (visit[i] == -1) return false;
            if (visit[i] == 1) return true;
            visit[i] = -1;
            for (auto a : graph[i]) {
                if (!canFinishDFS(graph, visit, a)) return false;
            }
            visit[i] = 1;
            return true;
        }
    };
```
