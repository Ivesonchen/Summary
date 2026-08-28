# Food Delivery System

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/68799a05ef2889afac734161/practice?questionId=68799c22ef2889afac734164 |

## Problem

Design a food delivery system that, given the user's coordinates, a list of restaurants with their locations, and a menu of items with prices, returns the lowest available price and the fastest possible delivery time. Assuming the delivery occurs at a **constant speed** of 1 per unit time.

Implement the `FoodDeliverySystem` class:

* `FoodDeliverySystem(List<String> userLocation, List<List<String>> restaurantData, List<List<String>> menuData)`

  * `userLocation`: `["x","y"]` strings for the user's coordinates.
  * `restaurantData`: each entry `["restaurantID","x","y"]` for a restaurant's location.
  * `menuData`: each entry `["restaurantID","itemName","price"]` for a menu item's price.

* `int getLowestPrice()`
  Returns the **minimum** price across all menu items.

* `double getLowestDeliveryTime()`
  Computes the [Euclidean distance](https://en.wikipedia.org/wiki/Euclidean_distance) from the user to each restaurant and returns the **minimum** distance as the fastest delivery time. Since the result is a floating-point number, any answer within an absolute error of `$$10^{-5}$$` will be accepted as correct.

**Example 1:**

> **Input:**
> \["FoodDeliverySystem", "getLowestPrice", "getLowestDeliveryTime"]
> \[\[\["2.0","3.0"], \[\["1","5.0","7.0"],\["2","1.5","9.5"],\["3","25.0","8.0"]], \[\["1","burger","8"],\["1","pizza","10"],\["2","sushi","15"],\["3","noodles","9"]]], \[], \[]]
> **Output:**
> \[null, 8, 5.0]
> **Explanation:**
>
> * `FoodDeliverySystem system = new FoodDeliverySystem(userLocation, restaurantData, menuData);`
> * `system.getLowestPrice();` // Returns 8. 
> * `system.getLowestDeliveryTime();` // Returns 5.0. Since the delivery speed is constant at 1, the nearest restaurant is Restaurant 1, located at ("5.0", "7.0").

## Signature

```java
public int getLowestPrice()
public double getLowestDeliveryTime()
```

## Test cases

**Case 1**

```
# FoodDeliverySystem
Input:    arg0 = ["2.0", "3.0"]
Input:    arg1 = [["1", "5.0", "7.0"], ["2", "1.5", "9.5"], ["3", "25.0", "8.0"]]
Input:    arg2 = [["1", "burger", "8"], ["1", "pizza", "10"], ["2", "sushi", "15"], ["3", "noodles", "9"]]
Expected: null
# getLowestPrice
Expected: 8
# getLowestDeliveryTime
Expected: 5
```

**Case 2**

```
# FoodDeliverySystem
Input:    arg0 = ["0.0", "0.0"]
Input:    arg1 = [["1", "3.0", "4.0"], ["2", "6.0", "8.0"], ["3", "1.0", "1.0"]]
Input:    arg2 = [["1", "item1", "20"], ["2", "item2", "20"], ["3", "item3", "25"], ["1", "item4", "30"]]
Expected: null
# getLowestPrice
Expected: 20
# getLowestDeliveryTime
Expected: 1.414213562373095
```

**Case 3**

```
# FoodDeliverySystem
Input:    arg0 = ["1.0", "1.0"]
Input:    arg1 = [["1", "4.0", "5.0"]]
Input:    arg2 = [["1", "appetizer", "5"], ["1", "main_course", "12"], ["1", "dessert", "7"], ["1", "drink", "3"]]
Expected: null
# getLowestPrice
Expected: 3
# getLowestDeliveryTime
Expected: 5
```
