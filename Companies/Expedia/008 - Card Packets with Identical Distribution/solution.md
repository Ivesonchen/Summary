# Card Packets with Identical Distribution

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | MEDIUM |
| Topics | MATH, GREEDY |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69ff9cc5574d87bc49006f97/practice?questionId=69ff9cd5574d87bc49006f98 |

## Problem

A trading card company packages sports cards by type into identical packets.

Given an integer array `cardTypes` where `cardTypes[i]` represents the current inventory count of card type `i`, determine the **minimum** total number of additional cards required so that there exists an integer `p >= 2` satisfying the following condition:

* For every card type, the final count is divisible by `p`.

Equivalently, after adding cards, each card type can be split evenly into exactly `p` packets with no leftover cards.

**Constraints:**
- 1 ≤ `cardTypes.length` ≤ 10<sup>5</sup>
- 1 ≤ `cardTypes[i]` ≤ 500

**Example 1:**
> **Input:** cardTypes = [4, 7, 5, 11, 15]
> **Output:** 4
> **Explanation:** Creating 2 packets requires adding 0 + 1 + 1 + 1 + 1 = 4 cards, resulting in [4, 8, 6, 12, 16], all divisible by 2. Creating 3 packets would require 6 additional cards. After checking all valid packet counts, the minimum is 4.

**Example 2:**
> **Input:** cardTypes = [3, 8, 7, 6, 4]
> **Output:** 2

**Example 3:**
> **Input:** cardTypes = [4, 8, 12]
> **Output:** 0

## 推荐算法

**枚举包数，逐类补到不小于库存的最近倍数**

给定包数 p，一类卡还差多少张只由库存除以 p 的余数决定。若最大库存 M 至少是 2，选比 M 更大的包数会让每一类都至少补到 p，不会比取 M 更省。全部库存都是 1 时仍要试两包。

设卡片有 n 类，枚举上限 P = max(2, M)。时间上界 O(nP)，只使用若干计数变量，额外空间 O(1)。

## 伪代码

```text
扫描各类库存得到最大值 M，把当前最少补卡数设为无穷大
依次尝试包数 p 从 2 到 max(2, M)
    本次总数从零开始，逐类计算库存除以 p 的余数 r
        r 为零不用补，否则加上 p − r
        若总数已不小于已知最优值，剩下的类不必再算
    用本次总数尝试更新最少补卡数
返回最少需要增加的卡片数
```

## Solution

```java
import java.util.*;

class Solution {
    public int cardPackets(int[] cardTypes) {
        int maxVal = 0;
        for (int count : cardTypes) {
            if (count > maxVal) {
                maxVal = count;
            }
        }

        int upperBound = Math.max(2, maxVal);
        int best = Integer.MAX_VALUE;

        for (int p = 2; p <= upperBound; p++) {
            int total = 0;

            for (int count : cardTypes) {
                int remainder = count % p;
                if (remainder != 0) {
                    total = total + (p - remainder);
                }
                if (total >= best) {
                    break;
                }
            }
            if (total < best) {
                best = total;
            }
        }

        return best;
    }
}
```

## Signature

```java
public int cardPackets(int[] cardTypes)
```

## Test cases

**Case 1**

```
Input:    cardTypes = [4, 7, 5, 11, 15]
Expected: 4
```

**Case 2**

```
Input:    cardTypes = [3, 8, 7, 6, 4]
Expected: 2
```

**Case 3**

```
Input:    cardTypes = [4, 8, 12]
Expected: 0
```

**Case 4**

```
Input:    cardTypes = [7, 11, 13]
Expected: 3
```

**Case 5**

```
Input:    cardTypes = [3, 9, 15, 4]
Expected: 2
```

**Case 6**

```
Input:    cardTypes = [5, 10, 15, 19]
Expected: 1
```

**Case 7**

```
Input:    cardTypes = [7, 14, 21, 27]
Expected: 1
```

**Case 8**

```
Input:    cardTypes = [1]
Expected: 1
```
