# Linear Interpolation

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | MEDIUM |
| Topics | MATH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/69bef7ed21f6ab4226963c67/practice?questionId=69bef92321f6ab4226963c6b |

## Problem

Given a set of 2D points `points` where multiple points may have the same x-coordinate, you are to construct a piecewise linear function by using these points. For each query value in a given `queries`, determine the interpolated y-value according to the following rules:

- If the query x-value matches a given x-coordinate, use the highest y-value among all points sharing that x.
- If the query falls strictly between two distinct x-values, interpolate linearly between the highest y-value at the smaller x and the lowest y-value at the larger x.
- If the query is smaller than the smallest x-value, extrapolate using the segment formed by the two smallest x-values, each using the lowest y-value for those x-coordinates.
- If the query is larger than the largest x-value, extrapolate using the segment formed by the two largest x-values, each using the highest y-value for those x-coordinates.

For each query, return the resulting interpolated value in order.

**Constraints:**
- 2 ≤ `points.length` ≤ `$$10^5$$`
- 1 ≤ `queries.length` ≤ `$$10^5$$`
- There are at least **two distinct** x-values in `points`
- Answers within `$$10^{-3}$$` of the correct value are accepted

**Example 1:**
> **Input:** points = [[1, 2], [1, 6], [3, 8], [5, 4]], queries = [1, 2, 4, 0, 6]
> **Output:** [6.0, 7.0, 6.0, -1.0, 2.0]
> **Explanation:**
> - For x = 1, this is an exact match, so return high(1) = 6.0.
> - For x = 2, interpolate between (1, 6) and (3, 8), which gives 7.0.
> - For x = 4, interpolate between (3, 8) and (5, 4), which gives 6.0.
> - For x = 0, use left extrapolation with (1, 2) and (3, 8), which gives -1.0.
> - For x = 6, use right extrapolation with (3, 8) and (5, 4), which gives 2.0.

**Example 2:**
> **Input:** points = [[0, 0], [2, 4]], queries = [1]
> **Output:** [2.0]

**Example 3:**
> **Input:** points = [[1, 2], [1, 5], [3, 9]], queries = [1, 2]
> **Output:** [5.0, 7.0]

## 推荐算法

**合并同横坐标的高低点，二分确定插值或外推的端点**

同一横坐标只需保存最低和最高纵坐标。精确命中取最高点，夹在两点之间要从左高连向右低。左端以外沿两处低点延长，右端以外则沿两处高点延长。先转为浮点数再作差，避免大坐标相减溢出。

有 n 个点、d 种横坐标、q 次查询。平均时间 O(n + d log d + q log d)，额外空间 O(d)，结果空间 O(q)。

## 伪代码

```text
按横坐标分组，逐组保留纵坐标的最小值与最大值
将所有不同的横坐标升序排列
对每个查询 x，二分查找它的位置
    若正好命中，记录该处最高值，继续下一次查询
    若在最左侧之外，选最左两个横坐标各自的最低点
    若在最右侧之外，选最右两个横坐标各自的最高点
    否则选相邻的左侧最高点和右侧最低点
    设选中两点为 (x₁,y₁)、(x₂,y₂)，记录 y₁ + (y₂ − y₁) × (x − x₁) / (x₂ − x₁)
按原查询顺序返回纵坐标列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Double> linearInterpolate(List<List<Integer>> points, List<Integer> queries) {
        Map<Integer, Integer> low = new HashMap<>();
        Map<Integer, Integer> high = new HashMap<>();
        for (List<Integer> point : points) {
            low.merge(point.get(0), point.get(1), Math::min);
            high.merge(point.get(0), point.get(1), Math::max);
        }
        List<Integer> xs = new ArrayList<>(low.keySet());
        Collections.sort(xs);
        List<Double> result = new ArrayList<>();
        for (int x : queries) {
            int index = Collections.binarySearch(xs, x);
            if (index >= 0) {
                result.add(high.get(x).doubleValue());
                continue;
            }
            int insertion = -index - 1;
            int right = Math.max(1, Math.min(insertion, xs.size() - 1));
            int x1 = xs.get(right - 1);
            int x2 = xs.get(right);
            double y1 = insertion == 0 ? low.get(x1) : high.get(x1);
            double y2 = insertion == xs.size() ? high.get(x2) : low.get(x2);
            result.add(y1 + (y2 - y1) * ((double) x - x1) / ((double) x2 - x1));
        }
        return result;
    }
}
```

## Signature

```java
public List<Double> linearInterpolate(List<List<Integer>> points, List<Integer> queries)
```

## Test cases

**Case 1**

```
Input:    points = [[1, 2], [1, 6], [3, 8], [5, 4]]
Input:    queries = [1, 2, 4, 0, 6]
Expected: [6, 7, 6, -1, 2]
```

**Case 2**

```
Input:    points = [[0, 0], [2, 4]]
Input:    queries = [1]
Expected: [2]
```

**Case 3**

```
Input:    points = [[1, 2], [1, 5], [3, 9]]
Input:    queries = [1, 2]
Expected: [5, 7]
```

**Case 4**

```
Input:    points = [[1, 2], [1, 5], [3, 9]]
Input:    queries = [0]
Expected: [-1.5]
```

**Case 5**

```
Input:    points = [[1, 2], [3, 6], [5, 10]]
Input:    queries = [6]
Expected: [12]
```

**Case 6**

```
Input:    points = [[-4, -2], [-1, 3], [-1, 7], [2, 8]]
Input:    queries = [-1, 1]
Expected: [7, 7.666666666666667]
```

**Case 7**

```
Input:    points = [[2, 5], [2, 5], [6, 5]]
Input:    queries = [-2, 10]
Expected: [5, 5]
```
