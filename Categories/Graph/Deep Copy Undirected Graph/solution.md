# Deep Copy Undirected Graph

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/clone-graph/solution/> |

## Problem

Make a deep copy of an undirected graph, there could be cycles in the original graph.

**Assumptions**

- The given graph is not null https://leetcode.com/problems/clone-graph/solution/

## 推荐算法

**先为原节点登记唯一副本，再按邻接表连接副本**

用对象身份建立原节点到新节点的映射，不能只看 key。第一次遇到节点就登记副本，稍后再复制它的邻接表。这样即使走回环上的起点，也能复用已建的副本。每条邻接记录只照抄一次，不要额外添加反向边，否则无向边会重复。

设 V 为节点数，E 为邻接记录数。平均时间 O(V+E)，映射和队列占 O(V) 额外空间，新图占 O(V+E) 空间。

## 伪代码

```text
若列表为 null 或为空，沿用原接口返回 null
登记(节点)：
    若已有副本，直接返回副本
    新建同 key 的节点，登记映射，把副本加入结果，把原节点入队
    返回新副本
依输入顺序登记列表里的每个节点，覆盖所有分量
当队列不空：
    取出原节点 u，按原顺序遍历它的邻居 v
        将登记(v) 得到的副本追加到 u 的副本的邻接表
返回副本列表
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
    public List<GraphNode> copy(List<GraphNode> graph) {
        if (graph == null || graph.isEmpty()) return null;
        Map<GraphNode, GraphNode> copies = new IdentityHashMap<>();
        Queue<GraphNode> queue = new ArrayDeque<>();
        List<GraphNode> result = new ArrayList<>();
        for (GraphNode node : graph) register(node, copies, queue, result);
        while (!queue.isEmpty()) {
            GraphNode original = queue.remove();
            GraphNode clone = copies.get(original);
            for (GraphNode neighbor : original.neighbors) {
                clone.neighbors.add(register(neighbor, copies, queue, result));
            }
        }
        return result;
    }

    private GraphNode register(GraphNode node, Map<GraphNode, GraphNode> copies,
                               Queue<GraphNode> queue, List<GraphNode> result) {
        GraphNode clone = copies.get(node);
        if (clone == null) {
            clone = new GraphNode(node.key);
            copies.put(node, clone);
            result.add(clone);
            queue.add(node);
        }
        return clone;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
class GraphNode {
  public int key;
  public List<GraphNode> neighbors;
  public GraphNode(int key) {
    this.key = key;
    this.neighbors = new ArrayList<GraphNode>();
  }
}
```

### 原始代码（仅供对照）

```java
public class Solution {
    public List<GraphNode> copy(List<GraphNode> graph) {
      // Write your solution here.
      if(graph == null || graph.isEmpty()) return null;
  
      Map<GraphNode, GraphNode> map = new HashMap<>();
      for(GraphNode node : graph){
        if(!map.containsKey(node)){
          map.put(node, new GraphNode(node.key));
          dfs(node, map);
        }
      }
  
      return new ArrayList<GraphNode> (map.values());
    }
  
    public void dfs(GraphNode node, Map<GraphNode, GraphNode> map){
      GraphNode copy = map.get(node);
      for(GraphNode neighbor : node.neighbors){
        if(!map.containsKey(neighbor)){
          map.put(neighbor, new GraphNode(neighbor.key));
          dfs(neighbor, map);
        }
        copy.neighbors.add(map.get(neighbor));
      }
    }
  }
```
