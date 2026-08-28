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
