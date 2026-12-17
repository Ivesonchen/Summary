# Shift Units Protection

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a32d41a65569fa70cc7eb93/practice?questionId=6a32d45b65569fa70cc7eb97 |

## Problem

In a city's management system, each city has a given population, and some cities are equipped with security units. You are given an integer array `population` of length `n` and a binary string `unit` of the same length, where the `$$i^{\text{th}}$$` character of `unit` is `'1'` means city `i` has a security unit and `'0'` means it does not.

In one relocation, a security unit at city `i` (where `i > 0`) can be moved one step to the left to city `i − 1`. Each unit may be relocated **at most once**. A city is protected if it has **at least one** security unit after all relocations.

Return the **maximum** total population that can be protected by optimally relocating the security units, or `0` if no units exist (all characters in `unit` are `'0'`).

**Constraints:**
- `$$1$$` ≤ `n` ≤ `$$10^5$$`
- `$$1$$` ≤ `population[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** population = [10, 5, 8, 9, 6], unit = "01101"
> **Output:** 27
> **Explanation:** Move the unit at city 1 to city 0, and move the unit at city 4 to city 3. Now the unit becomes "10110". The protected cities are 0, 2, and 3, with a combined population of 10 + 8 + 9 = 27, which is the maximal total population you can achieve.

**Example 2:**
> **Input:** population = [20, 10, 9, 30, 20, 19], unit = "011011"
> **Output:** 80

**Example 3:**
> **Input:** population = [5, 4, 5, 1], unit = "0111"
> **Output:** 14

## 推荐算法

**按位置做两状态动态规划，避免重复统计同一座城市**

按从左到右的顺序考虑已有单位。每个单位只能留在原地或左移一格，冲突只会发生在相邻的两个单位之间。记住上一个单位留守和左移时的最佳覆盖量，就能判断当前左移能否带来新增人口。

设有 n 座城市、m 个单位。时间 O(n)，存储单位位置的空间 O(m)，状态转移额外只需 O(1)。

## 伪代码

```text
按位置收集所有单位，没有单位时返回 0
首个单位的两种分数分别为本城人口与左邻人口，越界的选择标为不可行
逐个考虑下一个单位：
    留守分数 ← 上轮较大分数 + 本城人口
    若两单位不相邻，左移分数 ← 上轮较大分数 + 左邻人口
    若相邻，比较「上个留守、左邻已计过」和「上个左移、这次新增左邻人口」
    同时替换两个状态，再处理下一个位置
返回最后两个分数中较大的一个
```

## Solution

```java
import java.util.*;

class Solution {
    public int maxProtectedPopulation(int[] population, String unit) {
        // collect 0-based positions of all security units
        List<Integer> pos = new ArrayList<>();
        for (int i = 0; i < unit.length(); i++) {
            if (unit.charAt(i) == '1') {
                pos.add(i);
            }
        }

        int k = pos.size();
        if (k == 0) {
            return 0;
        }

        int stay = population[pos.get(0)];
        int move = pos.get(0) > 0 ? population[pos.get(0) - 1] : Integer.MIN_VALUE / 2;

        for (int j = 1; j < k; j++) {
            int cur = pos.get(j);
            int prev = pos.get(j - 1);

            int newStay = Math.max(stay, move) + population[cur];
            int newMove;

            if (cur == 0) {
                newMove = Integer.MIN_VALUE / 2;
            } else if (cur == prev + 1) {
                // if previous unit stayed at cur-1, shifting cur there covers no new city
                newMove = Math.max(stay, move + population[cur - 1]);
            } else {
                newMove = Math.max(stay, move) + population[cur - 1];
            }

            stay = newStay;
            move = newMove;
        }

        return Math.max(stay, move);
    }
}
```

## Signature

```java
public int maxProtectedPopulation(int[] population, String unit)
```

## Test cases

**Case 1**

```
Input:    population = [10, 5, 8, 9, 6]
Input:    unit = "01101"
Expected: 27
```

**Case 2**

```
Input:    population = [20, 10, 9, 30, 20, 19]
Input:    unit = "011011"
Expected: 80
```

**Case 3**

```
Input:    population = [5, 4, 5, 1]
Input:    unit = "0111"
Expected: 14
```

**Case 4**

```
Input:    population = [5, 6, 2]
Input:    unit = "011"
Expected: 11
```

**Case 5**

```
Input:    population = [10, 1, 5]
Input:    unit = "110"
Expected: 11
```

**Case 6**

```
Input:    population = [1, 10, 1, 8, 1]
Input:    unit = "01010"
Expected: 18
```

**Case 7**

```
Input:    population = [10000]
Input:    unit = "1"
Expected: 10000
```

**Case 8**

```
Input:    population = [5, 3, 7]
Input:    unit = "000"
Expected: 0
```
