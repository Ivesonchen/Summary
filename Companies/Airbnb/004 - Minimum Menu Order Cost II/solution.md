# Minimum Menu Order Cost II

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68b8f88983188776facc8fc8/practice?questionId=68b8f94083188776facc8fc9 |

## Problem

A food delivery service wants to help customers minimize the total cost of ordering a specific set of dishes from a restaurant menu.

* The menu is provided as a list of entries, where each entry consists of a unique ID, a price, and a comma-separated list of unique item names (representing either a single item or a combo meal), in the format `"<item1>,<item2>,..."`.
* The customer specifies their order as `userWants`, a list of unique item names they wish to obtain.

Your task is to **find all unique combinations** of menu entry IDs such that:

* The selected menu entries together provide all items in `userWants`.
* The total cost of the selected entries is minimized.
* Any extra items included in the selected combos that are not part of `userWants` can be ignored.

Return a list of all unique combinations of menu entry IDs (in any order within each combination) that achieve the **minimum total cost** and **cover all items** in `userWants`.
If it is impossible to fulfill the order, return an empty list.

**Note:** Each combination must be returned as a list of IDs. The order of IDs within a combination is unimportant, and the combinations themselves may be returned in any order.  For floating-point comparisons, consider two total costs equal if their difference is within an epsilon of `1e-6`.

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
> useWants = ["sandwich", "pasta", "coke"]
>
> **Output:**
> [["3", "4", "7"], ["5", "7"]]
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
> [["3", "6"]]

 **Example 3**

> **Input:**
> menu = [["1", "5.00", "specialItem"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "10.00", "specialItem,extra1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "8.00", "specialItem,extra2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "15.00", "specialItem,extra1,extra2"]],
> userWants = ["specialItem", "nonExistingItem"]
>
> **Output:**
> []

## 推荐算法

**按剩余菜品记忆化搜索，同时保存所有最低价组合**

同一批菜无论怎样被点到，之后的问题只取决于还缺哪些菜。每次至少覆盖一道缺菜才能递归。遇到更低价格要清空旧方案，同价则合并。把套餐编号排好序后再去重，避免把购买顺序当成不同方案。

设 k 为需求菜数，L 为菜单总长度，M 为条目数，P 为合并时处理的候选组合总数。平均时间 O(2^k × (L + Mk) + Pk log(k + 1))，空间为 O(k × 2^k) 加缓存中所有组合的长度。

## 伪代码

```text
把尚缺菜品集合当作状态，缓存该状态的最低价与所有最优编号组合
若不缺菜，返回价格 0 和一个空组合；若已有缓存则复用
逐项尝试能提供至少一道缺菜的套餐：
    去掉套餐已覆盖的需求，递归求剩余菜品的最优结果
    若无解就跳过，否则把套餐价加到子问题的最低价上
    更便宜就替换最低价并清空旧组合；在误差内同价时加入新组合
    每个组合都加入本次编号，再按编号排序并去重
缓存结果；最初需求无法满足时返回空列表，否则返回所有最低价组合
```

## Solution

