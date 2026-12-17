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

## 推荐算法

**分别扫描菜单和餐厅，找两个独立的最小值**

最低价和最短送达时间可以来自不同餐厅，不必先按餐厅编号合并数据。速度为 1，直线距离就等于送达时间。每看完一行，只需记住到目前为止的最小值。

设菜单有 m 项、餐厅有 n 家。保存输入引用的时间 O(1)，查询最低价用时 O(m)，查询最快送达时间用时 O(n)，额外空间均为 O(1)。

## 伪代码

```text
保存用户坐标、餐厅列表和菜单列表
查询最低价时，把最低价设为最大整数
    逐项读出菜单第三列的整数价格，保留较小值
    返回最低价
查询最快送达时间时，读出用户坐标，把最短时间设为最大浮点值
    对每家餐厅计算横纵坐标差 dx、dy，用 √(dx² + dy²) 更新最短时间
    返回最短时间
```

## Solution

```java
import java.util.*;
import java.math.*;

class FoodDeliverySystem {
    private List<String> userLocation;
    private List<List<String>> restaurantData;
    private List<List<String>> menuData;

    public FoodDeliverySystem(List<String> userLocation, List<List<String>> restaurantData,
            List<List<String>> menuData) {
        this.userLocation = userLocation;
        this.restaurantData = restaurantData;
        this.menuData = menuData;
    }

    public int getLowestPrice() {
        int lowestPrice = Integer.MAX_VALUE;

        // Find the minimum price across all menu items
        for (List<String> item : menuData) {
            int price = Integer.parseInt(item.get(2));
            lowestPrice = Math.min(lowestPrice, price);
        }

        return lowestPrice;
    }

    public double getLowestDeliveryTime() {
        double userX = Double.parseDouble(userLocation.get(0));
        double userY = Double.parseDouble(userLocation.get(1));

        double fastestDeliveryTime = Double.MAX_VALUE;

        // Go through each restaurant and find the minimum distance
        for (List<String> restaurant : restaurantData) {
            double restX = Double.parseDouble(restaurant.get(1));
            double restY = Double.parseDouble(restaurant.get(2));

            // Calculate Euclidean distance (delivery time since speed = 1)
            double deliveryTime = Math.sqrt(Math.pow(restX - userX, 2) + Math.pow(restY - userY, 2));
            fastestDeliveryTime = Math.min(fastestDeliveryTime, deliveryTime);
        }

        return fastestDeliveryTime;
    }
}
```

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
