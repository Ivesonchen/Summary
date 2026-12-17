# Distinct Wall Crossing on Number Line

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | HARD |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/697460ada0697bac5fdca97d/practice?questionId=697460b3a0697bac5fdca97e |

## Problem

You are running along an infinite number line containing several invisible walls. Your goal is to cross the **maximum number of distinct walls** using at most a given amount of energy.

You start at position `0` with initial energy `E`. You can move one unit left or right per move (from position `n` to `n + 1` or `n - 1`). As you explore the number line, you will encounter various walls, each with a unique location and a specific energy cost to cross.

The mechanics of movement and wall crossing are as follows:

- Each wall is positioned at a coordinate of the form `x + 0.5`, where `x` is an integer. Unlike extended barriers, a wall is simply a single point situated between two adjacent integers. All wall locations are unique.
- When moving between two adjacent integers, the energy cost depends on whether you cross a wall:
    - If there is no wall between your current and next position, the move costs `1` unit of energy.
    - If your move crosses a wall, you must pay that wall's crossing cost instead.
- You may cross the same wall multiple times, and each crossing always costs the full crossing cost. However, each wall is only counted **once** towards your total of distinct walls crossed, regardless of how many times you cross it.
- You may change direction and revisit walls, as long as the total energy spent does not exceed `E`.

Given lists `wallCoordinates` (positions of walls) and `wallCosts` (energy costs to cross each wall), and an integer `E` (starting energy), return the **maximum** number of distinct walls you can cross using at most `E` energy.

**Constraints:**

- 1 ≤ `wallCoordinates.length` ≤ 10<sup>5</sup>
- `wallCoordinates.length` == `wallCosts.length`
- Each value in `wallCoordinates` is unique
- 1 ≤ `wallCosts[i]` ≤ 10<sup>9</sup>
- 1 ≤ `E` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** wallCoordinates = [0.5, 1.5, 3.5], wallCosts = [2, 3, 1], E = 6
> **Output:** 2
> **Explanation:** With 6 units of energy, the maximum number of distinct walls you can cross is 2.
><img src="https://res.cloudinary.com/algro/image/upload/v1770274562/production/post/697460ada0697bac5fdca97d/spch7aotgcaruc39uwkj.png" alt="" />
> One possible way:
> - Move from 0 to 1 (crossing wall at 0.5, cost 2 energy)
> - Move from 1 to 2 (crossing wall at 1.5, cost 3 energy)
> - Total energy used: 2 (for 0.5) + 3 (for 1.5) + 1 (for the step from 2 to 3 without a wall) = 6
>
>  It is not possible to cross all three walls, or to cross just the walls at 0.5 and 3.5 within the energy budget, because reaching 3.5 requires crossing 1.5 first.

**Example 2:**
> **Input:** wallCoordinates = [0.5], wallCosts = [3], E = 3
> **Output:** 1

**Example 3:**
> **Input:** wallCoordinates = [-1.5, 0.5, 2.5], wallCosts = [1, 2, 1], E = 5
> **Output:** 2

## 推荐算法

**把两侧的过墙代价做成前缀表，双指针枚举折返路线**

从原点出发，同侧只能按由近到远的顺序跨墙。要覆盖两侧，先去的一侧至少要往返一次，另一侧只需单程。多转向不能增加途经的不同墙数，却会重复付费。因此只需比较单侧路线和两种先后顺序。

设有 n 道墙。按距离排序时间 O(n log n)，建前缀表和两次双指针扫描时间 O(n)，空间 O(n)。

## 伪代码

```text
将墙按原点左右分开，各自按距原点的距离递增排列
对每侧第 i 道墙（从 1 起，距离为 d），算出单程花费
    共走 ⌊d⌋+1 步，扣掉 i 个有墙的步数，再加上前 i 道墙的费用和
在两张递增的花费表上分别二分，先用预算内单侧最多能跨的墙数作为答案
依次尝试先左后右和先右后左
    另一侧的指针从最远处开始，逐渐增加先走一侧的墙数 i
        扣掉该侧两倍单程费，若已经超支就停止这种顺序
        把另一侧指针退到余款能到达的最远位置，用两侧墙数之和更新答案
返回最多能跨过的不同墙数
```

## Solution