```java
import java.util.*;
import java.math.*;

class MemoResult {
    double cost;
    Set<List<String>> combinations;

    MemoResult(double cost, Set<List<String>> combinations) {
        this.cost = cost;
        this.combinations = combinations;
    }
}

public class Solution {
    private String[][] menu;
    private Map<Set<String>, MemoResult> memo;

    public List<List<String>> minCostToOrder(String[][] menu, String[] userWants) {
        this.menu = menu;
        this.memo = new HashMap<>();

        Set<String> wantedItems = new HashSet<>(Arrays.asList(userWants));
        MemoResult result = dfs(wantedItems);

        return result.cost == Double.MAX_VALUE ? new ArrayList<>() : new ArrayList<>(result.combinations);
    }

    private MemoResult dfs(Set<String> remainingItems) {
        // Base case
        if (remainingItems.isEmpty()) {
            Set<List<String>> baseCombo = new HashSet<>();
            baseCombo.add(new ArrayList<>());
            return new MemoResult(0.0, baseCombo);
        }

        if (memo.containsKey(remainingItems)) {
            return memo.get(remainingItems);
        }

        double minCost = Double.MAX_VALUE;
        Set<List<String>> minCostCombinations = new HashSet<>();

        // Iterate through every menu entry to see if it can satisfy some remaining items.
        for (String[] menuEntry : this.menu) {
            String id = menuEntry[0];
            double price = Double.parseDouble(menuEntry[1]);
            String[] itemsOnMenu = menuEntry[2].split(",");

            // Find which of the remaining wanted items this menu entry provides.
            Set<String> providedItems = new HashSet<>();
            for (String item : itemsOnMenu) {
                if (remainingItems.contains(item)) {
                    providedItems.add(item);
                }
            }

            if (providedItems.isEmpty()) {
                continue;
            }

            // Calculate the new set of items needed after buying this menu entry.
            Set<String> newRemainingItems = new HashSet<>(remainingItems);
            newRemainingItems.removeAll(providedItems);

            MemoResult subResult = dfs(newRemainingItems);

            if (subResult.cost != Double.MAX_VALUE) {
                double currentPathCost = price + subResult.cost;
                double epsilon = 1e-6; // For safe floating-point comparison.

                if (currentPathCost < minCost - epsilon) {
                    minCost = currentPathCost;
                    minCostCombinations.clear(); // Discard more expensive combinations.
                }

                // If this path is equally cheap, add its combinations.
                if (Math.abs(currentPathCost - minCost) < epsilon) {
                     for (List<String> subCombo : subResult.combinations) {
                        List<String> newCombo = new ArrayList<>(subCombo);
                        newCombo.add(id);

                        Collections.sort(newCombo);
                        minCostCombinations.add(newCombo);
                    }
                }
            }
        }

        MemoResult finalResult = new MemoResult(minCost, minCostCombinations);
        memo.put(remainingItems, finalResult);

        return finalResult;
    }
}
```

## Signature

```java
public List<List<String>> minCostToOrder(String[][] menu, String[] userWants)
```

## Test cases

**Case 1**

```
Input:    menu = [["1", "5.00", "pizza"], ["2", "8.00", "sandwich,coke"], ["3", "4.00", "pasta"], ["4", "2.00", "coke"], ["5", "6.00", "pasta,coke,pizza"], ["6", "8.00", "burger,coke,pizza"], ["7", "5.00", "sandwich"]]
Input:    userWants = ["sandwich", "pasta", "coke"]
Expected: [["3", "4", "7"], ["5", "7"]]
```

**Case 2**

```
Input:    menu = [["1", "5.00", "pizza"], ["2", "8.00", "sandwich,coke"], ["3", "4.00", "pasta"], ["4", "2.00", "coke"], ["5", "6.00", "pasta,coke,pizza"], ["6", "8.00", "burger,coke,pizza"], ["7", "5.00", "sandwich"]]
Input:    userWants = ["burger", "pasta"]
Expected: [["3", "6"]]
```

**Case 3**

```
Input:    menu = [["1", "5.00", "specialItem"], ["2", "10.00", "specialItem,extra1"], ["3", "8.00", "specialItem,extra2"], ["4", "15.00", "specialItem,extra1,extra2"]]
Input:    userWants = ["specialItem", "nonExistingItem"]
Expected: []
```

**Case 4**

```
Input:    menu = [["1", "5.00", "burger"], ["2", "4.00", "fries"], ["3", "8.00", "burger,fries"]]
Input:    userWants = ["burger", "fries"]
Expected: [["3"]]
```

**Case 5**

```
Input:    menu = [["1", "2.00", "soup"], ["2", "3.00", "salad"], ["3", "8.00", "steak"], ["4", "1.00", "bread"], ["5", "5.00", "soup,salad"], ["6", "10.00", "steak,bread"], ["7", "6.00", "soup,bread"], ["8", "12.00", "steak,salad"], ["9", "15.00", "soup,salad,steak,bread"]]
Input:    userWants = ["soup", "salad", "steak", "bread"]
Expected: [["3", "4", "5"], ["1", "2", "3", "4"]]
```

**Case 6**

```
Input:    menu = [["1", "2.00", "A"], ["2", "3.00", "B"], ["3", "3.00", "C"], ["4", "5.00", "A,B"], ["5", "5.00", "A,C"], ["6", "6.00", "B,C"], ["7", "2.00", "A"], ["8", "3.00", "B"], ["9", "3.00", "C"], ["10", "8.00", "A,B,C"]]
Input:    userWants = ["A", "B", "C"]
Expected: [["6", "7"], ["2", "5"], ["4", "9"], ["1", "2", "3"], ["1", "8", "9"], ["1", "2", "9"], ["7", "8", "9"], ["3", "4"], ["5", "8"], ["1", "6"], ["2", "7", "9"], ["3", "7", "8"], ["1", "3", "8"], ["2", "3", "7"], ["10"]]
```
