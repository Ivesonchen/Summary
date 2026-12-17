# Connect Points in 2D Matrix

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677593f60d31dc201f712036/practice?questionId=677595ec0d31dc201f712037 |

## Problem

You have an unbounded 2D matrix where each position can either be empty or hold a point. You need to implement three functions:
- `void addPoint(int row, int col)` to place a point at the given coordinates
- `boolean isConnected(int[] point1, int[] point2)` to check if two points can reach each other
- `int getMinSteps(int[] start, int[] end)` to find the shortest path between two points

A move from one point to another is considered valid if both points lie in the same row or the same column, and each valid move costs exactly one step. If it is impossible to find a path, return `-1`.

**Constraints:**
You can assume integer coordinates for the matrix and no upper limit to how many points can be added. All points exist in an unbounded 2D space, and each coordinate pair is unique.

**Example**
> **Input:**
["UnboundMatrix", "addPoint", "addPoint", "addPoint", "isConnected", "isConnected", "isConnected", "getMinSteps", "getMinSteps", "getMinSteps"]
>[[ ], [0, 2], [1, 2], [1, 4], [[0, 2], [1, 4]], [[1, 2], [1, 4]], [[0, 0], [1, 4]], [[0, 2], [1, 4]], [[1, 2], [1, 4]], [[0, 0], [1, 4]]]
>
>**Output:**
[nul, null, null, null, true, true, false, 2, 1, -1]
>
>**Explanation:**
>
> | **x/y** | **0**   | **1**   | **2**    | **3**   | **4**   |
> |-------------|---------|---------|----------|---------|---------|
> | **0**       | -  | -       | X | -       | -       |
> | **1**       | -       | -       | X | -       | X |
> | **2**       | -       | -       | -        | -       | -       |
>
> - `UnboundMatrix matrix = new UnboundMatrix();`
> - `matrix.addPoint(0, 2);` // Add a point at (0, 2).
> - `matrix.addPoint(1, 2);` // Add a point at (1, 2).
> - `matrix.addPoint(1, 4);` // Add a point at (1, 4).
> - `matrix.isConnected([0, 2], [1, 4]);` // Returns `true`. Points (0, 2) and (1, 4) are connected via (1, 2).
> - `matrix.isConnected([1, 2], [1, 4]);` // Returns `true`. Points (1, 2) and (1, 4) are directly connected.
> - `matrix.isConnected([0, 0], [1, 4]);` // Returns `false`. No path connects (0, 0) to (1, 4).
> - `matrix.getMinSteps([0, 2], [1, 4]);` // Returns `2`. Path: (0, 2) → (1, 2) → (1, 4).
> - `matrix.getMinSteps([1, 2], [1, 4]);` // Returns `1`. Path: (1, 2) → (1, 4).
> - `matrix.getMinSteps([0, 0], [1, 4]);` // Returns `-1`. No valid path exists from (0, 0) to (1, 4)

## 推荐算法

**行列双索引配合分层搜索，每条行列只展开一次**

只要两个已加入的点同行或同列，一步就能互相到达。无需分配整张无限网格，只为出现过的行列建立索引。第一次展开某行时已以最少步数考虑了行内所有点，以后不必再扫描整行。

存有 n 个点时，加入单点平均时间 O(1)，一次连通性或距离查询平均时间 O(n)，索引和查询空间 O(n)。

## 伪代码

```text
加入点时，把列号存到对应行中，同时把行号存到对应列中
查询距离时先检查两点是否都存在，缺少任一点就返回 −1
起点以距离 0 入队，记录本次查询已经展开的行和列
逐层取点，到达终点时返回当前层数
    若这一行尚未展开，标记该行，把其中未访问的点加入下一层
    同样处理这一列，点在入队时即标记，避免重复
队列耗尽返回 −1；连通性只看距离是否非负
```

## Solution

```java
import java.util.*;

public class UnboundMatrix {
    private record Point(int x, int y) {}
    private final Map<Integer, Set<Integer>> rows = new HashMap<>();
    private final Map<Integer, Set<Integer>> cols = new HashMap<>();

    public void addPoint(int x, int y) {
        rows.computeIfAbsent(x, k -> new HashSet<>()).add(y);
        cols.computeIfAbsent(y, k -> new HashSet<>()).add(x);
    }

    public boolean isConnected(int[] a, int[] b) {
        return getMinSteps(a, b) >= 0;
    }

    private boolean exists(int[] p) {
        return rows.containsKey(p[0]) && rows.get(p[0]).contains(p[1]);
    }

    public int getMinSteps(int[] start, int[] end) {
        if (!exists(start) || !exists(end)) return -1;
        Point source = new Point(start[0], start[1]);
        Point target = new Point(end[0], end[1]);
        Queue<Point> queue = new ArrayDeque<>();
        Set<Point> seen = new HashSet<>();
        Set<Integer> expandedRows = new HashSet<>(), expandedCols = new HashSet<>();
        seen.add(source);
        queue.add(source);
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int n = queue.size(); n > 0; n--) {
                Point p = queue.remove();
                if (p.equals(target)) return steps;
                if (expandedRows.add(p.x())) {
                    for (int y : rows.get(p.x())) {
                        Point next = new Point(p.x(), y);
                        if (seen.add(next)) queue.add(next);
                    }
                }
                if (expandedCols.add(p.y())) {
                    for (int x : cols.get(p.y())) {
                        Point next = new Point(x, p.y());
                        if (seen.add(next)) queue.add(next);
                    }
                }
            }
        }
        return -1;
    }
}
```

