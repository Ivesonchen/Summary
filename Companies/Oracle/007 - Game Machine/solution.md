# Game Machine

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | HARD |
| Topics | PREFIX_SUM |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/68f6f35f86f7cb4953d40fbb/practice?questionId=68f6f36986f7cb4953d40fbc |

## Problem

*(This question is a variation of the LeetCode question [134. Gas Station](https://leetcode.com/problems/gas-station/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

In a vertical game tower, each layer has an **energy cost** to pass through and provides a **reward point** value that may be positive or negative. You are given two integer arrays, `energyCosts` and `points`, and an integer `initialEnergy`.

* `energyCosts[i]` represents the energy required to move from layer `i` to layer `i + 1`.
* `points[i]` represents the reward gained (or lost) upon successfully passing through layer `i`.

You may choose **any layer** as your starting point.
The ball begins with `initialEnergy` and continues passing downward through consecutive layers until it runs out of energy.
Once the remaining energy is insufficient to pass through the next layer, the game stops immediately.

Your goal is to determine the **starting index** `i` that allows you to achieve the **maximum** total reward points before the energy runs out.

If multiple starting indices yield the same maximum total points, return the **smallest index**. If it is impossible to pass through any layer, return `-1`.

**Constraints:**

* 1 ≤ `energyCosts.length`, `points.length` ≤ 10⁵
* `energyCosts.length` = `points.length`
* 1 ≤ `initialEnergy` ≤ 10⁹
* −10⁴ ≤ `points[i]` ≤ 10⁴
* 1 ≤ `energyCosts[i]` ≤ 10⁴

**Example 1:**
> **Input:** energyCosts = [2, 2, 2], points = [3, 4, 5], initialEnergy = 4
> **Output:** 1
> **Explanation:** Starting from index 1 yields the best total points. The ball passes layers 1 and 2 with a total energy cost of 4 and total points of 9. Instead, starting at index 0 gives only 7 points, and index 2 gives 5 points.

**Example 2:**
> **Input:** energyCosts = [3, 1, 1], points = [5, -10, 6], initialEnergy = 2
> **Output:** 2

**Example 3:**
> **Input:** energyCosts = [1, 2, 3, 4, 2], points = [4, -5, 10, -3, 7], initialEnergy = 6
> **Output:**  2

## 推荐算法

**双指针维护每个起点必须走完的最长区间**

能量够就必须继续，即使下一层扣分也不能提前停。每层耗能为正，去掉最左一层后，原来能通过的其余层仍然能通过。右端因此只需前进，且只有窗口非空时才有合法起点。

共有 n 层。每层最多进入和离开窗口各一次，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
窗口初始为空，累计耗能和得分为零，最高分设为负无穷，答案为 -1
从上到下依次尝试每个起点
    只要还能通过右端的下一层，就加上它的耗能和分数，右端前进
    若一层也过不了，将右端移到下一起点，跳过本次评分
    否则仅在得分严格更高时更新最高分和起点，平分保留较小下标
    从两项累计值中扣掉起点这一层，为下一个起点腾出能量
返回记录的起点，全部无法通过时仍为 -1
```

## Solution

```java
class Solution {
    public int bestStart(int[] energyCosts, int[] points, int initialEnergy) {
        int end = 0, best = -1;
        long spent = 0, score = 0, high = Long.MIN_VALUE;
        for (int start = 0; start < points.length; start++) {
            while (end < points.length && spent + energyCosts[end] <= initialEnergy) {
                spent += energyCosts[end];
                score += points[end++];
            }
            if (end == start) {
                end++;
                continue;
            }
            if (score > high) {
                high = score;
                best = start;
            }
            spent -= energyCosts[start];
            score -= points[start];
        }
        return best;
    }
}
```

## Signature

```java
public int bestStart(int[] energyCosts, int[] points, int initialEnergy)
```

## Test cases

**Case 1**

```
Input:    energyCosts = [2, 2, 2]
Input:    points = [3, 4, 5]
Input:    initialEnergy = 4
Expected: 1
```

**Case 2**

```
Input:    energyCosts = [3, 1, 1]
Input:    points = [5, -10, 6]
Input:    initialEnergy = 2
Expected: 2
```

**Case 3**

```
Input:    energyCosts = [1, 2, 3, 4, 2]
Input:    points = [4, -5, 10, -3, 7]
Input:    initialEnergy = 6
Expected: 2
```

**Case 4**

```
Input:    energyCosts = [2, 3, 1, 2, 1, 4, 2, 1, 1, 3]
Input:    points = [1, 8, -2, 4, 3, -5, 6, 2, 1, 7]
Input:    initialEnergy = 7
Expected: 6
```

**Case 5**

```
Input:    energyCosts = [5, 5]
Input:    points = [100, 100]
Input:    initialEnergy = 3
Expected: -1
```

**Case 6**

```
Input:    energyCosts = [1, 1, 1]
Input:    points = [5, 5, 0]
Input:    initialEnergy = 1
Expected: 0
```

**Case 7**

```
Input:    energyCosts = [2, 2, 2, 2]
Input:    points = [-1, -1, -1, 10]
Input:    initialEnergy = 2
Expected: 3
```
