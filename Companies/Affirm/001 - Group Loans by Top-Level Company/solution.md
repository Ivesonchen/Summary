# Group Loans by Top-Level Company

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6a61190bc16dcdf8ba4ff89d/practice?questionId=6a611985c16dcdf8ba4ff8a2 |

## Problem

Design a stateful loan processor. The processor is initialized with direct parent-child relationships between companies and then receives loan records one at a time.

Implement the `LoanProcessor` class:

* `LoanProcessor(List<List<String>> companyRelations)` initializes the processor with the company hierarchy.

  * Each entry in `companyRelations` has the format `[parentCompany, childCompany]` and represents a direct ownership relationship.
  * The company hierarchy is acyclic, and each company has at most one direct parent.

* `void createLoan(List<String> loan)` processes and stores one loan. Each `loan` has the format `[loanId, userId, merchant, amount]`.
  * Follow the merchant's parent chain and associate the loan with its top-level company.
  * A non-empty merchant with no parent is its own top-level company, even if it does not appear in `companyRelations`.
  * If the merchant is empty, ignore the loan.

* `List<List<String>> getAggregatedLoans()` calculate the current aggregation. Return one group for every top-level company with at least one stored loan. Each group has the format `[topLevelCompany, loanId1, loanId2, ...]`.
  * Only loan IDs are included in the returned result, although the processor retains the information required for later operations.
  * The order of groups and loan IDs is not specified.

**Constraints:**

* 0 ≤ `companyRelations.size()` ≤ 10<sup>5</sup>.
* The company hierarchy is acyclic, and each company has at most one direct parent.
* `loanId`, `userId`, and `amount` are non-empty; `merchant` may be empty.
* At most 10<sup>5</sup> total method calls will be made.
* The total number of loan IDs returned across all calls to `getAggregatedLoans` does not exceed 10<sup>5</sup>.

**Example:**

> **Input:**
> ["LoanProcessor", "createLoan", "createLoan", "createLoan", "createLoan", "getAggregatedLoans"]
> [[[["AA", "BB"], ["AA", "CC"], ["DD", "AA"], ["FF", "EE"]]], [["L1", "U1", "CC", "100"]], [["L2", "U2", "AA", "200"]], [["L3", "U3", "EE", "300"]], [["L4", "U4", "", "400"]], []]
>
> **Output:**
> [null, null, null, null, null, [["DD", "L1", "L2"], ["FF", "L3"]]]
>
> **Explanation:**
> * `processor = new LoanProcessor(companyRelations);`
> * `processor.createLoan(["L1", "U1", "CC", "100"]);` // "CC" resolves through "AA" to "DD", so "L1" is stored under "DD".
> * `processor.createLoan(["L2", "U2", "AA", "200"]);` // "AA" resolves to "DD", so "L2" is stored under the same group.
> * `processor.createLoan(["L3", "U3", "EE", "300"]);` // "EE" resolves to "FF", so "L3" is stored under "FF".
> * `processor.createLoan(["L4", "U4", "", "400"]);` // Returns null. The merchant is empty, so the loan is ignored.
> * `processor.getAggregatedLoans();` // Returns [["DD", "L1", "L2"], ["FF", "L3"]].

## 推荐算法

**沿母公司链查找归属，并缓存每条路径的终点**

一笔贷款归到最顶层公司，而不是直接母公司。公司关系在初始化后不再变，所以一条路径上的公司可以共享已查到的终点。把贷款按终点收好，查询时只需从每组取出编号。

设 n 是关系数、m 是已存贷款数。建表平均时间 O(n)，记录一笔平均时间 O(新经过的层数 + 1)，查询时间 O(m)，总空间 O(n + m)。

## 伪代码

```text
按每条关系建立「子公司 → 母公司」的索引
收到贷款时，商家为空就忽略
    从商家沿母公司向上走，记下沿途公司
    到达没有母公司的顶层，或遇到已缓存的归属，就停止
    为沿途公司缓存同一个顶层名称，将贷款放入这家公司的组
查询时逐组输出顶层名称及其贷款编号
```

## Solution

