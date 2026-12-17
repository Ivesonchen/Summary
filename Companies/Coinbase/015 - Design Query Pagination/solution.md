# Design Query Pagination

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | EASY |
| Topics | DESIGN |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/6792ce956828628f54397d98/practice?questionId=6792d9906828628f54397d99 |

## Problem

Design a system to filter and paginate a list of transaction records. Each record follows a list of string format: `[timestamp, id, userId, currency, amount]`. The system should allow applying query filters for the following criteria:
- Time range filter
- Amount range filter
- User ID filter
- Currency filter

Additionally, a page size can be specified to return the results in chunks. And the records should be returned in **non-descending** order by `timestamp`.

Implement the `QuerySystem` Class:
- `QuerySystem(List<List<String>> records)` Initializes the query system with the provided list of transaction records.
- `void setPageSize(int size)` Define the number of records to display per page. If the page size is not specified, the `nextPage()` call should return **all** matching results.
- `void setTimeRange(int start, int end)` Sets a filter to include only transactions within the specified time range (inclusive).
- `void setAmountRange(int start, int end)` Sets a filter to include only transactions within the specified amount range (inclusive).
- `void setUserId(String id)` Sets a filter to include only transactions associated with the specified `userId`.
- `void setCurrency(String currency)` Sets a filter to include only transactions using the specified currency.
- `List<List<String>> nextPage()` Retrieves the next page of filtered records.

**Constraints:**
- 1 <= `records.length` <= `$$10^5$$`
- 1 <= `timestamp`, `amount` <= `$$10^9$$`
- 1 <= `pageSize` <= `$$10^4$$`

**Example:**
> **Input:**
> ["QuerySystem","setPageSize","setTimeRange","setUserId","nextPage","nextPage","nextPage"]
[
&nbsp;&nbsp;[
&nbsp;&nbsp;&nbsp;&nbsp;[
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "id-1", "user-1", "USD", "5"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "id-2", "user-2", "USD", "10"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "id-3", "user-1", "CAD", "20"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "id-4", "user-1", "CAD", "10"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "id-5", "user-1", "AUD", "30"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["6", "id-6", "user-1", "JPY", "100"]
&nbsp;&nbsp;&nbsp;&nbsp;]
&nbsp;&nbsp;],
&nbsp;&nbsp;[2], [1,5], ["user-1"], [], [], []
]

> **Output:**
> [null, null, null, null, [["1","id-1","user-1","USD","5"],["3","id-3","user-1","CAD","20"]], [["4","id-4","user-1","CAD","10"],["5","id-5","user-1","AUD","30"]], []]
> **Explanation:**
> - `QuerySystem system = QuerySystem(records);`
> - `system.setPageSize(2);` // Set the page size to 2.
> - `system.setTimeRange(1, 5);` // Set the time range from 1 to 5.
> - `system.setUserId("user-1");` // Filter records by `userId` equals to "user-1".
> - `nextPage();` // Return [["1", "id-1", "user-1", "USD", "5"], ["3", "id-3", "user-1", "CAD", "20"]].
> - `nextPage();` // Return [["4", "id-4", "user-1", "CAD", "10"], ["5", "id-5", "user-1", "AUD", "30"]].
> - `nextPage();` // Return [] as there are no more eligible records.

## 推荐算法

**条件改变时重筛，首次取页时排序，用游标续读**

每个条件都可能被替换，不能只在旧结果上继续筛。用原始记录重建满足全部条件的列表，等到实际取页时才排序。游标只前进本页实际返回的条数，默认取全部时也不会越过末尾。

设原始记录 n 条、筛后 k 条、本页返回 p 条。初始化或改变筛选条件时间 O(n)，设置页大小 O(1)，重筛后首个取页时间 O(1 + k log(k + 1) + p)，后续 O(1 + p)，空间 O(n)。

## 伪代码

```text
保存原始记录，默认不限制每页条数，四项筛选均不限
初始化或修改任一筛选条件时，清空匹配列表
    逐条检查时间和金额是否在各自闭区间，用户和币种是否符合已设条件
    只收下全部符合的记录，游标归零并标记为待排序
单独设置页大小时，更新大小并把游标归零
取下一页时，若待排序，按数值时间戳升序稳定排序并清除标记
    取页大小和剩余条数中的较小值作为本页条数
    从游标处复制这些记录，游标前进相同条数，返回本页；读完后返回空列表
```

## Solution

