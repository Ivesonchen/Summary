# Product Price Query System

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68f68771a269f53ea0eff91c/practice?questionId=68f68778a269f53ea0eff91d |

## Problem

*(This question is a variation of the LeetCode question [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A retailer maintains a daily log of a product's price history. Each entry in the log is a string of the format `"<item_name>, <date>, <price>"`, where:

* `item_name` is a string (can include spaces) representing the product.
* `date` is a **unique** ISO-format `"yyyy-mm-dd"`.
* `price` is an integer number of cents.

You are to implement a price management class that supports fast price lookup and calculation of price change over time.

Implement the `ProductPriceManager` class:

* `ProductPriceManager(List<String> records)`
  Initializes the manager with the given price records.

* `int getPrice(String date)`
  Returns the price on the given `date`. If the price is not available for `date`, returns `-1`.

* `String getPercentageChange(String date1, String date2)`
  Returns the **percentage change** in price between `date1` and `date2`, computed as
  `$$((p_2 - p_1) / p_1) × 100$$`, where `$$p_1$$` is the price on `date1` and `$$p_2$$` is the price on `date2`.
    The result is rounded to **two decimal places** and returned as a string with a trailing `"%"`.
    - If either date does not exist, or if the price on `date1` is zero, returns an empty string.

**Constraints:**

* 1 ≤ `records.length` ≤ 10<sup>4</sup>
* Each date appears **at most once** in the records.
* All prices are integers with 1 ≤ `price` ≤ 10<sup>9</sup>
* All queries use a valid `yyyy-mm-dd` date string.

**Example:**
> **Input:**
> ["ProductPriceManager", "getPrice", "getPrice", "getPercentageChange", "getPercentageChange", "getPercentageChange"]
> [[["Item 1, 2010-01-01, 2200",
&nbsp;&nbsp;&nbsp;"Item 1, 2010-01-02, 2100",
 &nbsp;&nbsp;&nbsp;"Item 1, 2010-01-03, 2400",
&nbsp;&nbsp;&nbsp;"Item 1, 2010-01-04, 2600",
&nbsp;&nbsp;&nbsp;"Item 1, 2010-01-05, 2700",
&nbsp;&nbsp;&nbsp;"Item 1, 2010-01-06, 2900",
&nbsp;&nbsp;&nbsp;"Item 1, 2010-01-07, 2000",
&nbsp;&nbsp;&nbsp;"Item 1, 2010-01-08, 3200"]],
&emsp;["2010-01-02"], ["2010-01-09"], ["2010-01-01", "2010-01-03"], ["2010-01-06", "2010-01-07"], ["2010-01-01", "2010-01-09"]]
>
> **Output:**
> [null, 2100, -1, "9.09%", "-31.03%", ""]
>
> **Explanation:**
> - `ProductPriceManager manager = new ProductPriceManager(records);`
> - `manager.getPrice("2010-01-09");` // Returns -1.
> - `manager.getPercentageChange("2010-01-01", "2010-01-03");` // Returns "9.09%", both dates exist and price increased.
> - `manager.getPercentageChange("2010-01-06", "2010-01-07");` // Returns "-31.03%", both dates exist and price decreased.
> - `manager.getPercentageChange("2010-01-01", "2010-01-09");` // Returns "".

## 推荐算法

**按日期索引整数分，直接对百分比的分数做十进制舍入**

每个日期至多一条记录，查指定日期不用扫描价格历史。涨跌幅以第一个日期的价格为基数，把价差乘 100 后再除以基数，只在最后一步四舍五入。这样大幅上涨时也不会因转成单精度而丢失有效数字。

设有 n 条记录，输入总长 L。建表平均时间 O(L)，表占 O(n) 空间。日期格式和价格范围固定，查询价格及涨跌幅的平均时间和额外空间均为 O(1)。

## 伪代码

```text
按逗号拆出每条记录的日期和以分计的价格，存入日期索引
查询价格时返回对应整数分，没有记录则返回 −1
查询涨跌幅时，按传入顺序取价格 p₁ 和 p₂
    若任一日期缺失或 p₁ 为 0，返回空串
    用十进制数算 (p₂ − p₁) × 100 除以 p₁，直接四舍五入到小数点后两位
    保留末尾的零并追加 %，返回字符串
```

## Solution

```java
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class ProductPriceManager {
    private final Map<String, Integer> priceByDate = new HashMap<>();

    public ProductPriceManager(List<String> records) {
        for (String record : records) {
            String[] parts = record.split(",");
            priceByDate.put(parts[1].trim(), Integer.parseInt(parts[2].trim()));
        }
    }

    public int getPrice(String date) {
        return priceByDate.getOrDefault(date, -1);
    }

    public String getPercentageChange(String date1, String date2) {
        int first = getPrice(date1);
        int second = getPrice(date2);
        if (first <= 0 || second < 0) {
            return "";
        }
        BigDecimal numerator = BigDecimal.valueOf((second - (long) first) * 100);
        BigDecimal percent = numerator.divide(BigDecimal.valueOf(first), 2, RoundingMode.HALF_UP);
        return percent.toPlainString() + "%";
    }
}
```

## Signature

```java
public int getPrice(String date)
public String getPercentageChange(String date1, String date2)
```

## Test cases

**Case 1**

```
# ProductPriceManager
Input:    arg0 = ["Item 1, 2010-01-01, 2200", "Item 1, 2010-01-02, 2100", "Item 1, 2010-01-03, 2400", "Item 1, 2010-01-04, 2600", "Item 1, 2010-01-05, 2700", "Item 1, 2010-01-06, 2900", "Item 1, 2010-01-07, 2000", "Item 1, 2010-01-08, 3200"]
Expected: null
# getPrice
Input:    date = "2010-01-02"
Expected: 2100
# getPrice
Input:    date = "2010-01-09"
Expected: -1
# getPercentageChange
Input:    date1 = "2010-01-01"
Input:    date2 = "2010-01-03"
Expected: "9.09%"
# getPercentageChange
Input:    date1 = "2010-01-06"
Input:    date2 = "2010-01-07"
Expected: "-31.03%"
# getPercentageChange
Input:    date1 = "2010-01-01"
Input:    date2 = "2010-01-09"
Expected: ""
```

**Case 2**

```
# ProductPriceManager
Input:    arg0 = ["Product, 2023-01-01, 127", "Product, 2023-01-02, 490", "Product, 2023-01-03, 490"]
Expected: null
# getPrice
Input:    date = "2023-01-01"
Expected: 127
# getPrice
Input:    date = "2023-01-02"
Expected: 490
# getPercentageChange
Input:    date1 = "2023-01-01"
Input:    date2 = "2023-01-02"
Expected: "285.83%"
# getPercentageChange
Input:    date1 = "2023-01-02"
Input:    date2 = "2023-01-03"
Expected: "0.00%"
```

**Case 3**

```
# ProductPriceManager
Input:    arg0 = ["Product, 2023-01-01, 0", "Product, 2023-01-02, 100", "Product, 2023-01-03, 200"]
Expected: null
# getPrice
Input:    date = "2023-01-01"
Expected: 0
# getPercentageChange
Input:    date1 = "2023-01-01"
Input:    date2 = "2023-01-02"
Expected: ""
# getPercentageChange
Input:    date1 = "2023-01-02"
Input:    date2 = "2023-01-03"
Expected: "100.00%"
# getPercentageChange
Input:    date1 = "2023-01-01"
Input:    date2 = "2023-01-03"
Expected: ""
```

**Case 4**

```
# ProductPriceManager
Input:    arg0 = ["Single Item, 2021-06-15, 5000"]
Expected: null
# getPrice
Input:    date = "2021-06-15"
Expected: 5000
# getPrice
Input:    date = "2021-06-16"
Expected: -1
# getPercentageChange
Input:    date1 = "2021-06-15"
Input:    date2 = "2021-06-15"
Expected: "0.00%"
# getPercentageChange
Input:    date1 = "2021-06-15"
Input:    date2 = "2021-06-16"
Expected: ""
```

**Case 5**

```
# ProductPriceManager
Input:    arg0 = ["Expensive Item, 2024-01-01, 1000000000", "Expensive Item, 2024-01-02, 999999999", "Expensive Item, 2024-01-03, 500000000"]
Expected: null
# getPrice
Input:    date = "2024-01-01"
Expected: 1000000000
# getPercentageChange
Input:    date1 = "2024-01-01"
Input:    date2 = "2024-01-02"
Expected: "0.00%"
# getPercentageChange
Input:    date1 = "2024-01-01"
Input:    date2 = "2024-01-03"
Expected: "-50.00%"
# getPercentageChange
Input:    date1 = "2024-01-03"
Input:    date2 = "2024-01-01"
Expected: "100.00%"
```
