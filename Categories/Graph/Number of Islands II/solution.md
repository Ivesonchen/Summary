# Number of Islands II

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 2 - Medium |

## Problem

A 2d grid map of m rows and n columns is initially filled with water. We may perform an addLand operation which turns the water at position (row, col) into a land. Given a list of positions to operate, count the number of islands after each addLand operation. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water and the given list of positions do not duplicate.

**Example**

```text
Given m = 3, n = 3, positions = [[0,0], [0,1], [1,2], [2,1]].
```

- Initially, the 2d grid grid is filled with water. (Assume 0 represents water and 1 represents land).

- 0 0 0
- 0 0 0
- 0 0 0

```text
Operation #1: addLand(0, 0) turns the water at grid[0][0] into a land.
```

- 1 0 0

```text
0 0 0   Number of islands = 1
```

- 0 0 0

```text
Operation #2: addLand(0, 1) turns the water at grid[0][1] into a land.
```

- 1 1 0

```text
0 0 0   Number of islands = 1
```

- 0 0 0

```text
Operation #3: addLand(1, 2) turns the water at grid[1][2] into a land.
```

- 1 1 0

```text
0 0 1   Number of islands = 2
```

- 0 0 0

```text
Operation #4: addLand(2, 1) turns the water at grid[2][1] into a land.
```

- 1 1 0

```text
0 0 1   Number of islands = 3
```

- 0 1 0

```text
We return the result as an array: [1, 1, 2, 3]
```

## 推荐算法

**只给新陆地分配编号，用并查集动态维护岛数**

每次填海先多出一座岛，再尝试与上下左右的陆地合并。两个邻格可能早已属于同一座岛，只有根不同时才把岛数减 1。用哈希表把格子映射到加入时的操作编号，无需给大片尚未出现的水域分配数组。

设有 K 次操作。哈希操作平均为常数时间，配合按大小合并和路径压缩，摊还时间 O(K·α(K))，α 为反阿克曼函数。映射和并查集占 O(K) 额外空间，结果占 O(K) 空间。

## 伪代码

```text
准备空的陆地编号表和并查集，岛数 ← 0
依次处理第 i 次操作 (r,c)：
    用长整数 r×n+c 作格子编号，若已是陆地，记录当前岛数并继续
    记录这个格子对应 i，新建大小为 1 的集合，岛数加 1
    遍历它在界内的四邻格：
        若邻格还没有陆地编号，跳过
        查找两地的根，沿途压缩路径
        若根不同，按大小合并，岛数减 1
    把合并后的岛数追加到结果
返回每次操作后的岛数列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> numIslands(int m, int n, int[][] positions) {
        Map<Long, Integer> land = new HashMap<>();
        int[] parent = new int[positions.length], size = new int[positions.length];
        List<Integer> result = new ArrayList<>();
        int[] dir = {-1, 0, 1, 0, -1};
        int islands = 0;
        for (int i = 0; i < positions.length; i++) {
            int r = positions[i][0], c = positions[i][1];
            long cell = (long) r * n + c;
            if (land.putIfAbsent(cell, i) != null) {
                result.add(islands);
                continue;
            }
            parent[i] = i;
            size[i] = 1;
            islands++;
            for (int d = 0; d < 4; d++) {
                int x = r + dir[d], y = c + dir[d + 1];
                if (x < 0 || x >= m || y < 0 || y >= n) continue;
                Integer neighbor = land.get((long) x * n + y);
                if (neighbor == null) continue;
                int a = find(parent, i), b = find(parent, neighbor);
                if (a == b) continue;
                if (size[a] < size[b]) {
                    int temp = a;
                    a = b;
                    b = temp;
                }
                parent[b] = a;
                size[a] += size[b];
                islands--;
            }
            result.add(islands);
        }
        return result;
    }

    private int find(int[] parent, int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }
}
```

## 原有笔记与解法

### 原始笔记

To-Do  visual simulation m * n 长的 array 存的是 root 的位置

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> numIslands(int m, int n, int[][] positions) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
      int count = 0;
      int[] roots = new int[m * n];
  
      Arrays.fill(roots, -1);
  
      int[][] dirs = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
  
      for(int[] p : positions){
        int root = n * p[0] + p[1];
        roots[root] = root;
        count ++;
        // 每添加一个位置的land count ++
  
        // 对于新加的位置的四周 检查有没有已经是land的地方
        for(int[] dir : dirs){
          int x = p[0] + dir[0];
          int y = p[1] + dir[1];
  
          int nb = n * x + y;
          if(x < 0 || x >= m || y < 0 || y >= n || roots[nb] == -1) continue; //不是land或者越界的地方就跳过
  
          //对于四周 去找 核心root
          int rootNb = findIsland(roots, nb);
          if(root != rootNb){
            roots[root] = rootNb; // 合并一下   更新本地的root值
            root = rootNb;        // 更新一下手里拿的 要比对的值   更新下一个方向要比对的值
            count --;
          }
        }
        res.add(count);
      }
      return res;
    }
  
    public int findIsland(int[] roots, int id){
      while(id != roots[id]) id = roots[id];
      return id;
    }
  }
```
