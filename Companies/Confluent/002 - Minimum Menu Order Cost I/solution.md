# Minimum Menu Order Cost I

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, BIT_MANIPULATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/68b82ae383188776facc8f07/practice?questionId=68b82be483188776facc8f08 |

## Problem

A food delivery service wants to help customers minimize the total cost when ordering a specific set of dishes from a restaurant menu.

* The menu is given as a list of entries, where each entry contains a unique ID, a price, and a comma-separated list of unique item names (which may represent either a single item or a combo meal), in format `"<item1>,<item2>,..."`.
* Customers provide a list of unique items they wish to order, given as `userWants`.

Your task is to compute the **minimum total cost** required to obtain **all distinct items** in `userWants` by selecting any combination of menu entries.

You may select menu combos that contain duplicate items, as long as every item in `userWants` is covered at least once. Any additional items included in the selected combos that are not in `userWants` can be ignored.

Return the **minimal total cost** to cover every item in `userWants`. If it is impossible to obtain every requested item, return `-1.0`.

**Constraints:**

* 1 ≤ `menu.length` ≤ 100
* 1 ≤ `userWants.length` ≤ 20
* Each menu entry contains at least one item.
* Every item in each menu entry is unique.
* Every item in `userWants` is unique.

**Example 1:**
> **Input:**
> menu = [["1", "5.00", "pizza"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "8.00", "sandwich,coke"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "4.00", "pasta"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "2.00", "coke"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "6.00", "pasta,coke,pizza"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["6", "8.00", "burger,coke,pizza"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["7", "5.00", "sandwich"]],
> userWants = ["sandwich", "pasta", "coke"]
>
> **Output:**
> 11.00
>
> **Explanation:**
> One optimal way is to select menu entries with IDs "3" (pasta), "4" (coke), and "7" (sandwich), which totals 11.00. Alternatively, you can choose "5" (pasta, coke, pizza) and "7" (sandwich), also totaling 11.00. Both options achieve the minimum possible total cost.

**Example 2**

> **Input:**
> menu = [["1", "5.00", "pizza"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "8.00", "sandwich,coke"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "4.00", "pasta"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "2.00", "coke"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "6.00", "pasta,coke,pizza"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["6", "8.00", "burger,coke,pizza"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["7", "5.00", "sandwich"]],
> userWants = ["burger", "pasta"]
>
> **Output:**
> 12.00

 **Example 3**

> **Input:**
> menu = [["1", "5.00", "burger"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "4.00", "fries"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "8.00", "burger,fries"]],
> userWants = ["burger", "pizza"]
>
> **Output:**
> -1.00

## 推荐算法

**用未满足的菜品集合做记忆化搜索**

套餐可以覆盖多种需求，单看每份菜的价格容易错过更便宜的组合。只要知道哪些菜还没买齐，之前选过什么就不再影响后续选择。此题只需最低价，不必记录所有购买组合。

设需要 k 道菜，菜单有 M 项，菜单文本总长为 L。平均时间 O(2^k × (L + Mk))，缓存集合占 O(k × 2^k) 空间，另有菜单拆分的临时开销。

## 伪代码

```text
用集合表示尚缺的菜，缺菜为空时费用为 0
若同一集合此前已经求过，直接使用缓存
逐个检查菜单项，跳过不能满足任何新需求的项
    从缺菜集合中移除它能提供的菜，递归计算剩余费用
    若剩余需求有解，将当前价格和剩余费用相加，用来更新最低价
缓存并返回最低价；若最初的需求无法凑齐，则返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private String[][] menu;
    private Map<Set<String>, Double> memo;

    public double minCostToOrder(String[][] menu, String[] userWants) {
        this.menu = menu;
        this.memo = new HashMap<>();

        Set<String> wantedItems = new HashSet<>(Arrays.asList(userWants));
        double result = findMinCost(wantedItems);

        return result == Double.MAX_VALUE ? -1 : result;
    }

    private double findMinCost(Set<String> remainingItems) {
        if (remainingItems.isEmpty()) {
            return 0.0;
        }

        if (memo.containsKey(remainingItems)) {
            return memo.get(remainingItems);
        }

        double minCost = Double.MAX_VALUE;
        for (String[] menuEntry : menu) {
            double price = Double.parseDouble(menuEntry[1]);
            String[] items = menuEntry[2].split(",");

            // Find which wanted items this menu entry provides
            Set<String> providedItems = new HashSet<>();
            for (String item : items) {
                if (remainingItems.contains(item)) {
                    providedItems.add(item);
                }
            }

            // Skip if this menu entry doesn't provide any wanted items
            if (providedItems.isEmpty()) {
                continue;
            }

            // Calculate remaining items after using this menu entry
            Set<String> newRemainingItems = new HashSet<>(remainingItems);
            newRemainingItems.removeAll(providedItems);

            // Recursively solve for remaining items
            double subCost = findMinCost(newRemainingItems);
            if (subCost != Double.MAX_VALUE) {
                minCost = Math.min(minCost, price + subCost);
            }
        }

        memo.put(remainingItems, minCost);
        return minCost;
    }
}
```

## Signature

```java
public double minCostToOrder(String[][] menu, String[] userWants)
```

## Test cases

**Case 1**

```
Input:    menu = [["1", "5.00", "pizza"], ["2", "8.00", "sandwich,coke"], ["3", "4.00", "pasta"], ["4", "2.00", "coke"], ["5", "6.00", "pasta,coke,pizza"], ["6", "8.00", "burger,coke,pizza"], ["7", "5.00", "sandwich"]]
Input:    userWants = ["sandwich", "pasta", "coke"]
Expected: 11
```

**Case 2**

```
Input:    menu = [["1", "5.00", "pizza"], ["2", "8.00", "sandwich,coke"], ["3", "4.00", "pasta"], ["4", "2.00", "coke"], ["5", "6.00", "pasta,coke,pizza"], ["6", "8.00", "burger,coke,pizza"], ["7", "5.00", "sandwich"]]
Input:    userWants = ["burger", "pasta"]
Expected: 12
```

**Case 3**

```
Input:    menu = [["1", "5.00", "burger"], ["2", "4.00", "fries"], ["3", "8.00", "burger,fries"]]
Input:    userWants = ["burger", "pizza"]
Expected: -1
```

**Case 4**

```
Input:    menu = [["1", "5.00", "burger"], ["2", "4.00", "fries"], ["3", "8.00", "burger,fries"]]
Input:    userWants = ["burger", "fries"]
Expected: 8
```

**Case 5**

```
Input:    menu = [["1", "2.00", "soup"], ["2", "3.00", "salad"], ["3", "8.00", "steak"], ["4", "1.00", "bread"], ["5", "5.00", "soup,salad"], ["6", "10.00", "steak,bread"], ["7", "6.00", "soup,bread"], ["8", "12.00", "steak,salad"], ["9", "15.00", "soup,salad,steak,bread"]]
Input:    userWants = ["soup", "salad", "steak", "bread"]
Expected: 14
```

**Case 6**

```
Input:    menu = [["1", "1.00", "app1"], ["2", "2.00", "app2"], ["3", "3.00", "main1"], ["4", "4.00", "main2"], ["5", "1.50", "dessert"], ["6", "2.50", "app1,app2"], ["7", "6.00", "main1,main2"], ["8", "4.50", "app1,dessert"], ["9", "8.00", "main1,dessert"], ["10", "11.00", "app1,main1,main2,dessert"]]
Input:    userWants = ["app1", "app2", "main1", "main2", "dessert"]
Expected: 10
```

**Case 7**

```
Input:    menu = [["1", "5.00", "specialItem"], ["2", "10.00", "specialItem,extra1"], ["3", "8.00", "specialItem,extra2"], ["4", "15.00", "specialItem,extra1,extra2"]]
Input:    userWants = ["specialItem"]
Expected: 5
```
