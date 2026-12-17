# Balance Ads Across Columns

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | EASY |
| Topics | GREEDY, HEAP |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6a7f83d7d713d873ca7adc07/practice?questionId=6a7f873dd713d873ca7adc2f |

## Problem

An advertising layout consists of two vertical columns, each with a total height equal to the sum of the advertisements placed in it. You are given an integer array `heights`, where `heights[i]` is the height of the `i`th advertisement.

Advertisements are considered from left to right in `heights`. Each advertisement belongs to the column whose total height is smaller at that time. If both columns have the same total height, it belongs to the left column. Both columns are initially empty.

Return the advertisements in the left and right columns as `[left, right]`. The relative order of advertisements within each column must be the same as in `heights`.

**Constraints:**

- 1 ≤ `heights.length` ≤ 10<sup>5</sup>
- 1 ≤ `heights[i]` ≤ 10<sup>4</sup>

**Example 1:**

> **Input:** heights = [4, 2, 3, 1, 5]
> **Output:** [[4, 1, 5], [2, 3]]
> **Explanation:** The advertisements are placed as follows:
> - Height 4 goes to the left column because the columns begin tied.
> - Heights 2 and 3 go to the right column, whose total height is smaller before each placement.
> - Height 1 goes to the left column, making both column heights 5.
> - Height 5 goes to the left column because ties are resolved in favor of the left column.

**Example 2:**

> **Input:** heights = [10]
> **Output:** [[10], []]

**Example 3:**

> **Input:** heights = [2, 2, 3]
> **Output:** [[2, 3], [2]]

## 推荐算法

**维护左右两列的累计高度，逐条追加到当前较矮的一列**

放置规则只依赖两列此刻的总高度，不能排序后再放，也不要求事后两列高度差最小。每次只更新接收广告的那一列，按原次序追加就自然保留了列内顺序。

设有 n 条广告。时间 O(n)，除两列输出外的辅助空间 O(1)，输出空间 O(n)。

## 伪代码

```text
准备左右两个空列表，两列高度都从 0 开始
依次读取每条广告的高度
    若左列不高于右列，将广告追加到左列并增加左列高度
    否则将广告追加到右列并增加右列高度
按左列、右列的顺序返回两个列表
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<Integer>> arrangeAds(int[] heights) {
        List<Integer> leftColumn = new ArrayList<>();
        List<Integer> rightColumn = new ArrayList<>();
        int leftHeight = 0;
        int rightHeight = 0;

        for (int height : heights) {
            if (leftHeight <= rightHeight) {
                leftColumn.add(height);
                leftHeight += height;
            } else {
                rightColumn.add(height);
                rightHeight += height;
            }
        }

        return Arrays.asList(leftColumn, rightColumn);
    }
}
```

## Signature

```java
public List<List<Integer>> arrangeAds(int[] heights)
```

## Test cases

**Case 1**

```
Input:    heights = [4, 2, 3, 1, 5]
Expected: [[4, 1, 5], [2, 3]]
```

**Case 2**

```
Input:    heights = [10]
Expected: [[10], []]
```

**Case 3**

```
Input:    heights = [2, 2, 3]
Expected: [[2, 3], [2]]
```

**Case 4**

```
Input:    heights = [5, 5, 5, 5, 5]
Expected: [[5, 5, 5], [5, 5]]
```

**Case 5**

```
Input:    heights = [8, 1, 6, 2, 7, 3, 5]
Expected: [[8, 7], [1, 6, 2, 3, 5]]
```
