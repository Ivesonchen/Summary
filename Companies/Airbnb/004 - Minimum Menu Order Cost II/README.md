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
