# Maximum Number of Balanced Shipments

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67874971e20f8f324213c29b/practice?questionId=67874b97e20f8f324213c29c |

## Problem

A company has multiple delivery centers where parcels are arranged sequentially by weight. A shipment is a contiguous sequence of parcels and is considered balanced if the last parcel’s weight is less than the maximum weight in the shipment.

Given the weights of *N* parcels as an integer array, determine the maximum number of balanced shipments that can be formed such that:

1. Each parcel belongs to exactly one shipment.
2. Each shipment consists of only a contiguous sequence of parcels.
3. If no balanced shipment can be formed, return 0.

**Constraints:**
- 1 ≤ weights.length ≤ `$$10^5$$`
- 1 ≤ weights[i] ≤ `$$10^9$$`

**Example 1:**
> **Input:** weights = [1, 2, 3, 2, 6, 3]
**Output:** 2
**Explanation:** The parcels can be divided into two balanced shipments: [1, 2, 3, **2**] and [6, **3**].

**Example 2:**
> **Input:** weights = [4, 5, 6]
**Output:** 0
**Explanation:** No balanced shipment can be formed.

**Example 3:**
> **Input:** weights = [1, 3, 2, 4, 5]
**Output:** 1
**Explanation:** The balanced shipment is [1, 3, 2].

## 推荐算法

**遇到首个严格下降的末件就结束一批**

按例 3，尾部不能成批的包裹可以不计入答案，这与“每件必须分配”的字面要求不同。只要末件比本批前面的最大值轻，就能在这里结束。把第一批截到最早合法位置只会给后续留下更多选择。

包裹数为 n。每件只检查一次，时间 O(n)，辅助空间 O(1)。

## 伪代码

```text
批次数设为 0，当前批还没有最大重量
从左到右读取每件包裹的重量
    若已有更重的前件，就把当前件作为末件，批次数加 1
        清空本批最大重量，下一件另起一批
    否则把当前重量并入本批最大值，相等时不能结束
忽略最后尚未成批的部分，返回批次数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int maximumNumberOfBalancedShipments(int[] weights) {
        int maxWeight = Integer.MIN_VALUE;
        int shipments = 0;
        for (int weight : weights) {
            if (weight < maxWeight) {
                shipments++;  // End the current shipment and start a new one
                maxWeight = -1;  // Reset for the next shipment
            } else {
                maxWeight = Math.max(maxWeight, weight);  // Update the max weight
            }
        }
        // If the last parcel's weight is not the maximum, it can form a balanced shipment
        if (maxWeight != -1 && weights[weights.length - 1] != maxWeight) {
            shipments++;
        }
        return shipments;
     }
}
```

## Signature

```java
public int maximumNumberOfBalancedShipments(int[] weights)
```

## Test cases

**Case 1**

```
Input:    weights = [1, 2, 3, 2, 6, 3]
Expected: 2
```

**Case 2**

```
Input:    weights = [4, 5, 6]
Expected: 0
```

**Case 3**

```
Input:    weights = [1, 3, 2, 4, 5]
Expected: 1
```

**Case 4**

```
Input:    weights = [1, 2, 1, 2, 1, 2]
Expected: 2
```

**Case 5**

```
Input:    weights = [4, 4, 4, 4, 4]
Expected: 0
```

**Case 6**

```
Input:    weights = [3, 1, 2, 1, 3, 2, 1]
Expected: 3
```

**Case 7**

```
Input:    weights = [1]
Expected: 0
```

**Case 8**

```
Input:    weights = [1, 3, 5, 7, 9, 2, 4, 6, 8, 10]
Expected: 1
```

**Case 9**

```
Input:    weights = [6, 5, 4, 3, 2, 1]
Expected: 3
```

**Case 10**

```
Input:    weights = [1, 10, 1, 10, 1, 10, 1]
Expected: 3
```

**Case 11**

```
Input:    weights = [10, 6, 3, 5, 8, 7, 4, 7, 11]
Expected: 2
```

**Case 12**

```
Input:    weights = [8, 5, 4, 7, 2]
Expected: 2
```

**Case 13**

```
Input:    weights = [4, 3, 6, 5, 3, 4, 7, 1]
Expected: 3
```
