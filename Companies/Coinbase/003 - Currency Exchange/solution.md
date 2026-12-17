# Currency Exchange

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/67895195402dc47b67a14950/practice?questionId=678951e8402dc47b67a14951 |

## Problem

Given a list of currency relationships with exchange values (e.g., BGP → USD: 109.0). Find the best exchange rate from `from` currency to `to` currency with the following assumptions:

- The rates are **bi-directional**. If the rate from A to B is `$$r$$`, the rate from B to A can be calculated as `$$1/r$$`.
- The goal is to find the **maximum** achievable exchange rate, which is the **highest** value obtained by multiplying the rates along a valid exchange path.
- If the conversion is not possible, return `-1`.

Implement the `CurrencyConverter` class:
- `CurrencyConverter(String[] fromArr, String[] toArr, double[] rateArr)` Initialize the `CurrencyConverter` class with currency pairs and exchange rates.
- `getBestRate(String from, String to)` Return the best exchange rate that can be obtained from `from` currency to `to` currency.

**Constraints:**
- 1 ≤ `fromArr.length`, `toArr.length`, `rateArr.length` ≤ 1000
- 0 < `rateArr[i]` ≤ 10<sup>3</sup>
- All currency names consist of English letters and have a length between 1 and 10

**Example 1:**
> **Input:**
> ["CurrencyConverter", "getBestRate", "getBestRate", "getBestRate", "getBestRate"]
>
> [[["GBP", "USD", "USD", "USD", "CNY"], ["JPY", "JPY", "GBP", "CAD", "EUR"], [155.0, 112.0, 0.9, 1.3, 0.14]], ["USD", "JPY"], ["JPY", "BGP"], ["XYZ", "GBP"], ["CNY", "CAD"]]
>
>**Output:**
> [null, 139.5, 0.00803, -1.0, -1.0]
>
**Explanation:**
- `CurrencyConverter currencyConverter = new CurrencyConverter(fromArr, toArr, rateArr);`
- `currencyConverter.getBestRate("USD", "JPY");` // Return `139.5`, the best exchange path is an indirect path USD → BGP → JPY = (1/0.9) * 155 = 139.5, better than the direct paths like USD → JPY = 112.0
- `currencyConverter.getBestRate("JPY", "BGP");` // Return `0.00803`, the best exchange path is JPY→ USD → BGP.
- `currencyConverter.getBestRate("XYZ", "BGP");` // Returns `-1.0`, because "XYZ" doesn't exist in the currency array.
- `currencyConverter.getBestRate("CNY", "CAD");` // returns `-1.0`, because no exchange path exists from "CNY" to "CAD".

## 推荐算法

**用深度优先搜索枚举不重复经过同一币种的兑换路径**

间接兑换的乘积可能比直接报价高。按示例把有效路径限定为不重复币种，否则绕增益环就没有有限最大值。只标记当前路径，回溯时解除标记，其他路径仍能经过同一币种。例中的 BGP 按测试数据读作 GBP，美元换日元的乘积是 0.9 × 155。

设有 V 种货币、E 条报价。建图时间与空间均为 O(V + E)。一次查询实际搜索 P 个路径前缀，最大出度为 D，平均哈希开销下时间 O(P × (D + 1))，稠密图中 P 可达阶乘级，额外空间 O(V)。

## 伪代码

```text
每条报价 A 到 B 为 r，就记录 A 到 B 的 r 和 B 到 A 的 1/r
任一币种未知，返回 -1；否则从起点以乘积 1 开始搜索
搜索当前币种时，若已到目标，返回当前乘积
    把当前币种加入路径，最好结果先设为 -1
    对每条通往路径外币种的边
        用当前乘积乘上这条边的汇率继续搜索，保留较大结果
    从路径移除当前币种，返回最好结果；无路可走时仍为 -1
```

## Solution

```java
import java.util.*;

class Pair {
    String to;
    double rate;

    public Pair(String to, double rate) {
        this.to = to;
        this.rate = rate;
    }
}

class CurrencyConverter {
    private Map<String, List<Pair>> map;

    public CurrencyConverter(String[] fromArr, String[] toArr, double[] rateArr) {
        map = new HashMap<>();
        for (int i = 0; i < fromArr.length; i++) {
            String fromCurrency = fromArr[i];
            String toCurrency = toArr[i];
            double rate = rateArr[i];

            map.putIfAbsent(fromCurrency, new ArrayList<>());
            map.putIfAbsent(toCurrency, new ArrayList<>());

            map.get(fromCurrency).add(new Pair(toCurrency, rate));
            map.get(toCurrency).add(new Pair(fromCurrency, 1 / rate));
        }
    }

    public double getBestRate(String from, String to) {
        if (!map.containsKey(from) || !map.containsKey(to)) {
            return -1; // If either currency is not present
        }

        Set<String> visited = new HashSet<>();
        return dfs(from, to, 1, visited);
    }

    private double dfs(String current, String target, double rate, Set<String> visited) {
        if (current.equals(target)) {
            return rate;
        }

        visited.add(current);
        double maxRate = -1;

        if (map.containsKey(current)) {
            for (Pair pair : map.get(current)) {
                if(visited.contains(pair.to)) {
                    continue;
                }

                double result = dfs(pair.to, target, rate * pair.rate, visited);
                maxRate = Math.max(maxRate, result);
            }
        }

        visited.remove(current);
        return maxRate;
    }
}
```

## Signature

```java
public double getBestRate(String from, String to)
```

## Test cases

**Case 1**

```
# CurrencyConverter
Input:    arg0 = ["GBP", "USD", "USD", "USD", "CNY"]
Input:    arg1 = ["JPY", "JPY", "GBP", "CAD", "EUR"]
Input:    arg2 = [155, 112, 0.9, 1.3, 0.14]
Expected: null
# getBestRate
Input:    from = "USD"
Input:    to = "JPY"
Expected: 139.5
# getBestRate
Input:    from = "JPY"
Input:    to = "GBP"
Expected: 0.00803
# getBestRate
Input:    from = "XYZ"
Input:    to = "GBP"
Expected: -1
# getBestRate
Input:    from = "CNY"
Input:    to = "CAD"
Expected: -1
```

**Case 2**

```
# CurrencyConverter
Input:    arg0 = ["USD", "CAD", "GBP", "EUR", "AUD"]
Input:    arg1 = ["CAD", "GBP", "EUR", "AUD", "USD"]
Input:    arg2 = [1.3, 0.8, 1.1, 1.5, 0.75]
Expected: null
# getBestRate
Input:    from = "USD"
Input:    to = "EUR"
Expected: 1.144
# getBestRate
Input:    from = "EUR"
Input:    to = "USD"
Expected: 1.125
# getBestRate
Input:    from = "CAD"
Input:    to = "AUD"
Expected: 1.32
# getBestRate
Input:    from = "USD"
Input:    to = "USD"
Expected: 1
```

**Case 3**

```
# CurrencyConverter
Input:    arg0 = ["BTC", "ETH", "BTC", "LTC"]
Input:    arg1 = ["ETH", "XRP", "LTC", "ETH"]
Input:    arg2 = [15, 0.05, 190, 0.2]
Expected: null
# getBestRate
Input:    from = "XRP"
Input:    to = "LTC"
Expected: 253.33333
# getBestRate
Input:    from = "BTC"
Input:    to = "ETH"
Expected: 38
# getBestRate
Input:    from = "ETH"
Input:    to = "XRP"
Expected: 0.05
```