```java
import java.util.*;

class Solution {
    public int maxDistinctWalls(double[] wallCoordinates, int[] wallCosts, int E) {
        List<double[]> leftWalls = new ArrayList<>();
        List<double[]> rightWalls = new ArrayList<>();

        int count = wallCoordinates.length;
        int idx = 0;

        // Separate walls into left (negative) and right (positive) lists
        while (idx < count) {
            double pos = wallCoordinates[idx];
            double cost = (double) wallCosts[idx];

            if (pos < 0) {
                leftWalls.add(new double[] {Math.abs(pos), cost});
            } else {
                rightWalls.add(new double[] {pos, cost});
            }
            idx = idx + 1;
        }

        Collections.sort(leftWalls, (a, b) -> Double.compare(a[0], b[0]));
        Collections.sort(rightWalls, (a, b) -> Double.compare(a[0], b[0]));

        long[] leftPrefix = getPrefixCosts(leftWalls);
        long[] rightPrefix = getPrefixCosts(rightWalls);

        int maxWalls = 0;

        // One-way Left
        int leftOnly = countMax(leftPrefix, E);
        if (leftOnly > maxWalls) {
            maxWalls = leftOnly;
        }

        // One-way Right
        int rightOnly = countMax(rightPrefix, E);
        if (rightOnly > maxWalls) {
            maxWalls = rightOnly;
        }

        // Left then Right (Round trip on Left)
        int leftRight = countRoundTrip(leftPrefix, rightPrefix, E);
        if (leftRight > maxWalls) {
            maxWalls = leftRight;
        }

        // Right then Left (Round trip on Right)
        int rightLeft = countRoundTrip(rightPrefix, leftPrefix, E);
        if (rightLeft > maxWalls) {
            maxWalls = rightLeft;
        }

        return maxWalls;
    }

    private long[] getPrefixCosts(List<double[]> walls) {
        int size = walls.size();
        long[] prefix = new long[size];
        long costSum = 0;
        int i = 0;

        while (i < size) {
            double[] wall = walls.get(i);
            double pos = wall[0];
            int cost = (int) wall[1];

            costSum = costSum + cost;

            long totalIntervals = (long) Math.floor(pos) + 1;
            long wallsCrossed = i + 1;
            long emptySteps = totalIntervals - wallsCrossed;

            prefix[i] = costSum + emptySteps;
            i = i + 1;
        }
        return prefix;
    }

    private int countMax(long[] costs, long energy) {
        int low = 0;
        int high = costs.length - 1;
        int res = 0;

        // Find maximum reachable wall index
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (costs[mid] <= energy) {
                res = mid + 1;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return res;
    }

    private int countRoundTrip(long[] primary, long[] secondary, long energy) {
        int maxCount = 0;
        int pLen = primary.length;
        int sLen = secondary.length;

        int i = 0;
        int j = sLen - 1; // j starts at the largest possible number of walls on the secondary side

        while (i < pLen) {
            long tripCost = primary[i] * 2;

            if (tripCost > energy) {
                break;
            }

            long remaining = energy - tripCost;

            while (j >= 0) {
                if (secondary[j] <= remaining) {
                    break;
                }
                j = j - 1;
            }

            if (j >= 0) {
                int total = (i + 1) + (j + 1);
                if (total > maxCount) {
                    maxCount = total;
                }
            }
            i = i + 1;
        }
        return maxCount;
    }
}
```

## Signature

```java
public int maxDistinctWalls(double[] wallCoordinates, int[] wallCosts, int E)
```

## Test cases

**Case 1**

```
Input:    wallCoordinates = [0.5, 1.5, 3.5]
Input:    wallCosts = [2, 3, 1]
Input:    E = 6
Expected: 2
```

**Case 2**

```
Input:    wallCoordinates = [0.5]
Input:    wallCosts = [3]
Input:    E = 3
Expected: 1
```

**Case 3**

```
Input:    wallCoordinates = [-1.5, 0.5, 2.5]
Input:    wallCosts = [1, 2, 1]
Input:    E = 5
Expected: 2
```

**Case 4**

```
Input:    wallCoordinates = [0.5]
Input:    wallCosts = [3]
Input:    E = 2
Expected: 0
```

**Case 5**

```
Input:    wallCoordinates = [0.5, 1.5, 2.5]
Input:    wallCosts = [5, 1, 1]
Input:    E = 4
Expected: 0
```

**Case 6**

```
Input:    wallCoordinates = [1000.5, -1000.5]
Input:    wallCosts = [1, 1]
Input:    E = 1001
Expected: 1
```

**Case 7**

```
Input:    wallCoordinates = [0.5, 1.5]
Input:    wallCosts = [1, 1]
Input:    E = 0
Expected: 0
```

**Case 8**

```
Input:    wallCoordinates = [-0.5, 0.5]
Input:    wallCosts = [1, 1]
Input:    E = 3
Expected: 2
```

**Case 9**

```
Input:    wallCoordinates = [0.5, 1.5, 2.5]
Input:    wallCosts = [1, 1, 1]
Input:    E = 3
Expected: 3
```
