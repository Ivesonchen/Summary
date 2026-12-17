# Fractional Inventory

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67d739167e869a20cd523ea8/practice?questionId=67d793931989183df53824a0 |

## Problem

You have a list of orders and an initial inventory of stock fractions, both sorted by stock symbol. Each order is given as a list in the format `[<symbol>, <order_type>, <quantity>, <unit_price>]` where:

- `symbol` is the stock symbol like "AAPL".
- `order_type"` is an order type, with `"B"` for buy and `"S"` for sell.
- `quantity` can be either a number representing a fraction of a share or a dollar amount prefixed with `"$"`.
- `unit_price` is the current stock price in hundredths.

The inventory is a list where each item consists of a stock symbol and the corresponding fraction of a share (expressed in hundredths).

> *Note:* The final two digits of all numbers represent the decimal part. For example, an order `["AAPL", "B", "42", "100"]` indicates a buy order for 0.42 shares of "AAPL", where "AAPL" is priced at $1.00 per share. Similarly, `["AAPL", "B", "$50", "100"]` means to purchase shares worth $0.50, which equates to buying 0.50 shares at $1.00 per share. An inventory entry like `["AAPL", "50"]` means you start with 0.50 shares of "AAPL".

Each stock’s inventory is strictly a fractional share. If, after processing orders, the share count exceeds 1, only the fractional part is kept (the whole number portion is removed). The task is to process each order sequentially and then return the updated fractional inventory, sorted by symbol. The rules for processing orders are as follows:

- **Buy orders:**
  If the current inventory holds enough fractional shares to cover the buy order, simply subtract the order amount from the inventory. If not, determine the shortfall and purchase enough whole shares to cover it. After the purchase, subtract the order amount and keep any leftover as the new fractional inventory.

- **Sell orders:**
  Add the sold fraction to the inventory, then adjust the total by removing any whole shares, keeping only the fractional part to ensure the inventory remains less than one whole share.

**Example 1:**
> **Input:** orders = [["AAPL", "B", "42", "100"], ["GOOG", "S", "$80", "160"]], inventory = [["AAPL", "99"], ["GOOG", "60"]]
> **Output:** [["AAPL", "57"], ["GOOG", "10"]]
> **Explanation:**
> - For the "AAPL" order:
>   - It is a buy order with a quantity of 42, which represents 0.42 shares (since values are in hundredths).
>   - The initial inventory for AAPL is 99 (i.e., 0.99 shares).
>   - Since 0.99 shares are sufficient to cover the 0.42 shares order, we subtract 42 from 99, resulting in 57 (i.e., 0.57 shares remaining).
> - For the "GOOG" order:
>   - It is a sell order worth $80. For dollar-based orders, convert the dollar amount to shares using the current price:  $0.80 / $1.60 = 0.5 shares
>   - The initial inventory for GOOG is 60 (i.e., 0.6 shares).
>   - For a sell order, we add the calculated order shares to the inventory: 60 + 50 = 110.
>   - Finally, we “flatten” the inventory by taking the modulo 100, which leads to 10 in the end.

**Example 2:**
> **Input:** orders = [["AAPL","B","$42","100"]], inventory = [["AAPL","50"]]
> **Output:** [["AAPL","8"]]

**Example 3:**
> **Input:** orders = [["AAPL","S","75","100"]], inventory = [["AAPL","60"]]
> **Output:** [["AAPL","35"]]

## 推荐算法

**把股数统一成百分之一股，用非负余数结算库存**

买入时补进整股，卖出后移走整股，都只会改变 100 的整数倍。只保留 0 到 99 的余数就等价于实际补足或移除整股。金额单先按单价换算，沿用原实现的约定，不足百分之一股的部分向下取整。

设初始库存有 n 行、订单有 m 笔、涉及 k 种股票。按定长代码和数字计，平均时间 O(n + m + k log k)，空间 O(k)。任意精度换算的开销还取决于数字位数。

## 伪代码

```text
按股票代码记录初始库存，单位为百分之一股
按顺序读订单，新代码的库存从 0 开始
    若数量以 $ 开头，取其后表示美分的整数，乘 100 再整除每股美分价
    否则数量本身就是百分之一股的个数
    买单从库存中减去换算量，卖单加上换算量
    取结果除以 100 的非负余数作为新库存，例如 −1 变为 99
按代码字典序返回 [代码，库存数字字符串]，零库存也保留
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class Solution {
    private static final BigInteger UNIT = BigInteger.valueOf(100);

    public List<List<String>> fractionInvent(List<List<String>> orders, List<List<String>> inventory) {
        Map<String, BigInteger> balances = new HashMap<>();
        for (List<String> item : inventory) {
            balances.put(item.get(0), new BigInteger(item.get(1)));
        }
        for (List<String> order : orders) {
            String symbol = order.get(0);
            String quantity = order.get(2);
            BigInteger shares;
            if (quantity.startsWith("$")) {
                BigInteger cents = new BigInteger(quantity.substring(1));
                shares = cents.multiply(UNIT).divide(new BigInteger(order.get(3)));
            } else {
                shares = new BigInteger(quantity);
            }
            BigInteger current = balances.getOrDefault(symbol, BigInteger.ZERO);
            BigInteger delta = order.get(1).equals("B") ? shares.negate() : shares;
            balances.put(symbol, current.add(delta).mod(UNIT));
        }
        List<String> symbols = new ArrayList<>(balances.keySet());
        Collections.sort(symbols);
        List<List<String>> result = new ArrayList<>();
        for (String symbol : symbols) {
            result.add(List.of(symbol, balances.get(symbol).toString()));
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> fractionInvent(List<List<String>> orders, List<List<String>> inventory)
```

## Test cases

**Case 1**

```
Input:    orders = [["AAPL", "B", "42", "100"], ["GOOG", "S", "$80", "160"]]
Input:    inventory = [["AAPL", "99"], ["GOOG", "60"]]
Expected: [["AAPL", "57"], ["GOOG", "10"]]
```

**Case 2**

```
Input:    orders = [["AAPL", "B", "$42", "100"]]
Input:    inventory = [["AAPL", "50"]]
Expected: [["AAPL", "8"]]
```

**Case 3**

```
Input:    orders = [["AAPL", "S", "75", "100"]]
Input:    inventory = [["AAPL", "60"]]
Expected: [["AAPL", "35"]]
```

**Case 4**

```
Input:    orders = [["AAPL", "B", "120", "100"], ["AAPL", "B", "$50", "100"], ["AAPL", "S", "30", "100"], ["GOOG", "S", "$90", "180"], ["GOOG", "B", "45", "180"]]
Input:    inventory = [["AAPL", "20"], ["GOOG", "95"]]
Expected: [["AAPL", "80"], ["GOOG", "0"]]
```
