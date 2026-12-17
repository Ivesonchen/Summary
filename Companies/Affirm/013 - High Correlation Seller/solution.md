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

## 推荐算法

**按同次访问累计店铺对，再按相关性排名**

相关性来自一起出现的次数，而不是两家店各自的访问总量。每家店维护一张伙伴频次表。外层顺序和内层排名使用不同的规则，独自出现的店也要保留空列表。

第 i 次访问含 kᵢ 家店，共 u 家店、p 个有向伙伴关系。平均时间 O(Σkᵢ² + (u + p) log(u + 1))，空间 O(u + p)。

## 伪代码

```text
收集所有店名，确保单独出现的店也有输出位置
逐条查看购物记录，枚举其中每一家店 A：
    对同条记录里的每一家不同店 B，把 A 对 B 的计数加一
为每家店按共同出现次数从高到低排列伙伴，同频按店名字典序
将店名本身按字典序排列，依序输出每家店的伙伴列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> highCorrelationSeller(List<List<String>> records) {
        Map<String, Map<String, Integer>> coOccur = new HashMap<>();

        Set<String> allSellers = new HashSet<>();
        for (List<String> record : records) {
            for (String seller : record) {
                allSellers.add(seller);
            }
        }

        // Iterate over each buying record
        for (List<String> record : records) {
            // For each seller in the record, count co-occurrence with others
            for (String seller : record) {
                if (!coOccur.containsKey(seller)) {
                    coOccur.put(seller, new HashMap<>());
                }
                for (String otherSeller : record) {
                    if (!seller.equals(otherSeller)) {
                        Map<String, Integer> innerMap = coOccur.get(seller);
                        innerMap.put(otherSeller, innerMap.getOrDefault(otherSeller, 0) + 1);
                    }
                }
            }
        }

        Map<String, List<String>> result = new HashMap<>();
        for (String seller : allSellers) {
            Map<String, Integer> freqMap = coOccur.get(seller);
            if (freqMap == null || freqMap.isEmpty()) {
                result.put(seller, new ArrayList<>());
            } else {
                List<String> sortedSellers = new ArrayList<>(freqMap.keySet());
                Collections.sort(sortedSellers, new Comparator<String>() {
                    public int compare(String s1, String s2) {
                        int cmp = Integer.compare(freqMap.get(s2), freqMap.get(s1));
                        if (cmp != 0) {
                            return cmp;
                        }
                        return s1.compareTo(s2);
                    }
                });
                result.put(seller, sortedSellers);
            }
        }

        List<String> sortedKey = new ArrayList<>(result.keySet());
        Collections.sort(sortedKey);
        List<List<String>> finalList = new ArrayList<>();
        for (String key : sortedKey) {
            finalList.add(result.get(key));
        }
        return finalList;
    }
}
```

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
