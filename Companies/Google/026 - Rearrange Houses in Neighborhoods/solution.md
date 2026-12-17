# Rearrange Houses in Neighborhoods

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67eae4964c9bb801bfd0ef47/practice?questionId=67eae60e4c9bb801bfd0ef48 |

## Problem

You are given a 2D array of neighborhoods `houses` in a city, where each neighborhood (`houses[i]`) contains house numbers represented by integers. Rearrange the `houses` such that:

1. Each neighborhood is sorted in **ascending order**.
2. **No two houses** in the same neighborhood have the same number.
3. The capacity of each neighborhood (number of houses per row) remains unchanged.

Return the rearranged neighborhoods `houses`. If it is **impossible** to rearrange the `houses` so that each neighborhood meets the above conditions, return the **original input** unchanged. If there are multiple valid arrangements, returning any one of them is acceptable.

**Constraints:**
- `$${1 <=}$$` `houses.length` `$${<= 100}$$`
- `$${1 <=}$$` `houses[i].length` `$${<= 100}$$`
- `$${0 <=}$$` `houses[i][j]` `$$<= 10^{4}$$`

**Example 1:**
> **Input:** houses = [[1,2], [4,4,7,8], [4,9,9,9]]
> **Output:** [[4,9], [1,4,8,9], [2,4,7,9]]
> **Explanation:** This is one valid arrangement. Other possible answers are:
> -  [[4,9],[1,2,4,9],[4,7,8,9]]
> -  [[4,9],[1,4,7,9],[2,4,8,9]]
> -  [[4,9],[2,4,7,9],[1,4,8,9]]
> -  [[4,9],[2,4,8,9],[1,4,7,9]]
> -  [[4,9],[4,7,8,9],[1,2,4,9]]

**Example 2:**
> **Input:** houses = [[1,1,2], [2,3]]
> **Output:** [[1,2,3], [1,2]]

**Example 3:**
> **Input:** houses = [[5,5,5,4], [4,4,3], [3,2]]
> **Output:** [[2,3,4,5], [3,4,5], [4,5]]

## 推荐算法

**用最大堆逐行选取剩余次数最多的不同门牌号**

同一号码每行只能放一次。若可行方案在当前行用了低频号却没用高频号，后面必有一行用了高频号却没用低频号。交换两行的这两个号码仍然可行，所以可以优先选高频号，整行选完再放回堆。

共 n 栋房、d 种号码。堆操作和行内排序共需 O(n log(d + 1)) 时间，频次表与堆占 O(d) 空间，另建结果占 O(n) 空间。

## 伪代码

```text
统计所有行中每种门牌号的总次数，把不同号码按剩余次数放进最大堆
另建结果，按原顺序逐行读取容量
    若堆中不同号码不够填满这一行，直接返回未改动的原输入
    连续取出与容量相同个数的号码，暂不放回
    本行选完后，各号码次数减一，还有剩余的重新入堆
    将本行按号码升序排列，加入结果
所有行都填满后返回新结果
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<Integer>> rearrangeHouses(List<List<Integer>> houses) {
        Map<Integer, Integer> count = new HashMap<>();
        for (List<Integer> row : houses) {
            for (int value : row) count.merge(value, 1, Integer::sum);
        }
        PriorityQueue<Integer> remaining = new PriorityQueue<>(
                Comparator.<Integer>comparingInt(count::get).reversed()
                        .thenComparingInt(Integer::intValue));
        remaining.addAll(count.keySet());
        List<List<Integer>> result = new ArrayList<>();
        for (List<Integer> original : houses) {
            if (remaining.size() < original.size()) return houses;
            List<Integer> row = new ArrayList<>();
            while (row.size() < original.size()) row.add(remaining.remove());
            for (int value : row) {
                if (count.merge(value, -1, Integer::sum) > 0) remaining.add(value);
            }
            Collections.sort(row);
            result.add(row);
        }
        return result;
    }
}
```

## Signature

```java
public List<List<Integer>> rearrangeHouses(List<List<Integer>> houses)
```

## Test cases

**Case 1**

```
Input:    houses = [[1, 2], [4, 4, 7, 8], [4, 9, 9, 9]]
Expected: [[[4, 9], [1, 2, 4, 9], [4, 7, 8, 9]], [[4, 9], [1, 4, 7, 9], [2, 4, 8, 9]], [[4, 9], [1, 4, 8, 9], [2, 4, 7, 9]], [[4, 9], [2, 4, 7, 9], [1, 4, 8, 9]], [[4, 9], [2, 4, 8, 9], [1, 4, 7, 9]], [[4, 9], [4, 7, 8, 9], [1, 2, 4, 9]]]
```

**Case 2**

```
Input:    houses = [[1, 1, 2], [2, 3]]
Expected: [[[1, 2, 3], [1, 2]]]
```

**Case 3**

```
Input:    houses = [[5, 5, 5, 4], [4, 4, 3], [3, 2]]
Expected: [[[2, 3, 4, 5], [3, 4, 5], [4, 5]]]
```

**Case 4**

```
Input:    houses = [[1, 1, 2], [1, 2]]
Expected: [[[1, 1, 2], [1, 2]]]
```

**Case 5**

```
Input:    houses = [[7, 7, 7, 7, 7], [6, 6, 6, 6], [5, 5, 5], [4, 4], [3]]
Expected: [[[3, 4, 5, 6, 7], [4, 5, 6, 7], [5, 6, 7], [6, 7], [7]]]
```
