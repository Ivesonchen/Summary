# Spiral Order Traverse II

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 2 - Medium |

## Problem

Traverse an M * N 2D array in spiral order clock-wise starting from the top left corner. Return the list of traversal sequence.

**Assumptions**

- The 2D array is not null and has size of M * N where M, N >= 0

**Examples**

```text
{ {1,  2,  3,  4},

  {5,  6,  7,  8},

  {9, 10, 11, 12} }

the traversal sequence is [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
```

## 推荐算法

**交替走横段和竖段，每走完一段就缩短下一次的步数**

从左上角左侧一格出发，第一次向右要走 n 步，再向下只需走 m − 1 步，因为右上角已经读过。以后每次横走或竖走都比上一次同类路段少一步。走完右、下就改走左、上，直到某个方向没有可走的格子。

时间 O(mn)，保存坐标、方向和剩余步数只需 O(1) 空间，遍历结果占 O(mn) 空间。

## 伪代码

```text
答案 ← 空列表，若矩阵没有行或列就返回答案
坐标 ← (0, −1)，横步数 ← 列数，竖步数 ← 行数 − 1
方向 ← 正向，即向右、向下
当横步数大于 0 时：
    按当前方向横走指定步数，每步把到达的格子加入答案
    横步数减一，若竖步数为 0 就结束
    按当前方向竖走指定步数，每步记录到达的格子
    竖步数减一，反转横向和纵向的方向
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0 || matrix[0].length == 0) return result;
        int r = 0, c = -1;
        int horizontal = matrix[0].length, vertical = matrix.length - 1;
        int direction = 1;
        while (horizontal > 0) {
            for (int step = 0; step < horizontal; step++) {
                c += direction;
                result.add(matrix[r][c]);
            }
            horizontal--;
            if (vertical == 0) break;
            for (int step = 0; step < vertical; step++) {
                r += direction;
                result.add(matrix[r][c]);
            }
            vertical--;
            direction = -direction;
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

Thoughts:
- Keep visited
- keep moving until hit visited, then turn

### 原始代码（仅供对照）

```java
class Solution {
    int[] dx = {0, 1, 0, -1}; // RIGHT->DOWN->LEFT->UP
    int[] dy = {1, 0, -1, 0};

    //另一种表示direction的方式
    int[][] dir = {{0,1}, {1,0}, {0,-1}, {-1,0}};

    public List<Integer> spiralOrder(int[][] matrix) {
        // check edge case
        List<Integer> rst = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) {
            return rst;
        }
        
        int m = matrix.length;
        int n = matrix[0].length;
        // handle single col case
        if (n == 1) {
            for (int i = 0; i < m; i++) {
                rst.add(matrix[i][0]);
            }
            return rst;
        }

        // construct boolean visited[][], dx{}, dy{}
        boolean[][] visited = new boolean[m][n];

        // while keep moving until count == m*n
        int i = 0, x = 0, y = 0;
        int direction = 0;
        while (i < m * n) {
            i++;
            rst.add(matrix[x][y]);
            visited[x][y] = true;

            // compute x/y based on current direction
            direction = computeDirection(visited, x, y, direction); // 0 1 2 3 represent it's current moving direction
            x += dx[direction];
            y += dy[direction];
        }

        return rst;
    }

    //Tao-Lu
    //这个nextX 和 nextY 代表的 东西  有点另人头疼 注意一下 这个 computeDirection 的 套路
    private int computeDirection(boolean[][] visited, int x, int y, int currDirection) {
        int nextX = x + dx[currDirection];
        int nextY = y + dy[currDirection];

        // 另一种 dir 方向使用方式
        // int nextX = x + dir[currDirection][0];
        // int nextY = y + dir[currDirection][1];

        if (nextX >= 0 && nextX < visited.length && nextY >= 0 && nextY < visited[0].length && !visited[nextX][nextY]) {
            return currDirection;
        }
        return (currDirection + 1) % 4; // change to another direction   (loop in the direction array)
    }
}
```
