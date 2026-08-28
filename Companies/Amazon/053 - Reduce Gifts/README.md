# Reduce Gifts

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6770752e366afdc1233e4ff5/practice?questionId=6770783f366afdc1233e4ff8 |

## Problem

New Year's Day is around the corner and a company is having a sale. They have a list of items they are considering but they may need to remove some of them. Determine the minimum number of items to remove from an array of prices so that the sum of prices of any **k** items does not exceed a **threshold**. 

Note: If the number of items in the list is less than **k**, then there is no need to remove any more items.

**Constraints:**
- `$$1 <= k <= n <= 10^5$$`
- `$$1 <= threshold <= 10^9$$`
- `$$1 <= prices[i] <= 10^9$$`

**Returns**
`int`: the minimum number of items to remove

**Example 1:**
> **Input:** prices = [3, 2, 1, 4, 6, 5], k = 3, threshold = 14
> **Output:** 1
> **Explanation:** The sum of prices for every k = 3 items must not be more than threshold = 14. The sum of the prices of the last three items is 4 + 6 + 5 = 15. The item priced at $6 can be removed leaving: [3, 2, 1, 4, 5]. No 3-items' prices sum to greater than 14. Only 1 item needs to be removed.

**Example 2:**
> **Input:** prices = [9, 6, 7, 2, 7, 2], k = 2, threshold = 13
> **Output:** 2
> **Explanation:** Items with prices 9 and 7 have a sum larger than 13. After removing these two items, prices = [6, 2, 7, 2]. No 2 items have a sum of prices greater than the threshold.

**Example 3:**
> **Input:** prices = [9, 6, 3, 2, 9, 10, 10, 11], k = 4, threshold = 1
> **Output:** 5
> **Explanation:** Since no price is less than or equal to the threshold, the sum of any k elements will always be greater than the threshold. The threshold only applies to groups of k items. Now the goal is to reduce the arr length to k - 1 which requires the removal of 5 elements.

## Signature

```java
public int reduceGifts(List<Integer> prices, int k, int threshold)
```

## Test cases

**Case 1**

```
Input:    prices = [3, 2, 1, 4, 6, 5]
Input:    k = 3
Input:    threshold = 14
Expected: 1
```

**Case 2**

```
Input:    prices = [9, 6, 7, 2, 7, 2]
Input:    k = 2
Input:    threshold = 13
Expected: 2
```

**Case 3**

```
Input:    prices = [9, 6, 3, 2, 9, 10, 10, 11]
Input:    k = 4
Input:    threshold = 1
Expected: 5
```

**Case 4**

```
Input:    prices = [5, 1, 3, 8, 7]
Input:    k = 2
Input:    threshold = 9
Expected: 2
```

**Case 5**

```
Input:    prices = [7, 8, 9, 10, 11, 12]
Input:    k = 3
Input:    threshold = 15
Expected: 4
```

**Case 6**

```
Input:    prices = [9, 6, 7, 2, 7, 2]
Input:    k = 2
Input:    threshold = 13
Expected: 2
```