## Signature

```java
public void addPoint(int x, int y)
public boolean isConnected(int[] point1, int[] point2)
public int getMinSteps(int[] start, int[] end)
```

## Test cases

**Case 1**

```
# UnboundMatrix
Expected: null
# addPoint
Input:    x = 0
Input:    y = 2
Expected: null
# addPoint
Input:    x = 1
Input:    y = 2
Expected: null
# addPoint
Input:    x = 1
Input:    y = 4
Expected: null
# isConnected
Input:    point1 = [0, 2]
Input:    point2 = [1, 4]
Expected: true
# isConnected
Input:    point1 = [1, 2]
Input:    point2 = [1, 4]
Expected: true
# isConnected
Input:    point1 = [0, 0]
Input:    point2 = [1, 4]
Expected: false
# getMinSteps
Input:    start = [0, 2]
Input:    end = [1, 4]
Expected: 2
# getMinSteps
Input:    start = [1, 2]
Input:    end = [1, 4]
Expected: 1
# getMinSteps
Input:    start = [0, 0]
Input:    end = [1, 4]
Expected: -1
```

**Case 2**

```
# UnboundMatrix
Expected: null
# addPoint
Input:    x = 0
Input:    y = 1
Expected: null
# addPoint
Input:    x = 1
Input:    y = 4
Expected: null
# isConnected
Input:    point1 = [0, 1]
Input:    point2 = [1, 4]
Expected: false
# getMinSteps
Input:    start = [0, 1]
Input:    end = [1, 4]
Expected: -1
```

**Case 3**

```
# UnboundMatrix
Expected: null
# addPoint
Input:    x = 0
Input:    y = 0
Expected: null
# addPoint
Input:    x = 0
Input:    y = 1
Expected: null
# addPoint
Input:    x = 0
Input:    y = 2
Expected: null
# addPoint
Input:    x = 1
Input:    y = 2
Expected: null
# addPoint
Input:    x = 2
Input:    y = 2
Expected: null
# isConnected
Input:    point1 = [0, 0]
Input:    point2 = [2, 2]
Expected: true
# getMinSteps
Input:    start = [0, 0]
Input:    end = [2, 2]
Expected: 2
```

**Case 4**

```
# UnboundMatrix
Expected: null
# addPoint
Input:    x = 0
Input:    y = 0
Expected: null
# addPoint
Input:    x = 0
Input:    y = 1
Expected: null
# addPoint
Input:    x = 1
Input:    y = 0
Expected: null
# addPoint
Input:    x = 1
Input:    y = 1
Expected: null
# addPoint
Input:    x = 2
Input:    y = 1
Expected: null
# addPoint
Input:    x = 2
Input:    y = 2
Expected: null
# addPoint
Input:    x = 3
Input:    y = 2
Expected: null
# addPoint
Input:    x = 10
Input:    y = 10
Expected: null
# isConnected
Input:    point1 = [0, 0]
Input:    point2 = [3, 2]
Expected: true
# isConnected
Input:    point1 = [0, 1]
Input:    point2 = [2, 2]
Expected: true
# isConnected
Input:    point1 = [0, 0]
Input:    point2 = [10, 10]
Expected: false
# getMinSteps
Input:    start = [0, 0]
Input:    end = [3, 2]
Expected: 4
# getMinSteps
Input:    start = [0, 1]
Input:    end = [2, 2]
Expected: 2
# getMinSteps
Input:    start = [0, 0]
Input:    end = [10, 10]
Expected: -1
```

**Case 5**

```
# UnboundMatrix
Expected: null
# addPoint
Input:    x = 0
Input:    y = 0
Expected: null
# addPoint
Input:    x = 0
Input:    y = 2
Expected: null
# addPoint
Input:    x = 0
Input:    y = 4
Expected: null
# getMinSteps
Input:    start = [0, 0]
Input:    end = [0, 4]
Expected: 1
# isConnected
Input:    point1 = [0, 0]
Input:    point2 = [0, 4]
Expected: true
```
