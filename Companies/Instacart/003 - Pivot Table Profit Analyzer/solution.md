# Pivot Table Profit Analyzer

| Field | Value |
| --- | --- |
| Company | Instacart |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/instacart/coding-questions/6883f1ca60cda5e061502873/practice?questionId=6883f1d260cda5e061502874 |

## Problem

A retail analytics platform stores order records in a data warehouse, with each record represented as a list of strings. The first row contains column headers, while all subsequent rows are order records with each value as a string. Every record includes at least these columns: `order_id`, `cost`, `sell_price`, `product`, and `date` (formatted as `"YYYY-MM-DD"`). Additional columns (e.g., `state`) may also be present.

Your task is to simulate the creation of a [pivot table](https://en.wikipedia.org/wiki/Pivot_table) that computes the **net profit** (`sell_price` minus `cost`) for each unique value in a specified column (`pivotColumn`), using only orders **on or after** a given start date (`startDate`). The `pivotColumn` can be `"state"`, `"product"`, or any other column.

Implement the `DataWarehouse` class:

* `DataWarehouse(List<List<String>> data)`
  Initializes the data warehouse with the provided dataset. The first row is the header and the rest are data rows.

* `String getMostProfitable(String pivotColumn, String startDate)`
  Considers only records where `date` is **on or after** `startDate`. Finds the value in the pivot column with the **highest** total net profit.
  - In case of a tie, returns the **lexicographically smallest** value.
  - If no records match, returns `""`.

**Constraints:**

* The table `data` contains at least one row (the header).
* Each row has the same length as the header.
* All values are non-null strings.
* Dates are in `"YYYY-MM-DD"` format.
* 1 ≤ `data.size()` ≤ `$$10^5$$`
* 1 ≤ `data[0].size()` ≤ 20

> **Example:**
>
> **Input:**
> \["DataWarehouse", "getMostProfitable", "getMostProfitable", "getMostProfitable"]
>
> [[["order_id", "cost", "sell_price", "product", "date", "state"], ["23", "12", "18", "cheese", "2023-12-04", "CA"], ["24", "5", "12", "melon", "2023-12-04", "OR"], ["25", "25", "31", "cheese", "2023-12-05", "OR"], ["26", "4", "12", "bread", "2023-12-05", "CA"], ["25", "10", "14", "cheese", "2023-12-06", "CA"], ["26", "5", "6", "bread", "2023-12-06", "OR"]], ["state", "2023-12-05"], ["product", "2023-12-05"], ["product", "2025-12-05"], ["color", "2023-12-01"]]
>
>
> **Output:**
> \[null, "CA", "cheese", ""]
>
> **Explanation:**
> | order_id | cost | sell_price | product | date       | state |
> |----------|------|------------|---------|------------|-------|
> | 23       | 12   | 18         | cheese  | 2023-12-04 | CA    |
> | 24       | 5    | 12         | melon   | 2023-12-04 | OR    |
> | 25       | 25   | 31         | cheese  | 2023-12-05 | OR    |
> | 26       | 4    | 12         | bread   | 2023-12-05 | CA    |
> | 25       | 10   | 14         | cheese  | 2023-12-06 | CA    |
> | 26       | 5    | 6          | bread   | 2023-12-06 | OR    |
>
> - `DataWarehouse warehouse = new DataWarehouse(data);`
> - `warehouse.getMostProfitable("state", "2023-12-05");` // Returns "CA". For all records on or after "2023-12-05", the net profit for "CA" is (12 - 4) + (14 - 10) = 8 + 4 = 12, for "OR" is  (31 - 25) + (6 - 5) = 6 + 1 = 7.
> - `warehouse.getMostProfitable("product", "2023-12-05");` // Returns "cheese". Net profit for "cheese" is 10, "bread" is 9, and "melon" is 0.
> - `warehouse.getMostProfitable("product", "2025-12-05");` // Returns "", as no dates qualify.
> - `warehouse.getMostProfitable("color", "2023-12-01");` // Returns "", as no column qualify.

## 推荐算法

**先按起始日期过滤，再按指定列汇总净利润**

同一商品或地区可能同时有盈利单和亏损单，不能用单笔最高利润选组。先把合格订单的售价减成本累加到各组，再比较完整总额。即使各组都亏损，也要选亏得最少的，平局按字典序取最小值。

有 n 条订单、c 列，符合日期的分组数为 g。按字段长度和金额位数有界计，初始化时间与额外空间 O(1)，单次查询平均时间 O(c + n)，额外空间 O(g)。

## 伪代码

```text
初始化时保存带表头的数据表
查询时从表头找分组列、日期列、成本列和售价列，分组列不存在就返回空串
    跳过表头和日期早于 startDate 的行，起始日当天保留
    用精确十进制数算售价减成本，按分组列的值累计净利润
    从尚无候选者开始，逐组比较总额
        总额更大时更新答案，总额相同时选字典序更小的组名
    返回获胜组名，没有合格行就返回空串
```

## Solution

```java
import java.math.BigDecimal;
import java.util.*;

class DataWarehouse {
    private final List<List<String>> data;

    public DataWarehouse(List<List<String>> data) {
        this.data = data;
    }

    public String getMostProfitable(String column, String startDate) {
        List<String> header = data.get(0);
        int pivot = header.indexOf(column);
        if (pivot < 0) return "";
        int cost = header.indexOf("cost");
        int price = header.indexOf("sell_price");
        int date = header.indexOf("date");
        Map<String, BigDecimal> profits = new HashMap<>();
        for (int i = 1; i < data.size(); i++) {
            List<String> row = data.get(i);
            if (row.get(date).compareTo(startDate) < 0) continue;
            BigDecimal profit = new BigDecimal(row.get(price)).subtract(new BigDecimal(row.get(cost)));
            profits.merge(row.get(pivot), profit, BigDecimal::add);
        }
        String best = "";
        BigDecimal max = null;
        for (var group : profits.entrySet()) {
            int comparison = max == null ? 1 : group.getValue().compareTo(max);
            if (comparison > 0 || (comparison == 0 && group.getKey().compareTo(best) < 0)) {
                best = group.getKey();
                max = group.getValue();
            }
        }
        return best;
    }
}
```

## Signature

```java
public String getMostProfitable(String column, String startDate)
```

## Test cases

**Case 1**

```
# DataWarehouse
Input:    arg0 = [["order_id", "cost", "sell_price", "product", "date", "state"], ["23", "12", "18", "cheese", "2023-12-04", "CA"], ["24", "5", "12", "melon", "2023-12-04", "OR"], ["25", "25", "31", "cheese", "2023-12-05", "OR"], ["26", "4", "12", "bread", "2023-12-05", "CA"], ["25", "10", "14", "cheese", "2023-12-06", "CA"], ["26", "5", "6", "bread", "2023-12-06", "OR"]]
Expected: null
# getMostProfitable
Input:    column = "state"
Input:    startDate = "2023-12-05"
Expected: "CA"
# getMostProfitable
Input:    column = "product"
Input:    startDate = "2023-12-05"
Expected: "cheese"
# getMostProfitable
Input:    column = "product"
Input:    startDate = "2025-12-05"
Expected: ""
# getMostProfitable
Input:    column = "color"
Input:    startDate = "2023-12-01"
Expected: ""
```

**Case 2**

```
# DataWarehouse
Input:    arg0 = [["order_id", "cost", "sell_price", "product", "date", "state"], ["100", "20", "15", "apple", "2024-01-01", "NY"], ["101", "10", "8", "banana", "2024-01-01", "CA"], ["102", "30", "25", "cherry", "2024-01-02", "NY"], ["103", "15", "20", "banana", "2024-01-02", "TX"], ["104", "8", "10", "apple", "2024-01-03", "CA"], ["105", "12", "15", "cherry", "2024-01-03", "TX"]]
Expected: null
# getMostProfitable
Input:    column = "product"
Input:    startDate = "2024-01-01"
Expected: "banana"
# getMostProfitable
Input:    column = "state"
Input:    startDate = "2024-01-02"
Expected: "TX"
# getMostProfitable
Input:    column = "product"
Input:    startDate = "2024-01-04"
Expected: ""
```

**Case 3**

```
# DataWarehouse
Input:    arg0 = [["order_id", "cost", "sell_price", "product", "date", "category"], ["200", "10", "20", "laptop", "2024-06-01", "electronics"], ["201", "5", "15", "mouse", "2024-06-01", "accessories"], ["202", "15", "25", "keyboard", "2024-06-02", "accessories"], ["203", "20", "30", "monitor", "2024-06-02", "electronics"], ["204", "8", "12", "cable", "2024-06-03", "accessories"], ["205", "25", "29", "tablet", "2024-06-03", "electronics"]]
Expected: null
# getMostProfitable
Input:    column = "product"
Input:    startDate = "2024-06-01"
Expected: "keyboard"
# getMostProfitable
Input:    column = "category"
Input:    startDate = "2024-06-01"
Expected: "accessories"
# getMostProfitable
Input:    column = "category"
Input:    startDate = "2024-06-03"
Expected: "accessories"
```
