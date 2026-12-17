# Celebrity Problem

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 1 - Basic |

## Problem

Given an binary matrix of N * N (the only elements in the matrix are 0s and 1s), each of the indices represents one person.

```text
matrix[i][j] = 1 if and only if person i knows person j (this is single direction, only if matrix[j][i] = 1
```

such that person j knows person i).

Determine if there is one celebrity among all N persons, a celebrity is defined as

He does not know any other person. All the other persons know him. Return the celebrity's index if there exist one (there could be at most one celebrity, why?), return -1 otherwise.

**Assumptions**

- The given matrix is not null and N >= 2.

**Examples**

```text
matrix = {{ 0, 1, 1 },
          { 0, 0, 0 },
          { 1, 1, 0 }}
```

- The celebrity is person 1, since person 0 and person 2 all know him, but person 1 does not know person 0 or person 2.

## 推荐算法

**逐个淘汰不可能的候选人，再核对最后一人的行和列**

查看矩阵中候选人 c 是否认识 i。若认识，c 不可能是名人；若不认识，i 就缺少一个认识他的人。一次比较能排除一人，但留下的候选人未必符合全部条件。最后核实他不认识其他人，且所有其他人都认识他，忽略对角线。

设有 n 个人。筛选读 n−1 个位置，验证最多再读 2(n−1) 个位置，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
令候选人 c ← 0
从 1 到 n−1 依次比较每个人 i：
    若 matrix[c][i] 为 1，把候选人换成 i
逐个检查除 c 以外的每个人 i：
    若 matrix[c][i] 不为 0，返回 −1
    若 matrix[i][c] 不为 1，返回 −1
返回候选人下标 c
```

## Solution

```java
class Solution {
    public int celebrity(int[][] matrix) {
        int candidate = 0;
        for (int i = 1; i < matrix.length; i++) {
            if (matrix[candidate][i] == 1) candidate = i;
        }
        for (int i = 0; i < matrix.length; i++) {
            if (i == candidate) continue;
            if (matrix[candidate][i] != 0 || matrix[i][candidate] != 1) return -1;
        }
        return candidate;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
注意edge case     解法按照直觉走   先找到除了自己和自己认不认识的情况 每一行中 哪一行是除了自己 都不认识别人的
 然后去相应的那一列查找   看是不是别人都认识这个人
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int celebrity(int[][] matrix) {
      // Write your solution here
      int rows = matrix.length;
      int cols = matrix[0].length;
      if(rows == 1 && cols == 1) return matrix[0][0] == 1 ? 0 : -1; //注意
  
      int row = -1;
  
      for(int i = 0; i < rows; i++){
        boolean flag = true;
        for(int j = 0; j < cols; j++){
          if(i == j) continue;   // 注意
          if(matrix[i][j] != 0) {
            flag = false;
            break;
          }
        }
        if(flag){  // i 这个人 不认识其他人
          row = i;
        }
      }
      if(row == -1) return -1;
  
      // 查 其他所有人是不是认识 i 这个人
      for(int i = 0; i < rows; i++){
        if(i == row) continue;
        if(matrix[i][row] != 1) return -1;
      }
  
      return row;
    }
  }
```
