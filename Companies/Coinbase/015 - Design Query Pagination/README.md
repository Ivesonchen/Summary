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
