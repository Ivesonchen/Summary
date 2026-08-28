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
