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
