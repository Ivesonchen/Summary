# Bipartite

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 1 - Basic |
| Source | <https://leetcode.com/problems/is-graph-bipartite/solution/> |

## Problem

Determine if an undirected graph is bipartite. A bipartite graph is one in which the nodes can be divided into two groups such that no nodes have direct edges to other nodes in the same group.

**Examples**

```text
1  --   2
    /
3  --   4
```

- is bipartite (1, 3 in group 1 and 2, 4 in group 2).

```text
1  --   2
    /   |
3  --   4
```

- is not bipartite.

**Assumptions**

- The graph is represented by a list of nodes, and the list of nodes is not null.

- https://leetcode.com/problems/is-graph-bipartite/solution/

## 推荐算法

**在每个连通分量中用 BFS 交替染两种颜色**

无向边要求两端颜色相反。给一个起点任选颜色后，同一分量内其余顶点的颜色就被路径上的边依次确定了。若某条边两端同色，整体交换两种颜色也无济于事。用节点对象本身记录颜色，不把 key 相同的不同对象当成同一顶点。

设 V 为节点数，E 为边数。哈希操作平均为常数时间时，时间 O(V+E)，颜色表和队列占 O(V) 额外空间。

## 伪代码

```text
按节点身份建立空颜色表
遍历输入列表中的每个节点：
    若已有颜色，跳过；否则涂成 1 并入队
    当队列不空：
        取出节点 u，查看它的每个邻居 v
            若 v 未染色，涂成与 u 相反的颜色并入队
            若 v 已染色且和 u 同色，返回假
所有分量都没有冲突，返回真
```

## Solution

```java
import java.util.*;

class GraphNode {
    public int key;
    public List<GraphNode> neighbors = new ArrayList<>();

    public GraphNode(int key) {
        this.key = key;
    }
}

class Solution {
    public boolean isBipartite(List<GraphNode> graph) {
        Map<GraphNode, Integer> color = new IdentityHashMap<>();
        Queue<GraphNode> queue = new ArrayDeque<>();
        for (GraphNode start : graph) {
            if (color.containsKey(start)) continue;
            color.put(start, 1);
            queue.add(start);
            while (!queue.isEmpty()) {
                GraphNode u = queue.remove();
                for (GraphNode v : u.neighbors) {
                    if (!color.containsKey(v)) {
                        color.put(v, -color.get(u));
                        queue.add(v);
                    } else if (color.get(v).equals(color.get(u))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
public class GraphNode {
  public int key;
  public List<GraphNode> neighbors;
  public GraphNode(int key) {
    this.key = key;
    this.neighbors = new ArrayList<GraphNode>();
  }
}
```

```text
BFS 应该是最好理解的 对于每个node 扩展出去 并记录应该的颜色   如果发现某一层的某一个node 颜色不符 就说明 false 了
```

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isBipartite(List<GraphNode> graph) {
      // write your solution here
      int n = graph.size();
      HashMap<Integer, Integer> colors = new HashMap<>();
  
  
      for(GraphNode node : graph){
        if(colors.get(node.key) != null) continue;
  
        Queue<GraphNode> queue = new LinkedList<>();
        queue.offer(node);
        colors.put(node.key, 1);    // Blue: 1; Red: -1.
  
        while(!queue.isEmpty()){
          GraphNode cur = queue.poll();
          for(GraphNode next : cur.neighbors){
            if(colors.get(next.key) == null){ // If this node hasn't been colored;
              colors.put(next.key, -colors.get(cur.key)); // Color it with a different color;
              queue.offer(next);
            } else {
              if(colors.get(next.key) != -colors.get(cur.key)) return false; // If it is colored and its color is different, return false;
            }
          }
        }
      }
      
      return true;
    }
  }
```
