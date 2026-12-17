# Sparse Matrix Operation

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/690cfffd0a0bc710235894c3/practice?questionId=690d00010a0bc710235894c4 |

## Problem

*(This question is a variation of the LeetCode question [311. Sparse Matrix Multiplication](https://leetcode.com/problems/sparse-matrix-multiplication/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A **sparse matrix** is a two-dimensional array in which most elements are zero. Storing such matrices in their original form can waste a significant amount of space. To address this, design a class that efficiently stores sparse matrices while supporting key operations such as addition and multiplication using **minimum** space.

Implement the `SparseMatrix` class:

* `SparseMatrix(int[][] matrix)`
  Initialize the class with non-zero values from the input matrix `matrix`.

  * The class must only store non-zero elements to ensure **minimum** space usage.

* `int[][] add(int[][] otherMatrix)`
  Returns the element-wise sum of the current matrix and the matrix given by `otherMatrix`.

  * The operation is only valid if `otherMatrix` has the **same dimensions** as the current matrix.
  * Returns an empty 2D array if dimensions do not match.

* `int[][] multiply(int[][] otherMatrix)`
  Returns the product of the current matrix and the matrix given by `otherMatrix`, following standard matrix multiplication rules.

  * The operation is only valid if the **number of columns** in the current matrix equals the **number of rows** in `otherMatrix`.
  * Returns an empty 2D array if the current matrix's column count does not match otherMatrix's row count.

**Constraints:**

* `$$1$$` ≤ `matrix.length` ≤ `$$1000$$`
* `$$1$$` ≤ `matrix[0].length` ≤ `$$1000$$`
* `$$-10⁹$$` ≤ `matrix[i][j]` ≤ `$$10⁹$$`
* The input matrices `matrix` and `otherMatrix` may contain many zero elements.

**Example:**
>
> **Input:**
> ["SparseMatrix", "add", "multiply"]
> [[[1, 0, 0], [-1, 0, 3]], [[7, 0, 0], [0, 0, 1]], [[7, 0, 0], [0, 0, 0], [0, 0, 1]]]
>
> **Output:**
> [null, [[1, 0, 0], [-1, 0, 3]], [[8, 0, 0], [-1, 0, 4]], [[7, 0, 0], [-7, 0, 3]]]
>
> **Explanation:**
>
> * `SparseMatrix([[1, 0, 0], [-1, 0, 3]]);`
> * `add([[7, 0, 0], [0, 0, 1]]);` // Returns [[8, 0, 0], [-1, 0, 4]]. Performs element-wise addition.
> * `multiply([[7, 0, 0], [0, 0, 0], [0, 0, 1]]);` // Returns [[7, 0, 0], [-7, 0, 3]]. Multiplies the stored matrix by the provided one.

## 推荐算法

**逐行只存非零位置，乘法按左侧非零项累加右侧对应行**

左矩阵第 i 行第 k 列的非零值会把右矩阵第 k 行按比例加到结果第 i 行。省去左边为零的项不影响点积。单个乘积可以用 long，但同一格累加后可能越界，所以先用大整数把整行算完，再按接口转换。

设左矩阵 r 行 c 列、非零数 z，右乘矩阵有 p 列。在题定数值范围内，构造时间 O(rc)、存储空间 O(r+z)，加法时间和输出空间 O(rc)，乘法时间 O((r+z)p)、行缓冲空间 O(p)、输出空间 O(rp)。

## 伪代码

```text
构造时保存行列数，每行只登记非零项的列号和值
相加时若行列数不一致就返回空矩阵
    逐行复制另一矩阵，再把本行非零项加到对应列，返回结果
相乘时若右矩阵行数不等于左矩阵列数，返回空矩阵
    为每行准备一排初值为 0 的大整数
    对本行每个非零项，取它的列号 k 和数值 v
        依次把 v 与右矩阵第 k 行各非零值的长整数乘积加到相应列
    精确方法保留整行大整数，原方法将最终各格转为 int，越界就抛出算术异常
返回各行组成的乘积矩阵
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class SparseMatrix {
    private record Entry(int column, int value) {}
    private final int rows, cols;
    private final List<List<Entry>> data = new ArrayList<>();

    public SparseMatrix(int[][] matrix) {
        rows = matrix.length;
        cols = matrix[0].length;
        for (int[] values : matrix) {
            List<Entry> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                if (values[j] != 0) row.add(new Entry(j, values[j]));
            }
            data.add(row);
        }
    }

    public int[][] add(int[][] otherMatrix) {
        if (otherMatrix == null || rows != otherMatrix.length || cols != otherMatrix[0].length) {
            return new int[0][0];
        }
        int[][] result = new int[rows][];
        for (int i = 0; i < rows; i++) {
            result[i] = otherMatrix[i].clone();
            for (Entry e : data.get(i)) result[i][e.column()] += e.value();
        }
        return result;
    }

    private int productWidth(int[][] other) {
        return other == null || other.length != cols ? 0 : other[0].length;
    }

    private BigInteger[] productRow(int i, int[][] other) {
        BigInteger[] row = new BigInteger[other[0].length];
        Arrays.fill(row, BigInteger.ZERO);
        for (Entry e : data.get(i)) {
            int[] right = other[e.column()];
            for (int j = 0; j < row.length; j++) {
                if (right[j] == 0) continue;
                long term = (long) e.value() * right[j];
                row[j] = row[j].add(BigInteger.valueOf(term));
            }
        }
        return row;
    }

    public int[][] multiply(int[][] otherMatrix) {
        int width = productWidth(otherMatrix);
        if (width == 0) return new int[0][0];
        int[][] result = new int[rows][width];
        for (int i = 0; i < rows; i++) {
            BigInteger[] row = productRow(i, otherMatrix);
            for (int j = 0; j < width; j++) result[i][j] = row[j].intValueExact();
        }
        return result;
    }

    public BigInteger[][] multiplyExact(int[][] otherMatrix) {
        if (productWidth(otherMatrix) == 0) return new BigInteger[0][0];
        BigInteger[][] result = new BigInteger[rows][];
        for (int i = 0; i < rows; i++) result[i] = productRow(i, otherMatrix);
        return result;
    }
}
```

## Signature

```java
public int[][] add(int[][] otherMatrix)
public int[][] multiply(int[][] otherMatrix)
```

## Test cases

**Case 1**

```
# SparseMatrix
Input:    arg0 = [[1, 0, 0], [-1, 0, 3]]
Expected: null
# add
Input:    otherMatrix = [[7, 0, 0], [0, 0, 1]]
Expected: [[8, 0, 0], [-1, 0, 4]]
# multiply
Input:    otherMatrix = [[7, 0, 0], [0, 0, 0], [0, 0, 1]]
Expected: [[7, 0, 0], [-7, 0, 3]]
```

**Case 2**

```
# SparseMatrix
Input:    arg0 = [[1, 2], [3, 4]]
Expected: null
# add
Input:    otherMatrix = [[5, 6], [7, 8]]
Expected: [[6, 8], [10, 12]]
# add
Input:    otherMatrix = [[2, 1], [1, 2]]
Expected: [[3, 3], [4, 6]]
# multiply
Input:    otherMatrix = [[5, 6], [7, 8]]
Expected: [[19, 22], [43, 50]]
# multiply
Input:    otherMatrix = [[2, 1], [1, 2]]
Expected: [[4, 5], [10, 11]]
```

**Case 3**

```
# SparseMatrix
Input:    arg0 = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
Expected: null
# add
Input:    otherMatrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Expected: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
# multiply
Input:    otherMatrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Expected: [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
# multiply
Input:    otherMatrix = [[1, 0, 0], [0, 1, 0], [0, 0, 1]]
Expected: [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
```

**Case 4**

```
# SparseMatrix
Input:    arg0 = [[1, 0, 0, 0, 0], [0, 0, 0, 0, 0], [0, 0, 5, 0, 0], [0, 0, 0, 0, 0], [0, 0, 0, 0, 9]]
Expected: null
# add
Input:    otherMatrix = [[0, 0, 0, 0, 2], [0, 0, 0, 0, 0], [0, 0, 3, 0, 0], [0, 0, 0, 0, 0], [7, 0, 0, 0, 0]]
Expected: [[1, 0, 0, 0, 2], [0, 0, 0, 0, 0], [0, 0, 8, 0, 0], [0, 0, 0, 0, 0], [7, 0, 0, 0, 9]]
# multiply
Input:    otherMatrix = [[0, 0, 0, 0, 2], [0, 0, 0, 0, 0], [0, 0, 3, 0, 0], [0, 0, 0, 0, 0], [7, 0, 0, 0, 0]]
Expected: [[0, 0, 0, 0, 2], [0, 0, 0, 0, 0], [0, 0, 15, 0, 0], [0, 0, 0, 0, 0], [63, 0, 0, 0, 0]]
# add
Input:    otherMatrix = [[0, 0, 0, 0, 0], [0, 4, 0, 0, 0], [0, 0, 0, 0, 0], [0, 0, 0, 8, 0], [0, 0, 0, 0, 0]]
Expected: [[1, 0, 0, 0, 0], [0, 4, 0, 0, 0], [0, 0, 5, 0, 0], [0, 0, 0, 8, 0], [0, 0, 0, 0, 9]]
# multiply
Input:    otherMatrix = [[2, 0, 0, 0, 0], [0, 0, 0, 0, 0], [0, 0, 2, 0, 0], [0, 0, 0, 0, 0], [0, 0, 0, 0, 2]]
Expected: [[2, 0, 0, 0, 0], [0, 0, 0, 0, 0], [0, 0, 10, 0, 0], [0, 0, 0, 0, 0], [0, 0, 0, 0, 18]]
```

**Case 5**

```
# SparseMatrix
Input:    arg0 = [[1, 0], [0, 1]]
Expected: null
# multiply
Input:    otherMatrix = [[3, 4], [5, 6]]
Expected: [[3, 4], [5, 6]]
# multiply
Input:    otherMatrix = [[2, 3], [4, 5]]
Expected: [[2, 3], [4, 5]]
# add
Input:    otherMatrix = [[3, 4], [5, 6]]
Expected: [[4, 4], [5, 7]]
# add
Input:    otherMatrix = [[2, 3], [4, 5]]
Expected: [[3, 3], [4, 6]]
```

**Case 6**

```
# SparseMatrix
Input:    arg0 = [[1, 2, 3], [4, 5, 6]]
Expected: null
# add
Input:    otherMatrix = [[1, 2], [3, 4]]
Expected: []
# multiply
Input:    otherMatrix = [[1, 2], [3, 4]]
Expected: []
```
