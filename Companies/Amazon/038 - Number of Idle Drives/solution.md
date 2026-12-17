# Number of Idle Drives

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67887ddb402dc47b67a14947/practice?questionId=67888093402dc47b67a14948 |

## Problem

A company uses robots called "Drives" to deliver products in warehouses. The warehouse is represented as a Cartesian plane, and each robot is located at an integer coordinate `(x, y)`. A robot is considered "idle" if it has another robot directly above, below, to the left, and to the right of it. No two robots share the same position.

Given the coordinates of `n` robots, determine the number of idle robots.

**Constraints:**
- 1 ≤ n ≤ `$$10^4$$`
- `$$-10^4$$` ≤ `coordinates[i][0]`, `coordinates[i][1] ` ≤ `$$10^4$$`

**Example 1:**
> **Input:** coordinates = [[0, -1], [0, 0], [0, 1], [0, 2], [0, -2], [1, 0], [1, 1], [1, -1], [2, 0], [-1, 1],  [-1, -1], [-2, 0], [-1, 0]]
>**Output:** 5
>**Explanation:** The robots at locations (0, 0), (1, 0), (-1, -0), (0, 1), and (0, -1) are idle as they are surrounded by robots on all 4 sides.
> <img src="https://res.cloudinary.com/algro/image/upload/v1739639570/preprod/post/67887ddb402dc47b67a14947/ircazs11itzu3jg5jzms.png" alt="" height="300" width="300" />

**Example 2:**
> **Input:** coordinates = [[1, 1], [1, 2], [1, 3], [2, 1], [2, 2], [2, 3], [2, 5], [3, 1], [3, 2], [3, 3]]
**Output:** 2

**Example 3:**
> **Input:** coordinates  = [[0, 0], [1, 0], [2. 0]]
> **Output:** 0

## 推荐算法

**按行列取两端，去重后求补集**

只要一个机器人不在本行的两端，它左右就各有同伴，距离不必是 1。上下方向同理。把缺少任一方向同伴的机器人收进一个集合，处在行列交点的端点也只会扣掉一次。

机器人数量为 n。用哈希表记录极值，平均时间 O(n)，空间 O(n)。

## 伪代码

```text
遍历每个坐标 (x, y)
    用 y 更新第 x 列的最低点和最高点
    用 x 更新第 y 行的最左点和最右点
把每列的两个端点坐标放入非空闲集合
把每行的两个端点坐标也放入同一集合
返回机器人总数减去集合中不同坐标的数量
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int numberOfIdleDrives(int[][] coordinates) {
    // Map to store the minimum and maximum y-values for each unique x-coordinate
    Map<Integer, int[]> xMinMax = new HashMap<>();
    // Map to store the minimum and maximum x-values for each unique y-coordinate
    Map<Integer, int[]> yMinMax = new HashMap<>();

    // Iterate through each coordinate point
    for (int i = 0; i < coordinates.length; i++) {
        int xVal = coordinates[i][0];
        int yVal = coordinates[i][1];

        // If the x-coordinate is not yet in the map, initialize it with default min and max values
        xMinMax.putIfAbsent(xVal, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
        // Similarly, initialize the y-coordinate in its map if not present
        yMinMax.putIfAbsent(yVal, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});

        // Update the min and max y-values for this x-coordinate
        int[] minMax = xMinMax.get(xVal);
        minMax[0] = Math.min(minMax[0], yVal);
        minMax[1] = Math.max(minMax[1], yVal);

        // Update the min and max x-values for this y-coordinate
        minMax = yMinMax.get(yVal);
        minMax[0] = Math.min(minMax[0], xVal);
        minMax[1] = Math.max(minMax[1], xVal);
    }

    // Use a set to collect unique endpoints represented as "x:y"
    Set<String> set = new HashSet<>();

    // For each unique x-coordinate, add both its min and max y endpoints to the set
    for (Map.Entry<Integer, int[]> entry : xMinMax.entrySet()) {
        set.add(entry.getKey() + ":" + entry.getValue()[0]);
        set.add(entry.getKey() + ":" + entry.getValue()[1]);
    }

    // For each unique y-coordinate, add both its min and max x endpoints to the set
    for (Map.Entry<Integer, int[]> entry : yMinMax.entrySet()) {
        set.add(entry.getValue()[0] + ":" + entry.getKey());
        set.add(entry.getValue()[1] + ":" + entry.getKey());
    }

    // The number of idle drives is calculated as:
    // Total number of points minus the number of unique endpoints identified.
    return coordinates.length - set.size();
    }
}
```

## Signature

```java
public int numberOfIdleDrives(int[][] coordinates)
```

## Test cases

**Case 1**

```
Input:    coordinates = [[0, -1], [0, 0], [0, 1], [0, 2], [0, -2], [1, 0], [1, 1], [1, -1], [2, 0], [-1, 1], [-1, -1], [-2, 0], [-1, 0]]
Expected: 5
```

**Case 2**

```
Input:    coordinates = [[1, 1], [1, 2], [1, 3], [2, 1], [2, 2], [2, 3], [2, 5], [3, 1], [3, 2], [3, 3]]
Expected: 2
```

**Case 3**

```
Input:    coordinates = [[0, 0], [1, 0], [2, 0]]
Expected: 0
```
