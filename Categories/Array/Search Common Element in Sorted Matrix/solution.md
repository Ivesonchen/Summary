# Search Common Element in Sorted Matrix

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 5 |

## Problem

Given a 2D integer matrix, where every row is sorted in ascending order. How to find a common element in all rows. If there is no common element, then returns -1.

**Example**

```text
matrix = { { 1, 2, 3, 4 }, { 4, 5, 6, 7 }, { 2, 3, 4, 8 } }
```

- the common element is 4.

## 推荐算法

**从首行依次选候选值，让其余各行的指针只向右走**

公共值一定在首行中。候选值从小到大出现，某行中比当前候选小的值，对后续候选也没用。若指针停在更大的数上，只能放弃本次候选，不能跳过这个更大的数。只假设每行有序，不要求列有序。

对 m 行 n 列的矩阵，时间 O(mn)，各行指针总共至多前进 mn 次。额外空间 O(m)。

## 伪代码

```text
若没有行，返回 −1；给每行准备一个从 0 开始的指针
依次用首行的每个值 x 做候选：
    假定 x 在所有行中都存在
    对首行以外的每一行：
        向右跳过所有小于 x 的数
        若已走到行尾，后续候选也不可能出现，返回 −1
        若当前值大于 x，放弃 x，改试下一个候选
    如果没有放弃 x，返回 x
首行候选用尽，返回 −1
```

## Solution

```java
class Solution {
    public int search(int[][] matrix) {
        if (matrix.length == 0) return -1;
        int[] pos = new int[matrix.length];
        for (int x : matrix[0]) {
            boolean common = true;
            for (int r = 1; r < matrix.length; r++) {
                int[] row = matrix[r];
                while (pos[r] < row.length && row[pos[r]] < x) pos[r]++;
                if (pos[r] == row.length) return -1;
                if (row[pos[r]] > x) {
                    common = false;
                    break;
                }
            }
            if (common) return x;
        }
        return -1;
    }
}
```

## 原有笔记与解法

### 原始笔记

使用一个 hashmap key 存 matrix 的数值， value 存 出现过几次

```text
    然后 扫描过matrix所有的 值 更新 value 出现过的次数

    post processing ： 扫描map  找出 value 等于 matrix 的行数   就找到了 在所有行中 出现的数
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int search(int[][] matrix) {
      // Write your solution here
      if(matrix.length == 1) return -1;
      Map<Integer,Integer> mp = new HashMap<>();
      int M = matrix.length;
      // int N = matrix[0].length;
          
      // initalize 1st row elements with value 1 
      for (int j = 0; j < matrix[0].length; j++) 
          mp.put(matrix[0][j],1); 
            
      // traverse the matrix 
      for (int i = 1; i < M; i++) { 
          for (int j = 0; j < matrix[i].length; j++) { 
              // If element is present in the map and 
              // is not duplicated in current row. 
              if (mp.get(matrix[i][j]) != null && mp.get(matrix[i][j]) == i) 
              { 
                  // we increment count of the element 
                  // in map by 1 
                  mp.put(matrix[i][j], i + 1); 
    
                  // // If this is last row 
                  // if (i == M - 1) 
                  //     System.out.print(mat[i][j] + " "); 
              } 
          } 
      }
      int counter = 0;
  
      for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
        if(entry.getValue() == M){
          return entry.getKey();
        }
      }
  
      return -1;
    }
  }
```
