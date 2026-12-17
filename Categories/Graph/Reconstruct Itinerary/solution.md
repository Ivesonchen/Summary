# Reconstruct Itinerary

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 3 - Hard |
| Source | <https://github.com/grandyang/leetcode/issues/332> |

## Problem

```text
Given a list of airline tickets represented by pairs of departure and arrival airports [from, to],
```

reconstruct the itinerary in order. All of the tickets belong to a man who departs from JFK. Thus, the itinerary must begin with JFK.

**Note**

- If there are multiple valid itineraries, you should return the itinerary that has the smallest lexical order when read as a single string.

```text
For example, the itinerary ["JFK", "LGA"] has a smaller lexical order than ["JFK", "LGB"].
```

- All airports are represented by three capital letters (IATA code).

- You may assume all tickets form at least one valid itinerary.
- Example 1:

```text
tickets = [["MUC", "LHR"], ["JFK", "MUC"], ["SFO", "SJC"], ["LHR", "SFO"]]
Return ["JFK", "MUC", "LHR", "SFO", "SJC"].
```

- Example 2:

```text
tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
Return ["JFK","ATL","JFK","SFO","ATL","SFO"].
Another possible reconstruction is ["JFK","SFO","ATL","JFK","ATL","SFO"]. But it is larger in lexical order.
```

- https://github.com/grandyang/leetcode/issues/332

## 推荐算法

**按目的地字典序取票，用 Hierholzer 算法逆序拼接行程**

机票是有向边，同一航线的两张票也必须分别使用。机场可以重复到达，消耗的是边而不是顶点。优先试字典序最小的目的地，但不要立刻写进答案。若这一步提前走到死路，它只能放在行程末尾。用尽出边才从栈中退出并写到答案头部，就能把可绕回来的行程插到前面。

设有 E 张票，机场代码长度固定。建堆、取票和拼接平均共需 O(E log(E+1)) 时间，邻接堆与栈占 O(E+1) 额外空间，结果有 E+1 个机场。

## 伪代码

```text
按出发机场分组，把每张票的目的地放入对应的字典序最小堆
把 JFK 压入路径栈，准备空的行程链表
当栈不空：
    查看栈顶机场 u
    若 u 还有机票，从堆中取出最小目的地并压栈，不归还这张票
    否则弹出 u，把它插到行程链表头部
返回从 JFK 开始的完整行程
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> findItinerary(String[][] tickets) {
        Map<String, PriorityQueue<String>> outgoing = new HashMap<>();
        for (String[] ticket : tickets) {
            outgoing.computeIfAbsent(ticket[0], key -> new PriorityQueue<>()).add(ticket[1]);
        }
        Deque<String> path = new ArrayDeque<>();
        LinkedList<String> route = new LinkedList<>();
        path.push("JFK");
        while (!path.isEmpty()) {
            PriorityQueue<String> choices = outgoing.get(path.peek());
            if (choices != null && !choices.isEmpty()) {
                path.push(choices.remove());
            } else {
                route.addFirst(path.pop());
            }
        }
        return route;
    }
}
```

## 原有笔记与解法

### 原始笔记

每张机票都是有向图的一条边，我们需要找出一条经过所有边的路径，那么DFS不是我们的不二选择。

```text
  先来看递归的结果，我们首先把图建立起来，通过邻接链表来建立。
  由于题目要求解法按字母顺序小的，那么我们考虑用multiset，可以自动排序。
  等我们图建立好了以后，从节点JFK开始遍历，只要当前节点映射的multiset里有节点，我们取出这个节点，将其在multiset里删掉，
  然后继续递归遍历这个节点，由于题目中限定了一定会有解，那么等图中所有的multiset中都没有节点的时候，我们把当前节点存入结果中，
  然后再一层层回溯回去，将当前节点都存入结果，
```

DFS

### 原始代码（仅供对照）

```java
public class Solution {
    public List<String> findItinerary(String[][] tickets) {
      // Write your solution here
      Map<String, PriorityQueue<String>> targets = new HashMap<>();
      List<String> route = new LinkedList<>();
  
      for(String[] ticket : tickets){
        PriorityQueue<String> temp = targets.getOrDefault(ticket[0], new PriorityQueue<>());
        temp.add(ticket[1]);
        targets.put(ticket[0], temp);
      }
  
      dfs(targets, route, "JFK");
  
      return route;
    }
  
    public void dfs(Map<String, PriorityQueue<String>> targets, List<String> route, String airport){
      while(targets.containsKey(airport) && !targets.get(airport).isEmpty()){
        String next = targets.get(airport).poll();
  
        dfs(targets, route, next);
      }
      route.add(0, airport); // 当 没有 下一个airport 可去的时候 加入头
    }
  }

// iterative
  public List<String> findItinerary(String[][] tickets) {
    Map<String, PriorityQueue<String>> targets = new HashMap<>();
    for (String[] ticket : tickets)
        targets.computeIfAbsent(ticket[0], k -> new PriorityQueue()).add(ticket[1]);
    List<String> route = new LinkedList();
    Stack<String> stack = new Stack<>();
    stack.push("JFK");

    while (!stack.empty()) {
        while (targets.containsKey(stack.peek()) && !targets.get(stack.peek()).isEmpty())
            stack.push(targets.get(stack.peek()).poll());
        route.add(0, stack.pop());
    }
    return route;
}
```
