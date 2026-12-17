# Count Objects in Pin

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/681babe1a73bd75b806cb97a/practice?questionId=681bafaba73bd75b806cb981 |

## Problem

A pin grid is a 2D grid of pixels depicting a visual scene. Some regions on the grid form identifiable objects, such as accessories or clothing. An object is defined as a group of connected pixels (represented as `'*'`), while background pixels (represented as `'_'`) are not part of any object.

You are asked to identify all objects on a pin grid. And you are not given explicit information about which pixels belong to which object. Instead, you have access to a black-box API:

```java
boolean isSameObject(Pixel p1, Pixel p2)
```

This function returns `true` if and only if both `p1` and `p2` are part of the **same object** in the grid. It returns `false` if they belong to different objects, or if either pixel is part of the background.

Your task is to implement a method that determines how many distinct objects exist in the grid:

```java
int countObjects(Pixel[][] grid)
```

**Constraints:**
* You can only determine pixel relationships by calling `isSameObject()`.
* `$$1 ≤ $$` `grid.length`, `grid[0].length` `$$ ≤ 10⁴$$`

**Example:**
> **Input:** grid = [["\_","\*","\*","\*","\_"],
&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp;&nbsp; ["\_","\_","\*","\*","\_"],
&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp;&nbsp; ["\_","\_","\*","\*","\_"],
&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;["\_","\*","\*","\_","\_"]]
> **Output:** 3
> **Explanation:** The relationships among the hidden objects are shown below. By calling the `isSameObject()` function, you can identify three connected components in total, labeled as "X", "Y", and "Z" for clarity.
> <img src="https://res.cloudinary.com/algro/image/upload/v1748281491/production/post/681babe1a73bd75b806cb97a/s6ewp9l4ruzmjmsefmxi.png" alt="" height="200" width="200" />

## 推荐算法

**用像素自比识别背景，只沿同一对象的四邻边做广度优先搜索**

相邻的两个前景像素可能属于不同对象，不能只凭字符相同就连通。按示例和原实现采用上下左右连通。像素与自己比较也为假时就是背景。每次从一个未访问的前景点出发，恰好标完一个对象，孤立像素也会被计入。

设网格有 R 行 C 列，示例中提供 P 个前景像素。内存关系表初始化平均时间和空间 O(P)，搜索调用接口 O(RC) 次，单次平均 O(1) 时搜索时间 O(RC)，访问标记和队列空间 O(RC)。

## 伪代码

```text
示例接口按坐标记录对象编号，搜索只通过 isSameObject 判断像素关系
像素网格直接按坐标取值；若传入字符网格，下划线作背景，其他位置转为像素
逐格扫描，跳过已访问、空白或与自己不属于同一对象的像素
    新发现一个前景像素就将对象数加 1，标记并入队
    队列非空时取出一个位置，检查四个方向上未越界且未访问的邻格
        只有邻格非空且接口确认它与当前像素同属一个对象，才标记并入队
返回对象总数
```

## Solution

```java
import java.util.*;

class Pixel {
    int x, y;
    public Pixel(int x, int y) { this.x = x; this.y = y; }
}

class Relation {
    private record Position(int x, int y) {}
    private final Map<Position, Integer> objects = new HashMap<>();

    public Relation(List<List<Pixel>> pixels) {
        int id = 0;
        for (List<Pixel> object : pixels) {
            for (Pixel p : object) objects.put(new Position(p.x, p.y), id);
            id++;
        }
    }

    boolean isSameObject(Pixel p, Pixel q) {
        Integer id = objects.get(new Position(p.x, p.y));
        return id != null && id.equals(objects.get(new Position(q.x, q.y)));
    }
}

public class Solution {
    private final Relation relation;
    private static final int[][] DIRECTIONS = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public Solution(List<List<Pixel>> pixels) {
        relation = new Relation(pixels);
    }

    public int countObjects(Pixel[][] grid) {
        if (grid.length == 0) return 0;
        return count(grid.length, grid[0].length, (r, c) -> grid[r][c]);
    }

    public int countObjects(char[][] grid) {
        if (grid.length == 0) return 0;
        return count(grid.length, grid[0].length,
                     (r, c) -> grid[r][c] == '_' ? null : new Pixel(r, c));
    }

    private interface Grid {
        Pixel at(int row, int column);
    }

    private int count(int rows, int cols, Grid grid) {
        BitSet visited = new BitSet(rows * cols);
        Queue<Integer> queue = new ArrayDeque<>();
        int count = 0;
        for (int start = 0; start < rows * cols; start++) {
            if (visited.get(start)) continue;
            Pixel p = grid.at(start / cols, start % cols);
            if (p == null || !relation.isSameObject(p, p)) continue;
            count++;
            visited.set(start);
            queue.add(start);
            while (!queue.isEmpty()) {
                int current = queue.remove();
                int row = current / cols, col = current % cols;
                Pixel pixel = grid.at(row, col);
                for (int[] d : DIRECTIONS) {
                    int r = row + d[0], c = col + d[1];
                    if (r < 0 || r >= rows || c < 0 || c >= cols) continue;
                    int next = r * cols + c;
                    if (visited.get(next)) continue;
                    Pixel neighbor = grid.at(r, c);
                    if (neighbor != null && relation.isSameObject(pixel, neighbor)) {
                        visited.set(next);
                        queue.add(next);
                    }
                }
            }
        }
        return count;
    }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = [["X", "X", "X", "_", "_"], ["_", "Y", "Y", "_", "_"], ["Z", "Z", "_", "_", "_"]]
Expected: 3
```

**Case 2**

```
Input:    arg0 = [["_", "_"], ["_", "_"]]
Expected: 0
```

**Case 3**

```
Input:    arg0 = [["A", "A", "A"], ["A", "_", "A"], ["A", "A", "A"]]
Expected: 1
```

**Case 4**

```
Input:    arg0 = [["X", "_", "Y", "Y"], ["X", "_", "_", "Y"], ["X", "Z", "_", "W"], ["_", "Z", "W", "W"]]
Expected: 4
```

**Case 5**

```
Input:    arg0 = [["A", "_", "B", "_", "C"], ["_", "_", "_", "_", "_"], ["D", "_", "_", "_", "E"]]
Expected: 5
```
