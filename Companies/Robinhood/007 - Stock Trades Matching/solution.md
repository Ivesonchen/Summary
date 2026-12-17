# Stock Trades Matching

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | HARD |
| Topics | HASH_TABLE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67eb346a4c9bb801bfd0ef7c/practice?questionId=67eb34914c9bb801bfd0ef7d |

## Problem

You are given two lists of trade strings called `house` trades and `street` trades. Each trade is represented as a comma-separated string with four fields:
- **Symbol:** A 4-letter string (left-padded by spaces if necessary).
- **Side:** Either `"B"` (buy) or `"S"` (sell).
- **Quantity:** A 4-digit number (left-padded by zeros).
- **ID:** A 6-character alphanumeric string.

For example, the string "AAPL,B,0100,ABC123" represents a buy order for 100 shares of "AAPL" with ID "ABC123".

The goal is to match trades exactly between the two lists. An exact match is defined as one house trade and one street trade that have identical values for the symbol, side, quantity, and ID.

After matching, you need to return a sorted list of all the remaining (unmatched) trades alphabetically, considering the starting spaces in the string. If no trades match, all trades from both lists will appear in the output.

**Constraints:**
- Trades may appear multiple times (duplicates are possible).
- Only exact matches will cancel out one occurrence from each list.

**Example 1:**
> **Input:** house = ["AAPL,B,0100,ABC123", "AAPL,B,0100,ABC123", "GOOG,S,0050,CDC333"], street = ["&nbsp;&nbsp;FB,B,0100,GBGGGG", "AAPL,B,0100,ABC123"]
> **Output:** ["&nbsp;&nbsp;FB,B,0100,GBGGGG", "AAPL,B,0100,ABC123", "GOOG,S,0050,CDC333"]
> **Explanation:**
> - The trade "AAPL,B,0100,ABC123" appears twice in the house trades and once in the street trades. An exact match is made for one occurrence, leaving one unmatched "AAPL,B,0100,ABC123".
> - The trades "GOOG,S,0050,CDC333" (from house) and "&nbsp;&nbsp;FB,B,0100,GBGGGG" (from street) do not have any matching counterparts.
> - The final output contains all remaining trades sorted alphabetically.

**Example 2:**
> **Input:** house=["AAPL,B,0100,ABC123", "GOOG,S,0050,CDC333"], street=["&nbsp;&nbsp;FB,B,0100,GBGGGG", "AAPL,B,0100,ABC123"]
> **Output:** ["&nbsp;&nbsp;FB,B,0100,GBGGGG", "GOOG,S,0050,CDC333"]

**Example 3:**
> **Input:** house=["AAPL,S,0010,ZYX444", "AAPL,S,0010,ZYX444", "AAPL,B,0010,ABC123", "GOOG,S,0050,GHG545"], street=["GOOG,S,0050,GHG545", "AAPL,S,0010,ZYX444", "AAPL,B,0010,TTT222"]
> **Output:** ["AAPL,B,0010,ABC123", "AAPL,B,0010,TTT222", "AAPL,S,0010,ZYX444"]

## 推荐算法

**按完整成交记录分别计数，逐种抵消两边的副本**

四个字段都按固定格式给出，直接以原串作键就能检查精确匹配，也不会丢掉代码前的空格。同一条记录在两边出现 a 次和 b 次时，只能抵消 min(a,b) 对，剩余副本必须逐条保留。

设两份清单共 n 条，含 k 种原串，未匹配的有 r 条。记录定长，平均时间 O(n + r log(r+1))，空间 O(k + r)。

## 伪代码

```text
分别统计内部清单和外部清单中每条原串的出现次数
找出两张计数表共有的原串
    取两边次数的较小值作为匹配对数
    两边都扣除这么多次，删除计数归零的项
从两张表收集剩余记录，每项按剩余次数重复写入
不裁去前导空格，按完整字符串的字典序排序后返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> exactTradeMatch(List<String> house, List<String> street) {
        // Count occurrences of each trade in both lists.
        Map<String, Integer> houseCounter = new HashMap<>();
        Map<String, Integer> streetCounter = new HashMap<>();
        for (String trade : house) {
            houseCounter.put(trade, houseCounter.getOrDefault(trade, 0) + 1);
        }
        for (String trade : street) {
            streetCounter.put(trade, streetCounter.getOrDefault(trade, 0) + 1);
        }

        // For every trade present in both, remove the matching pairs.
        Set<String> commonTrades = new HashSet<>(houseCounter.keySet());
        commonTrades.retainAll(streetCounter.keySet());
        for (String trade : commonTrades) {
            int matches = Math.min(houseCounter.get(trade), streetCounter.get(trade));
            houseCounter.put(trade, houseCounter.get(trade) - matches);
            streetCounter.put(trade, streetCounter.get(trade) - matches);
            if (houseCounter.get(trade) == 0) {
                houseCounter.remove(trade);
            }
            if (streetCounter.get(trade) == 0) {
                streetCounter.remove(trade);
            }
        }

        // Combine the remaining unmatched trades.
        List<String> unmatched = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : houseCounter.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                unmatched.add(entry.getKey());
            }
        }
        for (Map.Entry<String, Integer> entry : streetCounter.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                unmatched.add(entry.getKey());
            }
        }
        Collections.sort(unmatched);
        return unmatched;
    }
}
```

## Signature

```java
public List<String> exactTradeMatch(List<String> house, List<String> street)
```

## Test cases

**Case 1**

```
Input:    house = ["AAPL,B,0100,ABC123", "AAPL,B,0100,ABC123", "GOOG,S,0050,CDC333"]
Input:    street = [" FB,B,0100,GBGGGG", "AAPL,B,0100,ABC123"]
Expected: [" FB,B,0100,GBGGGG", "AAPL,B,0100,ABC123", "GOOG,S,0050,CDC333"]
```

**Case 2**

```
Input:    house = ["AAPL,B,0100,ABC123", "GOOG,S,0050,CDC333"]
Input:    street = ["  FB,B,0100,GBGGGG", "AAPL,B,0100,ABC123"]
Expected: ["  FB,B,0100,GBGGGG", "GOOG,S,0050,CDC333"]
```

**Case 3**

```
Input:    house = ["AAPL,S,0010,ZYX444", "AAPL,S,0010,ZYX444", "AAPL,B,0010,ABC123", "GOOG,S,0050,GHG545"]
Input:    street = ["GOOG,S,0050,GHG545", "AAPL,S,0010,ZYX444", "AAPL,B,0010,TTT222"]
Expected: ["AAPL,B,0010,ABC123", "AAPL,B,0010,TTT222", "AAPL,S,0010,ZYX444"]
```

**Case 4**

```
Input:    house = ["AAPL,B,0010,ABC123", "AAPL,S,0015,ZYX444", "AAPL,S,0015,ZYX444", "GOOG,S,0050,GHG545"]
Input:    street = ["GOOG,S,0050,CDC333", "AAPL,S,0015,ZYX444", "AAPL,B,0500,TTT222"]
Expected: ["AAPL,B,0010,ABC123", "AAPL,B,0500,TTT222", "AAPL,S,0015,ZYX444", "GOOG,S,0050,CDC333", "GOOG,S,0050,GHG545"]
```
