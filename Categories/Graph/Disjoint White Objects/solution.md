# Disjoint White Objects

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 1 - Basic |

## Problem

In a 2D black image there are some disjoint white objects with arbitrary shapes, find the number of disjoint white objects in an efficient way.

By disjoint, it means there is no white pixels that can connect the two objects, there are four directions to move to a neighbor pixel (left, right, up, down).

Black is represented by 1’s and white is represented by 0’s.

**Assumptions**

- The given image is represented by a integer matrix and all the values in the matrix are 0 or 1
- The given matrix is not null

**Examples**

- the given image is

```text
    0  0  0  1
    1  0  1  1
    1  1  0  0
    0  1  0  0
```

- there are 3 disjoint white objects.

## 推荐算法

**从每个尚未涂黑的白点出发，按四邻接填色**

这里白色是整数 0，黑色才是 1。两个白点即使只在对角相接，也不能借此连通。发现一个白点就把整片能走到的白点涂黑，后面的扫描便不会再统计这片区域。涂色代表永久访问，不能在出队时还原。

图像有 m 行 n 列，时间 O(mn)，最坏队列空间 O(mn)。直接修改输入图像，不另建访问表。

## 伪代码

```text
若图像没有行，返回 0；白色物体数 ← 0
逐行查看每个像素：
    若为黑色 1，跳过
    物体数加 1，把这个白点涂成 1 并入队
    当队列不空：
        取出一个已涂黑的点，查看它的上、下、左、右邻点
            若邻点在图内且为 0，把它涂成 1 并入队
返回白色物体数
```

## Solution

```java
import java.util.*;

class Solution {
    private record Pixel(int row, int col) {}

    public int whiteObjects(int[][] matrix) {
        if (matrix.length == 0) return 0;
        int m = matrix.length, n = matrix[0].length;
        Queue<Pixel> queue = new ArrayDeque<>();
        int[] dir = {-1, 0, 1, 0, -1};
        int objects = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) continue;
                objects++;
                matrix[i][j] = 1;
                queue.add(new Pixel(i, j));
                while (!queue.isEmpty()) {
                    Pixel p = queue.remove();
                    for (int d = 0; d < 4; d++) {
                        int r = p.row + dir[d], c = p.col + dir[d + 1];
                        if (r < 0 || r >= m || c < 0 || c >= n || matrix[r][c] != 0) continue;
                        matrix[r][c] = 1;
                        queue.add(new Pixel(r, c));
                    }
                }
            }
        }
        return objects;
    }
}
```

## 原有笔记与解法

### 原始笔记

Same as number of islands

### 原始代码（仅供对照）

```java
public class Solution {
    public int whiteObjects(int[][] matrix) {
      // Write your solution here
      int rows = matrix.length;
      if(rows == 0) return 0;
      int cols = matrix[0].length;
  
      int res = 0;
  
      for(int i = 0; i < rows; i++){
        for(int j = 0; j < cols; j++){
          if(matrix[i][j] == 0){
            dfs(matrix, i, j);
            res ++;
          }
        }
      }
  
      return res;
    }
  
    public void dfs(int[][] matrix, int i, int j){
      if(i < 0 || i >= matrix.length || j < 0 || j >= matrix[0].length || matrix[i][j] == 1) return;
  
      matrix[i][j] = 1;
      dfs(matrix, i + 1, j);
      dfs(matrix, i, j + 1);
      dfs(matrix, i - 1, j);
      dfs(matrix, i, j - 1);
    }
  }
```
