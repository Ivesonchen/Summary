# Depth Of Forest

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 2 - Medium |

## Problem

Determine what is the depth of the forest, the depth of the forest is the maximum depth of the trees in the forest.

**Examples**

```text
A = {2, 2, -1, 5, 5, -1, 3}, represnts the forest:

  2
```

- / \

```text
0   1
```

- and

```text
    5

   /  \

  3    4

 /
```

- 6

- The depth of the forest is 3(the depth of the second tree).

**Assumptions**

```text
The given array is not null or empty, all the elements in the array are in the range of [-1, N - 1] where N is the length of the array.
```

**Corner Cases**

- You should be able to identify that there could be a cycle in the forest, what if that is the case? Return -1

## 推荐算法

**沿父指针向上找已知深度，再逆序填写并检测环**

数组中的 −1 表示没有父节点，根本身算第 1 层。另用深度表区分未访问的 0、正在本条路径上的 −1 和已确定的正深度。遇到已知深度可以接着算，只有回到正在访问的节点才是环。每条链用显式栈逆序处理，不会因树太深而递归溢出。

设节点数为 n。每个节点最多一次入栈、一次出栈，时间 O(n)，深度表和路径栈占 O(n) 额外空间。

## 伪代码

```text
深度表全部置 0，最大深度 ← 0
遍历每个尚无深度的节点作为起点：
    沿父指针向上走，直到没有父节点或遇到深度表非零的节点
        每遇到一个新节点，就把它压栈并将它在深度表中标为 −1
    若停在深度标记为 −1 的节点，发现环，返回 −1
    若停在空父节点，令 d ← 0；否则 d ← 已知深度
    逐个弹栈，每次把 d 加 1 并记为该节点深度
    用 d 更新最大深度
返回整个森林的最大深度
```

## Solution

```java
import java.util.*;

class Solution {
    public int depth(int[] forest) {
        int[] depth = new int[forest.length];
        Deque<Integer> path = new ArrayDeque<>();
        int best = 0;
        for (int start = 0; start < forest.length; start++) {
            if (depth[start] > 0) continue;
            int v = start;
            while (v != -1 && depth[v] == 0) {
                path.push(v);
                depth[v] = -1;
                v = forest[v];
            }
            if (v != -1 && depth[v] == -1) return -1;
            int d = v == -1 ? 0 : depth[v];
            while (!path.isEmpty()) {
                depth[path.pop()] = ++d;
            }
            best = Math.max(best, d);
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int depth(int[] forest) {
      // Write your solution here
      int n = forest.length;
  
      int depth[] = new int[n];
  
      for(int i = 0; i < n; i++){
        fillDepth(forest, i, depth);
      }
  
      int res = Integer.MIN_VALUE;
  
      for(int i = 0; i < n; i++){
        res = Math.max(res, depth[i]);
      }
  
      return res;
    }
  
    public void fillDepth(int[] forest, int i, int[] depth){
      if(depth[i] != 0) return;
  
      if(forest[i] == -1){
        depth[i] = 1;
        return;
      }
  
      if(depth[forest[i]] == 0){
        fillDepth(forest, forest[i], depth);
      }
  
      depth[i] = depth[forest[i]] + 1;
    }
  }
```
