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
