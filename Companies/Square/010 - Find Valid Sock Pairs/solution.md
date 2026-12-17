# Find Valid Sock Pairs

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, SORTING |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68dee3e64b499ddb216af5eb/practice?questionId=68dee4164b499ddb216af5ec |

## Problem

You are given three lists of equal length representing a collection of socks:

- `ids`: a list of **distinct** integers representing the unique identifier of each sock
- `colors`: a list of strings representing the color of each sock
- `feet`: a list of strings where each element is either `"left"` or `"right"`, indicating the foot the sock is designed for

Each sock can be paired with **at most one** other sock. A valid pair must satisfy the following rules:

- Both socks have the **same color**
- One sock is for the **left** foot and the other is for the **right** foot

Your task is to return a list of valid sock pairs. Each pair should be represented as a list of two sock IDs. You may return the pairs in any order.

**Constraints:**

- 1 ≤ `ids.length = colors.length = feet.length` ≤ 10⁵
- All values in `ids` are unique
- Each value in `feet` is either `"left"` or `"right"`

**Example 1:**

> **Input:** ids = [1, 2, 3, 4, 5], colors = ["black", "pink", "pink", "black", "blue"], feet = ["left", "right", "left", "right", "right"]
> **Output:** [[1, 4], [2, 3]]
> **Explanation:** Sock 1 pairs with 4 (same color "black", opposite feet), and 2 pairs with 3 (same color "pink", opposite feet). Sock 5 remains unpaired.

**Example 2:**

> **Input:** ids = [1, 2, 3, 4], colors = ["red", "red", "blue", "blue"], feet = ["left", "right", "left", "right"]
> **Output:** [[1, 2], [3, 4]]

**Example 3:**

> **Input:** ids = [], colors = [], feet = []
> **Output:** []

## 推荐算法

**按颜色归组，把同色左右袜按下标配对**

同色左袜可以搭配任意一只同色右袜，不同颜色之间又不能互相补足。若某色有 L 只左袜、R 只右袜，任何方法都不可能配出超过 min(L,R) 双。两列按相同下标取袜就能达到这个上限。

设有 n 只袜子、配成 p 双。按定长颜色计，平均时间 O(n + p)，分组空间 O(n)，结果空间 O(p)。

## 伪代码

```text
为每种遇到的颜色准备左袜和右袜两个编号列表
同步读取编号、颜色和左右脚标记，将编号放进对应列表
逐个颜色处理
    取左右列表长度的较小值作为本色可配对数
    从下标 0 开始，每次各取同一下标的一只，写成 [左袜编号，右袜编号]
    较短列表用完就停止，不复用任何袜子
返回所有配对，各颜色先后不限
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<Integer>> pairSocks(int[] ids, String[] colors, String[] feet) {
        if (ids == null || ids.length == 0) {
            return new ArrayList<>();
        }

        // Key: color, Value: A list containing two lists: index 0 for left, index 1 for right.
        Map<String, List<List<Integer>>> socksByColor = new HashMap<>();

        // Group socks by color and then by foot.
        for (int i = 0; i < ids.length; i = i + 1) {
            String color = colors[i];
            int id = ids[i];
            String foot = feet[i];

            List<List<Integer>> socksOfColor = socksByColor.get(color);
            if (socksOfColor == null) {
                socksOfColor = new ArrayList<>();
                socksOfColor.add(new ArrayList<>());
                socksOfColor.add(new ArrayList<>());
                socksByColor.put(color, socksOfColor);
            }

            if (foot.equals("left")) {
                socksOfColor.get(0).add(id);
            } else {
                socksOfColor.get(1).add(id);
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        // Iterate through the grouped socks to form pairs.
        for (List<List<Integer>> socksOfColor : socksByColor.values()) {
            List<Integer> leftSocks = socksOfColor.get(0);
            List<Integer> rightSocks = socksOfColor.get(1);

            // The number of pairs is the minimum of the counts of left and right socks.
            int numPairs = Math.min(leftSocks.size(), rightSocks.size());

            for (int i = 0; i < numPairs; i = i + 1) {
                result.add(Arrays.asList(leftSocks.get(i), rightSocks.get(i)));
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<List<Integer>> pairSocks(int[] ids, String[] colors, String[] feet)
```

## Test cases

**Case 1**

```
Input:    ids = [1, 2, 3, 4, 5]
Input:    colors = ["black", "pink", "pink", "black", "blue"]
Input:    feet = ["left", "right", "left", "right", "right"]
Expected: [[1, 4], [2, 3]]
```

**Case 2**

```
Input:    ids = [1, 2, 3, 4]
Input:    colors = ["red", "red", "blue", "blue"]
Input:    feet = ["left", "right", "left", "right"]
Expected: [[1, 2], [3, 4]]
```

**Case 3**

```
Input:    ids = []
Input:    colors = []
Input:    feet = []
Expected: []
```

**Case 4**

```
Input:    ids = [1]
Input:    colors = ["purple"]
Input:    feet = ["left"]
Expected: []
```

**Case 5**

```
Input:    ids = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Input:    colors = ["red", "blue", "green", "red", "blue", "green", "yellow", "orange", "yellow", "orange"]
Input:    feet = ["left", "right", "left", "right", "left", "right", "left", "left", "right", "right"]
Expected: [[1, 4], [8, 10], [3, 6], [5, 2], [7, 9]]
```

**Case 6**

```
Input:    ids = [1, 2, 3, 4]
Input:    colors = ["red", "red", "blue", "blue"]
Input:    feet = ["left", "left", "left", "left"]
Expected: []
```
