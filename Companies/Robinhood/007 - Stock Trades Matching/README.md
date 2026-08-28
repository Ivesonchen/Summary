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