```java
import java.util.*;

class LoanProcessor {
    private final Map<String, String> parentByCompany = new HashMap<>();
    private final Map<String, String> rootCache = new HashMap<>();
    private final Map<String, List<StoredLoan>> loansByRoot =
            new LinkedHashMap<>();

    public LoanProcessor(List<List<String>> companyRelations) {
        for (List<String> relation : companyRelations) {
            String parent = relation.get(0);
            String child = relation.get(1);
            parentByCompany.put(child, parent);
        }
    }

    public void createLoan(List<String> loan) {
        String loanId = loan.get(0);
        String userId = loan.get(1);
        String merchant = loan.get(2);
        String amount = loan.get(3);

        if (merchant.isEmpty()) {
            return;
        }

        String root = findRoot(merchant);
        StoredLoan storedLoan =
                new StoredLoan(loanId, userId, root, amount);

        loansByRoot
                .computeIfAbsent(root, key -> new ArrayList<>())
                .add(storedLoan);
    }

    public List<List<String>> getAggregatedLoans() {
        List<List<String>> result = new ArrayList<>();

        for (Map.Entry<String, List<StoredLoan>> entry
                : loansByRoot.entrySet()) {
            List<String> group = new ArrayList<>();
            group.add(entry.getKey());

            for (StoredLoan loan : entry.getValue()) {
                group.add(loan.loanId);
            }

            result.add(group);
        }

        return result;
    }

    private String findRoot(String company) {
        String cachedRoot = rootCache.get(company);
        if (cachedRoot != null) {
            return cachedRoot;
        }

        String current = company;
        List<String> path = new ArrayList<>();

        while (true) {
            path.add(current);

            String parent = parentByCompany.get(current);
            if (parent == null) {
                break;
            }

            String cachedParentRoot = rootCache.get(parent);
            if (cachedParentRoot != null) {
                current = cachedParentRoot;
                break;
            }

            current = parent;
        }

        String root = current;
        for (String node : path) {
            rootCache.put(node, root);
        }

        return root;
    }

    private static class StoredLoan {
        private final String loanId;
        private final String userId;
        private final String topLevelCompany;
        private final String amount;

        StoredLoan(
                String loanId,
                String userId,
                String topLevelCompany,
                String amount) {
            this.loanId = loanId;
            this.userId = userId;
            this.topLevelCompany = topLevelCompany;
            this.amount = amount;
        }
    }
}
```

## Signature

```java
public void createLoan(List<String> loan)
public List<List<String>> getAggregatedLoans()
```

## Test cases

**Case 1**

```
# LoanProcessor
Input:    arg0 = [["AA", "BB"], ["AA", "CC"], ["DD", "AA"], ["FF", "EE"]]
Expected: null
# createLoan
Input:    loan = ["L1", "U1", "CC", "100"]
Expected: null
# createLoan
Input:    loan = ["L2", "U2", "AA", "200"]
Expected: null
# createLoan
Input:    loan = ["L3", "U3", "EE", "300"]
Expected: null
# createLoan
Input:    loan = ["L4", "U4", "", "400"]
Expected: null
# getAggregatedLoans
Expected: [["DD", "L1", "L2"], ["FF", "L3"]]
```

**Case 2**

```
# LoanProcessor
Input:    arg0 = [["A", "B"], ["B", "C"], ["C", "D"]]
Expected: null
# createLoan
Input:    loan = ["L1", "U1", "D", "10"]
Expected: null
# createLoan
Input:    loan = ["L2", "U2", "C", "20"]
Expected: null
# createLoan
Input:    loan = ["L3", "U3", "A", "30"]
Expected: null
# getAggregatedLoans
Expected: [["A", "L1", "L2", "L3"]]
```

**Case 3**

```
# LoanProcessor
Input:    arg0 = [["A", "B"]]
Expected: null
# createLoan
Input:    loan = ["L1", "U1", "SOLO", "10"]
Expected: null
# createLoan
Input:    loan = ["L2", "U2", "A", "20"]
Expected: null
# getAggregatedLoans
Expected: [["SOLO", "L1"], ["A", "L2"]]
```

**Case 4**

```
# LoanProcessor
Input:    arg0 = [["A", "B"], ["B", "C"]]
Expected: null
# getAggregatedLoans
Expected: []
# createLoan
Input:    loan = ["L1", "U1", "C", "10"]
Expected: null
# getAggregatedLoans
Expected: [["A", "L1"]]
# createLoan
Input:    loan = ["L2", "U2", "B", "20"]
Expected: null
# getAggregatedLoans
Expected: [["A", "L1", "L2"]]
# getAggregatedLoans
Expected: [["A", "L1", "L2"]]
```
