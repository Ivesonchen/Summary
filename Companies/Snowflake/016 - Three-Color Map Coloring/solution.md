# Three-Color Map Coloring

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/67ff0db9a19f45c95d40567d/practice?questionId=67ff11d2a19f45c95d40567f |

## Problem

Given a list of nodes `locations`, and a list of lists representing pairwise nodes `adjacencies`, determine whether it is possible to assign one of three colors ("red", "blue", "green") to each node such that no two adjacent nodes share the same color. Return `true` if such a coloring exists, otherwise return `false`.

**Constraints:**
- Each list in the `adjacencies` list represents a bidirectional edge.
- Assume no duplicate edges or self-loops are present.

**Example 1:**
> **Input:** locations = ["A", "B", "C", "D"], adjacencies = [["A", "B"], ["A", "C"], ["B", "C"], ["C", "D"]]
> **Output:** true
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1752537571/production/post/67ff0db9a19f45c95d40567d/j2ffc4ic5lybgjdrjlws.jpg" alt="" height="200" width="280" />
> A valid coloring exists—for example, assigning A = "red", B = "blue", C = "green", and D = "blue" ensures that every pair of adjacent nodes has different colors.

**Example 2:**
> **Input:** locations = ["A", "B", "C", "D"], adjacencies = [["A", "B"], ["A", "C"], ["A", "D"], ["B", "C"], ["B", "D"], ["C", "D"]]
> **Output:** false

**Example 3:**
> **Input:** locations = ["A", "B", "C", "D", "E", "F"], adjacencies = [["A", "B"], ["A", "C"], ["B", "D"], ["B", "E"], ["C", "F"]]
> **Output:** true

## 推荐算法

**按地点顺序试色，发现相邻冲突就回溯**

给一个地点选色时，只需检查已经着色的邻居，因为其余边会在另一端着色时检查。一个局部合法的选择仍可能堵死后面的地点，所以走不通时要撤销当前颜色，再试下一种。全部地点都染完才说明存在方案。

设有 n 个地点、m 条邻接边、最大度数为 d。按定长地点名及平均常数哈希查找计，时间上界 O(n + m + (d+1)3ⁿ)，邻接表、着色表和递归栈占 O(n + m) 空间。

## 伪代码

```text
给每个地点建立邻居列表，每条邻接关系双向登记
从第一个地点开始尝试着色，已处理完所有地点就返回真
    对当前地点依次尝试红、蓝、绿
        若某个已着色邻居用了这个颜色，就尝试下一种
        否则记下此色，继续给下一个地点着色
        后续成功则立即返回真，失败则撤销本次着色
    三色都走不通就返回假，让上一个地点改选
返回从空着色表开始的搜索结果
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean threeColor(List<String> locations, List<List<String>> adjacencies) {
        // Construct adjacency list, mapping each node to its adjacent nodes
        Map<String, List<String>> neighbors = new HashMap<>();
        for (String loc : locations) {
            neighbors.put(loc, new ArrayList<>());
        }
        for (List<String> edge : adjacencies) {
            String u = edge.get(0), v = edge.get(1);
            neighbors.get(u).add(v);
            neighbors.get(v).add(u);
        }

        Map<String, String> colors = new HashMap<>();
        return backtrack(0, colors, locations, neighbors);
    }

    private boolean backtrack(int idx, Map<String, String> colors,
                              List<String> locations,
                              Map<String, List<String>> neighbors) {
        // If all nodes have been colored, return true
        if (idx == locations.size()) {
            return true;
        }

        String loc = locations.get(idx);
        for (String color : Arrays.asList("red", "blue", "green")) {
            // Check if the color conflicts with already colored neighbors
            boolean conflict = false;
            for (String neighbor : neighbors.get(loc)) {
                if (colors.containsKey(neighbor) && colors.get(neighbor).equals(color)) {
                    conflict = true;
                    break;
                }
            }

            if (!conflict) {
                colors.put(loc, color);
                if (backtrack(idx + 1, colors, locations, neighbors)) {
                    return true;
                }
                colors.remove(loc);
            }
        }

        return false;
    }
}
```

## Signature

```java
public boolean threeColor(List<String> locations, List<List<String>> adjacencies)
```

## Test cases

**Case 1**

```
Input:    locations = ["A", "B", "C", "D"]
Input:    adjacencies = [["A", "B"], ["A", "C"], ["B", "C"], ["C", "D"]]
Expected: true
```

**Case 2**

```
Input:    locations = ["A", "B", "C", "D"]
Input:    adjacencies = [["A", "B"], ["A", "C"], ["A", "D"], ["B", "C"], ["B", "D"], ["C", "D"]]
Expected: false
```

**Case 3**

```
Input:    locations = ["A", "B", "C", "D", "E", "F"]
Input:    adjacencies = [["A", "B"], ["A", "C"], ["B", "D"], ["B", "E"], ["C", "F"]]
Expected: true
```

**Case 4**

```
Input:    locations = ["A", "B", "C", "D", "E"]
Input:    adjacencies = [["A", "B"], ["B", "C"], ["C", "D"], ["D", "E"], ["E", "A"]]
Expected: true
```

**Case 5**

```
Input:    locations = ["A", "B", "C", "D", "E"]
Input:    adjacencies = [["A", "B"], ["B", "C"], ["C", "D"]]
Expected: true
```

**Case 6**

```
Input:    locations = ["A", "B", "C", "D"]
Input:    adjacencies = [["A", "B"], ["C", "D"]]
Expected: true
```
