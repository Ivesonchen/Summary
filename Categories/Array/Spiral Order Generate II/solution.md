# Spiral Order Generate II

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 2 - Medium |

## Problem

Generate an M * N 2D array in spiral order clock-wise starting from the top left corner, using the numbers of 1, 2, 3, …, M * N in increasing order.

**Assumptions**

- M >= 0, N >= 0

**Examples**

```text
M = 3, N = 4, the generated matrix is

{ {1,  2,  3,  4}

  {10, 11, 12, 5},

  {9,  8,  7,  6} }
```

## 推荐算法

**用零标记空格，沿矩形边缘前进并在受阻时右转**

矩阵初始为零，而要填的数从 1 开始，所以格子本身就能表示是否访问过。先试着直走，若下一格越界或已有数字，就依次按右、下、左、上的顺序转向。总共写入 m × n 次，不用另建访问表。

填数时间 O(mn)，额外空间 O(1)。结果矩阵含 m 行和 mn 个整数，计入行数组的空间为 O(m + mn)。

## 伪代码

```text
计算总格数 m × n，若超出 int 范围则报告溢出
创建 m 行 n 列的全零矩阵，从左上角开始，初始向右
依次写入 1 到总格数：
    把当前编号填在所在格，若刚填完最后一格就结束
    查看前方相邻格
    如果前方越界或已填数，就顺时针右转一次
    沿确定的方向前进一步
返回矩阵
```

## Solution

```java
class Solution {
    public int[][] spiralGenerate(int m, int n) {
        int total = Math.multiplyExact(m, n);
        int[][] result = new int[m][n];
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        int r = 0, c = 0, direction = 0;
        for (int i = 0; i < total; i++) {
            result[r][c] = i + 1;
            if (i + 1 == total) break;
            int nr = r + dr[direction], nc = c + dc[direction];
            if (nr < 0 || nr >= m || nc < 0 || nc >= n || result[nr][nc] != 0) {
                direction = (direction + 1) % 4;
            }
            r += dr[direction];
            c += dc[direction];
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

依然使用 dx 和 dy这样的方向数组  模拟 螺旋状走路

```text
注意这样生成的题目  可以使用  res本身数组 作为判定 visited的 数组    因为没走过的地方 初始化就是0
```

### 原始代码（仅供对照）

```java
public class Solution {
    int[] dx = {0, 1, 0, -1};
    int[] dy = {1, 0, -1, 0};
    public int[][] spiralGenerate(int m, int n) {
      // Write your solution here
      int[][] res = new int[m][n];
  
      if(m == 0 || n == 0) return res;
  
      int[][] visited = new int[m][n];
      int counter = 1, x = 0, y = 0, direction = 0;
  
      while(counter <= m*n){
        res[x][y] = counter;
        visited[x][y] = 1;
        counter ++;
  
        direction = computeDirection(visited, x, y, direction, m, n);
        x += dx[direction];
        y += dy[direction];
      }
  
      return res;
    }
  
    public int computeDirection(int[][] visited, int x, int y, int direction, int m, int n){
      int nextX = x + dx[direction];
      int nextY = y + dy[direction];
  
      if(nextX >= 0 && nextX < m && nextY >= 0 && nextY < n && visited[nextX][nextY] == 0) {
        return direction;
      }
  
      return (direction + 1) % 4;
    }
  }
```
