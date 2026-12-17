# Minimize Shopping Department Visits

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | EASY |
| Topics | ARRAY, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c327611f64f4312b0a3e1d/practice?questionId=68c327671f64f4312b0a3e1e |

## Problem

You are preparing for a camping trip and need to purchase groceries from a supermarket. Each product in the store belongs to a specific department, such as `"Dairy"`, `"Produce"`, or `"Pantry"`.

You are given:

* A 2D list `products`, where each element is a pair `[<productName>, <department>]` representing a product and its corresponding department.
* A list `shoppingList`, which contains the names of products you plan to buy.

Normally, you would buy products following the order in `shoppingList`, which may require revisiting the same department multiple times. To save time, you instead decide to group your purchases by department: you collect all products from one department before moving to the next, minimizing department switches.

Return the number of department visits you save by using this grouped strategy compared to shopping strictly in the order of `shoppingList`.

**Constraints:**

* 1 ≤ `products.length` ≤ 10⁴
* 1 ≤ `shoppingList.length` ≤ 10⁴

**Example:**

> **Input:** products = \[
> &nbsp;&nbsp;["Cheese", "Dairy"],
> &nbsp;&nbsp;["Carrots", "Produce"],
> &nbsp;&nbsp;["Potatoes", "Produce"],
> &nbsp;&nbsp;["Canned Tuna", "Pantry"],
> &nbsp;&nbsp;["Romaine Lettuce", "Produce"],
> &nbsp;&nbsp;["Chocolate Milk", "Dairy"],
> &nbsp;&nbsp;["Flour", "Pantry"],
> &nbsp;&nbsp;["Iceberg Lettuce", "Produce"],
> &nbsp;&nbsp;["Coffee", "Pantry"],
> &nbsp;&nbsp;["Pasta", "Pantry"],
> &nbsp;&nbsp;["Milk", "Dairy"],
> &nbsp;&nbsp;["Blueberries", "Produce"],
> &nbsp;&nbsp;["Pasta Sauce", "Pantry"]],
> shoppingList = \["Blueberries", "Milk", "Coffee", "Flour", "Cheese", "Carrots"]
> **Output:** 2
**Explanation:** The number of saved department visits is achieved by:
> - Original order:
>   * Produce (Blueberries) → Dairy (Milk) → Pantry (Coffee & Flour) → Dairy (Cheese) → Produce (Carrots)
>   * Total visits: 5 (every time you switch to a new department in sequence, count as a new visit)
> - Grouped by department:
>   * Produce (Blueberries & Carrots) → Pantry (Coffee & Flour) → Dairy (Milk & Cheese)
>   * Total visits: 3
> - Saved department visits: 5 - 3 = 2

## 推荐算法

**用连续部门段数减去不同部门数**

按清单走时，连续几件商品来自同一部门只算一次访问，离开再回来才算新的一次。允许分组后，每个出现过的部门恰好去一次。两种计数之差就是节省的访问次数。

目录含 p 种商品，购物清单长 n。按名称查表为平均常数时间计，总时间 O(p + n)，索引和部门集合共占空间 O(p)。

## 伪代码

```text
把商品目录整理成「商品名 → 部门」索引
原访问数设为 0，当前部门为空，准备空部门集合
按购物清单原顺序找到每件商品所在的部门
    第一件商品或部门改变时，原访问数加 1，并更新当前部门
    把部门加入集合，重复出现的部门不重复计数
返回原访问数减去集合大小
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int shopping(String[][] products, String[] list) {
        // Map product names to their departments
        Map<String, String> prodToDept = new HashMap<>();
        for (String[] product : products) {
            prodToDept.put(product[0], product[1]);
        }

        // Count department visits in original order and collect unique departments
        int origVisits = 0;
        String currDept = null;
        Set<String> uniqueDept = new HashSet<>();

        for (String item : list) {
            String dept = prodToDept.get(item);

            // Count transitions
            if (currDept == null || !dept.equals(currDept)) {
                origVisits++;
                currDept = dept;
            }

            // Collect unique departments
            uniqueDept.add(dept);
        }

        return origVisits - uniqueDept.size();
    }
}
```

## Signature

```java
public int shopping(String[][] products, String[] list)
```

## Test cases

**Case 1**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Blueberries", "Milk", "Coffee", "Flour", "Cheese", "Carrots"]
Expected: 2
```

**Case 2**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Blueberries", "Carrots", "Coffee", "Milk", "Flour", "Cheese"]
Expected: 2
```

**Case 3**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Blueberries", "Carrots", "Romaine Lettuce", "Iceberg Lettuce"]
Expected: 0
```

**Case 4**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Milk", "Flour", "Chocolate Milk", "Pasta Sauce"]
Expected: 2
```

**Case 5**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Cheese", "Potatoes", "Blueberries", "Canned Tuna"]
Expected: 0
```

**Case 6**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Milk"]
Expected: 0
```

**Case 7**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Milk", "Cheese", "Coffee", "Flour", "Pasta", "Carrots", "Potatoes", "Blueberries"]
Expected: 0
```

**Case 8**

```
Input:    products = [["Cheese", "Dairy"], ["Carrots", "Produce"], ["Potatoes", "Produce"], ["Canned Tuna", "Pantry"], ["Romaine Lettuce", "Produce"], ["Chocolate Milk", "Dairy"], ["Flour", "Pantry"], ["Iceberg Lettuce", "Produce"], ["Coffee", "Pantry"], ["Pasta", "Pantry"], ["Milk", "Dairy"], ["Blueberries", "Produce"], ["Pasta Sauce", "Pantry"]]
Input:    list = ["Milk", "Coffee", "Carrots", "Cheese", "Flour", "Potatoes"]
Expected: 3
```
