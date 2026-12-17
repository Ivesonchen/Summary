# Kth Smallest Number In Sorted Matrix

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/solution/> |

## Problem

Given a matrix of size N x M. For each row the elements are sorted in ascending order, and for each column the elements are also sorted in ascending order. Find the Kth smallest number in it.

**Assumptions**

- the matrix is not null, N > 0 and M > 0
- K > 0 and K <= N * M

**Examples**

```text
{ {1,  3,   5,  7},

  {2,  4,   8,   9},

  {3,  5, 11, 15},

  {6,  8, 13, 18} }
```

- the 5th smallest number is 4 the 8th smallest number is 6

- https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/solution/

## 推荐算法

**用最小堆归并矩阵的有序行**

每行只把尚未取出的最小元素放进堆。第一列也有序，所以第 k 行之后的元素都不小于前 k 个行首，不会改变第 k 小的值。每次只补入同一行的下一列，相同的数按位置分别计数。

矩阵有 m 行、n 列，令 h = min(m,k)。时间 O(k log(h+1))，额外空间 O(h)。

## 伪代码

```text
把前 min(m,k) 行的第 0 列下标放进按元素值排序的最小堆
重复 k−1 次：
    取出堆顶 (行, 列)
    如果 列 + 1 < n：
        把 (行, 列 + 1) 放进堆
返回堆顶下标对应的矩阵元素
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col) {}

    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Cell> heap = new PriorityQueue<>(
            Comparator.comparingInt(p -> matrix[p.row][p.col]));
        for (int r = 0; r < Math.min(matrix.length, k); r++) {
            heap.add(new Cell(r, 0));
        }
        for (int rank = 1; rank < k; rank++) {
            Cell p = heap.remove();
            if (p.col + 1 < matrix[0].length) {
                heap.add(new Cell(p.row, p.col + 1));
            }
        }
        Cell p = heap.element();
        return matrix[p.row][p.col];
    }
}
```

## 原有笔记与解法

### 原始笔记

Min-Heap approach  每一行取出一个值 放进min-heap中

### 原始代码（仅供对照）

```java
class MyHeapNode {
    int row;
    int column;
    int value;
  
    public MyHeapNode(int v, int r, int c) {
      this.value = v;
      this.row = r;
      this.column = c;
    }
  
    public int getValue() {
      return this.value;
    }
  
    public int getRow() {
      return this.row;
    }
  
    public int getColumn() {
      return this.column;
    }
}
  
  class MyHeapComparator implements Comparator<MyHeapNode> {
    public int compare(MyHeapNode x, MyHeapNode y) {
      return x.value - y.value;
    }
  }
  
  class Solution {
  
    public int kthSmallest(int[][] matrix, int k) {
  
      int N = matrix.length;
  
      PriorityQueue<MyHeapNode> minHeap =
          new PriorityQueue<MyHeapNode>(Math.min(N, k), new MyHeapComparator());
  
      // Preparing our min-heap
      for (int r = 0; r < Math.min(N, k); r++) {
  
        // We add triplets of information for each cell
        minHeap.offer(new MyHeapNode(matrix[r][0], r, 0));
      }
  
      MyHeapNode element = minHeap.peek();
      while (k-- > 0) {
  
        // Extract-Min
        element = minHeap.poll();
        int r = element.getRow(), c = element.getColumn();
  
        // If we have any new elements in the current row, add them
        if (c < N - 1) {
  
          minHeap.offer(new MyHeapNode(matrix[r][c + 1], r, c + 1));
        }
      }
  
      return element.getValue();
    }
  }

  // Binary Search
public class Solution {
    public int kthSmallest(int[][] matrix, int k) {
      // Write your solution here
  
      int low = matrix[0][0], hi = matrix[matrix.length - 1][matrix[0].length - 1] + 1;
      while(low < hi){
        int mid = low + (hi - low) / 2;
        int count = 0, j = matrix[0].length - 1;
        for(int i = 0; i < matrix.length; i++){
          while(j >= 0 && matrix[i][j] > mid) j--;
          count += (j + 1);
        }
        if(count < k) low = mid + 1;
        else hi = mid;
      }
      return low;
    }
  }
```
