# High Correlation Seller

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6768bf0900d569e371e007eb/practice?questionId=6768c33400d569e371e007ec |

## Problem

Assuming you are designing a recommendation system for an online marketplace. The system processes shopping records, where each record lists the stores a customer visited during a single shopping session. 

Determine the co-occurrence patterns between stores. For each store, return a list of associated stores that are frequently visited together with it, based on the shopping records. 

The results should be:
1. An organized nested list, where each element corresponds to a target store.
2. Sorted by the target store names in lexicographical order. 
3. For each target store, the associated stores should be sorted first by the frequency of co-occurrence in non-increasing order. If multiple stores share the same frequency, they should be sorted in lexicographical order.

**Constraints:**
- The number of shopping records and stores is manageable within the scope of this task.
- Shopping records may contain zero stores, indicating the customer didn’t make any purchases.
- Store names consist of uppercase and lowercase English letters and are case-sensitive.

**Example 1:**
> **Input:** records = [["Amazon", "Walmart", "Costco"], ["Amazon", "Costco", "BestBuy"], ["Amazon", "BestBuy"], ["HomeDepot", "BestBuy"]]
**Output:** [["BestBuy", "Costco", "Walmart"], ["Amazon", "Costco", "HomeDepot"], ["Amazon", "BestBuy", "Walmart"], ["BestBuy"], ["Amazon", "Costco"]]
**Explanation:** 
> - The target stores are: ["Amazon", "BestBuy", "Costco", "HomeDepot", "Walmart"], sorted lexicographically.
> - For each target store, the associated stores and their frequencies are calculated:
>   - "Amazon": Co-occurs with "Costco" (2 times), "BestBuy" (2 times), and "Walmart" (1 time). Result: ["BestBuy", "Costco", "Walmart"]
>   - "BestBuy": Co-occurs with "Amazon" (2 times), "Costco" (1 time), and "HomeDepot" (1 time). Result: ["Amazon", "Costco", "HomeDepot"]
>   - "Costco": Co-occurs with "Amazon" (2 times), "Walmart" (1 time), and "BestBuy" (1 time). Result: ["Amazon", "BestBuy", "Walmart"]
>   - "HomeDepot": Co-occurs with "BestBuy" (1 time). Result: ["BestBuy"]
>   - "Walmart": Co-occurs with "Amazon" (1 time) and "Costco" (1 time). Result: ["Amazon", "Costco"]

**Example 2:**
> **Input:** records = [["Amazon"], ["Amazon"], ["Amazon"]]
**Output:** [[]]
**Explanation:**  For "Amazon": There are no other stores purchased alongside it.

**Example 3:**
> **Input:** records = [["Amazon", "Walmart", "Costco", "BestBuy"], ["Amazon", "Walmart", "Costco", "BestBuy"], ["Amazon", "Walmart", "Costco", "BestBuy"]]
**Output:** [['BestBuy', 'Costco', 'Walmart'], ['Amazon', 'Costco', 'Walmart'], ['Amazon', 'BestBuy', 'Walmart'], ['Amazon', 'BestBuy', 'Costco']]

## Signature

```java
public List<List<String>> highCorrelationSeller(List<List<String>> records)
```

## Test cases

**Case 1**

```
Input:    records = [["Amazon", "Walmart", "Costco"], ["Amazon", "Costco", "BestBuy"], ["Amazon", "BestBuy"], ["HomeDepot", "BestBuy"]]
Expected: [["BestBuy", "Costco", "Walmart"], ["Amazon", "Costco", "HomeDepot"], ["Amazon", "BestBuy", "Walmart"], ["BestBuy"], ["Amazon", "Costco"]]
```

**Case 2**

```
Input:    records = [["Amazon"], ["Amazon"], ["Amazon"]]
Expected: [[]]
```

**Case 3**

```
Input:    records = []
Expected: []
```

**Case 4**

```
Input:    records = [["Amazon", "Walmart"], ["Costco", "BestBuy"], ["HomeDepot", "Target"]]
Expected: [["Walmart"], ["Costco"], ["BestBuy"], ["Target"], ["HomeDepot"], ["Amazon"]]
```

**Case 5**

```
Input:    records = [["Amazon", "Walmart", "Costco", "BestBuy"], ["Amazon", "Walmart", "Costco", "BestBuy"], ["Amazon", "Walmart", "Costco", "BestBuy"]]
Expected: [["BestBuy", "Costco", "Walmart"], ["Amazon", "Costco", "Walmart"], ["Amazon", "BestBuy", "Walmart"], ["Amazon", "BestBuy", "Costco"]]
```
