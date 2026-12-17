# Alien Base Attack

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/6798653e4b8bccaed413d52c/practice?questionId=679da470996c3c60bd38b5ba |

## Problem

Design a simulation for an alien base attack game. The alien base is represented by the interval `[0, n]`, where `n` is a positive integer. Each attack is executed at a coordinate `x` and destroys the segment `[x, x+1]` of the base. After a series of attacks,  determine whether the entire base has been destroyed.

Implement  `AlienBaseAttack` class that supports the following operations:
- `AlienBaseAttack(int base)`: Initializes the object with an alien base of length `n`.
- `void attack(double x)`: Simulates an attack at coordinate `x`, destroying the segment `[x, x+1]`.
- `boolean isGameOver()`: Returns `true` if the entire base `[0, n]` has been destroyed; otherwise, returns `false`.

**Constraints:**
- `n` is a positive integer.
- Coordinate `x` can be a decimal.
- Attacks may target fractional coordinates.
- All attack coordinates are within the base range `[0, n]`.

**Example 1:**
> **Input:**
["AlienBaseAttack", "attack", "isGameOver", "attack", "isGameOver"]
[[1.0], [0.25], [], [0], []]
**Output:**
[null, null, false, null, true]
> **Explanation:**
>- `AlienBaseAttack game = new AlienBaseAttack(1);`  // The base covers the interval `[0, 1]`.
> - `game.attack(0.25);` // Attacks at `0.25`, destroying the segment `[0.25, 1.25]`; the base is not yet fully destroyed.
> - `game.isGameOver();` // Return `false`, since the entire base `[0, 1]` is not fully destroyed.
> - `game.attack(0);` // Attacks at `0`, destroying the segment `[0, 1]`. The intervals merge, forming `[0, 1.25]`.
> - `game.isGameOver();` // Return `true`, since the entire base `[0, 1]` is fully destroyed.

**Example 2:**
> **Input:**
["AlienBaseAttack",  "attack",  "attack",  "isGameOver",  "attack",  "isGameOver"]
[[2.0], [0], [1.5], [], [1.0], []]
**Output:**
[null, null, null, false, null, true]

**Example 3:**
> **Input:**
["AlienBaseAttack", "attack", "attack", "isGameOver"]
[[2.0], [0.3], [0.9], []]
**Output:**
[null, null, null, false]

## 推荐算法

**将连续区间拆成单位格，只记录每格尚未覆盖的部分**

每次覆盖区间的长度恰好为 1，所以只会碰到起点所在格的右端和下一格的左端。每格剩余部分始终是一个连续区间，完全覆盖后就可以从表里移除。这也解释了为什么重复操作不能重复扣长度。

设初始长度 n。初始化时间和空间 O(n)，单次更新平均时间 O(1)，判空时间 O(1)。

## 伪代码

```text
为第 i 个单位格记录尚未覆盖的区间 [i, i+1]
处理左端为 x 的覆盖时，令 i 为 x 的整数部分
    若格 i 还存在，用 x 截短它的右端，全部覆盖则移除
    若格 i+1 还存在，用 x+1 推进它的左端，全部覆盖则移除
    未相交或已经移除的格子无需处理
查询时，表为空就表示整个区间已经覆盖
```

## Solution

```java
import java.util.*;

class AlienBaseAttack {
    private int n;
    private Map<Integer, double[]> healthy;

    public AlienBaseAttack(double base) {
        this.n = (int) base;
        this.healthy = new HashMap<>();

        for (int i = 0; i < n; i++) {
            healthy.put(i, new double[]{i, i + 1});
        }
    }

    public void attack(double x) {
        int i = (int) x;

        // Attack the tail of cell i.
        if (healthy.containsKey(i)) {
            double[] range = healthy.get(i);
            double start = range[0], end = range[1];

            if (x <= start) {
                healthy.remove(i);
            } else if (x < end) {
                healthy.put(i, new double[]{start, x});
            }
        }

        // Attack the head of cell i + 1.
        int j = i + 1;

        if (healthy.containsKey(j)) {
            double[] range = healthy.get(j);
            double start = range[0], end = range[1];
            double newStart = x + 1;

            if (newStart >= end) {
                healthy.remove(j);
            } else if (newStart > start) {
                healthy.put(j, new double[]{newStart, end});
            }
        }
    }

    public boolean isGameOver() {
        return healthy.isEmpty();
    }
}
```

## Signature

```java
public void attack(double x)
public boolean isGameOver()
```

## Test cases

**Case 1**

```
# AlienBaseAttack
Input:    arg0 = 1
Expected: null
# attack
Input:    x = 0.25
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 0
Expected: null
# isGameOver
Expected: true
```

**Case 2**

```
# AlienBaseAttack
Input:    arg0 = 2
Expected: null
# attack
Input:    x = 0
Expected: null
# attack
Input:    x = 1.5
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 1
Expected: null
# isGameOver
Expected: true
```

**Case 3**

```
# AlienBaseAttack
Input:    arg0 = 2
Expected: null
# attack
Input:    x = 0.3
Expected: null
# attack
Input:    x = 0.9
Expected: null
# isGameOver
Expected: false
```

**Case 4**

```
# AlienBaseAttack
Input:    arg0 = 5
Expected: null
# attack
Input:    x = 1.2
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 3.8
Expected: null
# attack
Input:    x = 0
Expected: null
# attack
Input:    x = 1
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 2.2
Expected: null
# attack
Input:    x = 3.2
Expected: null
# attack
Input:    x = 4.8
Expected: null
# isGameOver
Expected: true
```

**Case 5**

```
# AlienBaseAttack
Input:    arg0 = 10
Expected: null
# attack
Input:    x = 2.5
Expected: null
# attack
Input:    x = 5.8
Expected: null
# attack
Input:    x = 0
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 1
Expected: null
# attack
Input:    x = 2
Expected: null
# attack
Input:    x = 3.5
Expected: null
# attack
Input:    x = 4.5
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 5.5
Expected: null
# attack
Input:    x = 6.8
Expected: null
# attack
Input:    x = 7.8
Expected: null
# attack
Input:    x = 8.8
Expected: null
# attack
Input:    x = 9.8
Expected: null
# isGameOver
Expected: true
```