```java
import java.util.*;

class QueryPaginationSystem {
    private final List<List<String>> records;
    private final List<List<String>> matches = new ArrayList<>();
    private int pageSize = Integer.MAX_VALUE;
    private int cursor;
    private boolean sorted;
    private int startTime = Integer.MIN_VALUE, endTime = Integer.MAX_VALUE;
    private int minAmount = Integer.MIN_VALUE, maxAmount = Integer.MAX_VALUE;
    private String userId, currency;

    public QueryPaginationSystem(List<List<String>> records) {
        this.records = records;
        applyFilters();
    }

    public void setPageSize(int size) {
        pageSize = size;
        cursor = 0;
    }

    public void setTimeRange(int start, int end) {
        startTime = start;
        endTime = end;
        applyFilters();
    }

    public void setAmountRange(int start, int end) {
        minAmount = start;
        maxAmount = end;
        applyFilters();
    }

    public void setUserId(String id) {
        userId = id;
        applyFilters();
    }

    public void setCurrency(String currency) {
        this.currency = currency;
        applyFilters();
    }

    private void applyFilters() {
        matches.clear();
        for (List<String> record : records) {
            int time = Integer.parseInt(record.get(0));
            int amount = Integer.parseInt(record.get(4));
            if (time < startTime || time > endTime) continue;
            if (amount < minAmount || amount > maxAmount) continue;
            if (userId != null && !userId.equals(record.get(2))) continue;
            if (currency != null && !currency.equals(record.get(3))) continue;
            matches.add(record);
        }
        cursor = 0;
        sorted = false;
    }

    public List<List<String>> nextPage() {
        if (!sorted) {
            matches.sort(Comparator.comparingInt(r -> Integer.parseInt(r.get(0))));
            sorted = true;
        }
        int count = Math.min(pageSize, matches.size() - cursor);
        List<List<String>> page = new ArrayList<>(matches.subList(cursor, cursor + count));
        cursor += count;
        return page;
    }
}
```

## Signature

```java
public void setPageSize(int size)
public void setTimeRange(int start, int end)
public void setAmountRange(int start, int end)
public void setUserId(String id)
public void setCurrency(String currency)
public List<List<String>> nextPage()
```

## Test cases

**Case 1**

```
# QueryPaginationSystem
Input:    arg0 = [["1", "id-1", "user-1", "USD", "5"], ["2", "id-2", "user-2", "USD", "10"], ["3", "id-3", "user-1", "CAD", "20"], ["4", "id-4", "user-1", "CAD", "10"], ["5", "id-5", "user-1", "AUD", "30"], ["6", "id-6", "user-1", "JPY", "100"]]
Expected: null
# setPageSize
Input:    size = 2
Expected: null
# setTimeRange
Input:    start = 1
Input:    end = 5
Expected: null
# setUserId
Input:    id = "user-1"
Expected: null
# nextPage
Expected: [["1", "id-1", "user-1", "USD", "5"], ["3", "id-3", "user-1", "CAD", "20"]]
# nextPage
Expected: [["4", "id-4", "user-1", "CAD", "10"], ["5", "id-5", "user-1", "AUD", "30"]]
# nextPage
Expected: []
```

**Case 2**

```
# QueryPaginationSystem
Input:    arg0 = [["10", "id-10", "user-3", "EUR", "50"], ["11", "id-11", "user-4", "GBP", "150"], ["12", "id-12", "user-3", "EUR", "200"], ["13", "id-13", "user-3", "EUR", "200"]]
Expected: null
# setPageSize
Input:    size = 1
Expected: null
# setAmountRange
Input:    start = 100
Input:    end = 200
Expected: null
# setCurrency
Input:    currency = "EUR"
Expected: null
# nextPage
Expected: [["12", "id-12", "user-3", "EUR", "200"]]
# nextPage
Expected: [["13", "id-13", "user-3", "EUR", "200"]]
# nextPage
Expected: []
```

**Case 3**

```
# QueryPaginationSystem
Input:    arg0 = [["22", "id-22", "user-5", "CAD", "90"], ["21", "id-21", "user-6", "USD", "80"], ["20", "id-20", "user-5", "USD", "70"]]
Expected: null
# setPageSize
Input:    size = 2
Expected: null
# setCurrency
Input:    currency = "USD"
Expected: null
# nextPage
Expected: [["20", "id-20", "user-5", "USD", "70"], ["21", "id-21", "user-6", "USD", "80"]]
# nextPage
Expected: []
```

**Case 4**

```
# QueryPaginationSystem
Input:    arg0 = [["30", "id-30", "user-7", "AUD", "60"], ["31", "id-31", "user-8", "JPY", "90"], ["32", "id-32", "user-7", "AUD", "120"], ["33", "id-33", "user-9", "CAD", "110"]]
Expected: null
# nextPage
Expected: [["30", "id-30", "user-7", "AUD", "60"], ["31", "id-31", "user-8", "JPY", "90"], ["32", "id-32", "user-7", "AUD", "120"], ["33", "id-33", "user-9", "CAD", "110"]]
# nextPage
Expected: []
```

**Case 5**

```
# QueryPaginationSystem
Input:    arg0 = [["40", "id-40", "user-10", "USD", "500"], ["41", "id-41", "user-11", "EUR", "600"]]
Expected: null
# setPageSize
Input:    size = 1
Expected: null
# setUserId
Input:    id = "user-99"
Expected: null
# nextPage
Expected: []
```
