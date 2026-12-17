# Top K Book Sales

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/68674fd5a2d59460201f2cda/practice?questionId=686751b9a2d59460201f2cdb |

## Problem

Design a system that tracks book sales and updates a leaderboard of best-selling books in real-time. The system should maintain the cumulative sales for each book and be able to return the top `k` best-selling books at any point.

Implement `BookSalesTracker` class with these operations:
- `BookSalesTracker()` initializes an empty tracker.
- `bestSellers(List<String> books, List<Integer> counts, int k)` updates sales for each book in `books` by the corresponding count in `counts`, then returns the top `k` best-selling books by the following order:
  - Books are ranked by total sales (descending).
  - Books with equal sales are ranked alphabetically.

**Constraints:**
- 1 ≤ `k` ≤ `$$10^5$$`
- 1 ≤ `books.length` = `counts.length` ≤ `$$10^5$$`
- Book titles contain only letters
- 1 ≤ sales per book ≤ `$$10^9$$`

**Example:**
> **Input:**
> ["BookSalesTracker", "bestSellers", "bestSellers", "bestSellers"]
> [[], [["harryPotter", "lordOfRings", "hobbit"], [5, 10, 15], 2], [["harryPotter", "lordOfRings", "hobbit"], [20, 20, 5], 2], [["dune", "foundation"], [30, 25], 3]]
> **Output:**
>  [null, ["hobbit", "lordOfRings"], ["lordOfRings", "harryPotter"], ["dune", "lordOfRings", "foundation"]]
> **Explanation:**
> - `BookSalesTracker tracker = new BookSalesTracker();`
> - `tracker.bestSellers(["harryPotter", "lordOfRings", "hobbit"], [5, 10, 15], 2);` // Returns ["lordOfRings", "harryPotter"]. Records are  {"harryPotter": 5, "lordOfRings": 10, "hobbit": 15}.
> - `tracker.bestSellers(["harryPotter", "lordOfRings", "hobbit"], [20, 20, 5], 2);` // Returns ["lordOfRings", "harryPotter"]. Records are {"harryPotter": 25, "lordOfRings": 30, "hobbit": 20}.
> - `tracker.bestSellers(["dune", "foundation"], [30, 25], 3);` // Returns ["dune", "lordOfRings", "foundation"]. Records are {"harryPotter": 25, "lordOfRings": 30, "hobbit": 20, "dune": 30, "foundation": 25}.

## 推荐算法

**以书名查累计销量，用有序集合维护全局畅销榜**

每批输入只列出本次有新增销量的书，其他书也可能留在榜首。让每本书在榜中只有一条「累计销量，书名」记录，更新前先移除旧排名，再插入新排名。销量使用长整数，避免多次大额销售相加后名次倒置。

设本批有 b 条记录，累计有 n 种书，返回 r = min(k,n) 项。按定长书名计，初始化时间 O(1)，整批更新并取榜平均时间 O(b log(n+1) + r)，状态空间 O(n)，结果空间 O(r)。

## 伪代码

```text
初始化空的书名索引和榜单，榜单按销量降序、同销量按书名字典序升序排列
每次调用先逐条处理这一批销售记录
    按书名取出旧销量，若之前上过榜，先从榜单移去旧记录
    在原销量或 0 上加本次销量，将新的累计数写回索引
    把新销量和书名插入榜单，同批重复书名继续累加
从榜首开始收集书名，取够 k 本或榜单结束时返回，保留状态供下次调用
```

## Solution

```java
import java.util.*;

class BookSalesTracker {
    private record Entry(String title, long sold) {}

    private final Map<String, Entry> sales = new HashMap<>();
    private final Set<Entry> ranking = new TreeSet<>(
            Comparator.comparingLong(Entry::sold).reversed().thenComparing(Entry::title));

    public BookSalesTracker() {}

    public List<String> bestSellers(List<String> books, List<Integer> counts, int k) {
        Iterator<Integer> increments = counts.iterator();
        for (String title : books) {
            Entry old = sales.get(title);
            long total = increments.next();
            if (old != null) {
                ranking.remove(old);
                total += old.sold();
            }
            Entry updated = new Entry(title, total);
            sales.put(title, updated);
            ranking.add(updated);
        }
        List<String> result = new ArrayList<>();
        for (Entry entry : ranking) {
            if (result.size() == k) {
                break;
            }
            result.add(entry.title());
        }
        return result;
    }
}
```

## Signature

```java
public List<String> bestSellers(List<String> books, List<Integer> counts, int k)
```

## Test cases

**Case 1**

```
# BookSalesTracker
Expected: null
# bestSellers
Input:    books = ["harryPotter", "lordOfRings", "hobbit"]
Input:    counts = [5, 10, 15]
Input:    k = 2
Expected: ["hobbit", "lordOfRings"]
# bestSellers
Input:    books = ["harryPotter", "lordOfRings", "hobbit"]
Input:    counts = [20, 20, 5]
Input:    k = 2
Expected: ["lordOfRings", "harryPotter"]
# bestSellers
Input:    books = ["dune", "foundation"]
Input:    counts = [30, 25]
Input:    k = 3
Expected: ["dune", "lordOfRings", "foundation"]
```

**Case 2**

```
# BookSalesTracker
Expected: null
# bestSellers
Input:    books = ["dune", "foundation"]
Input:    counts = [10, 20]
Input:    k = 1
Expected: ["foundation"]
# bestSellers
Input:    books = ["dune"]
Input:    counts = [15]
Input:    k = 2
Expected: ["dune", "foundation"]
```

**Case 3**

```
# BookSalesTracker
Expected: null
# bestSellers
Input:    books = ["harryPotter", "lordOfRings"]
Input:    counts = [100, 90]
Input:    k = 2
Expected: ["harryPotter", "lordOfRings"]
# bestSellers
Input:    books = ["harryPotter", "lordOfRings"]
Input:    counts = [50, 70]
Input:    k = 1
Expected: ["lordOfRings"]
# bestSellers
Input:    books = ["twilight"]
Input:    counts = [200]
Input:    k = 3
Expected: ["twilight", "lordOfRings", "harryPotter"]
```

**Case 4**

```
# BookSalesTracker
Expected: null
# bestSellers
Input:    books = ["prideAndPrejudice", "warAndPeace", "crimeAndPunishment", "greatExpectations", "mobyDick"]
Input:    counts = [50, 40, 60, 30, 70]
Input:    k = 3
Expected: ["mobyDick", "crimeAndPunishment", "prideAndPrejudice"]
# bestSellers
Input:    books = ["prideAndPrejudice", "warAndPeace", "annaKarenina"]
Input:    counts = [20, 30, 80]
Input:    k = 4
Expected: ["annaKarenina", "mobyDick", "prideAndPrejudice", "warAndPeace"]
# bestSellers
Input:    books = ["mobyDick", "greatExpectations"]
Input:    counts = [20, 50]
Input:    k = 2
Expected: ["mobyDick", "annaKarenina"]
# bestSellers
Input:    books = ["crimeAndPunishment", "brothersKaramazov", "idiot"]
Input:    counts = [15, 75, 65]
Input:    k = 3
Expected: ["mobyDick", "annaKarenina", "greatExpectations"]
# bestSellers
Input:    books = ["annaKarenina", "warAndPeace", "mobyDick", "prideAndPrejudice", "greatExpectations"]
Input:    counts = [10, 5, 5, 5, 5]
Input:    k = 5
Expected: ["mobyDick", "annaKarenina", "greatExpectations", "brothersKaramazov", "crimeAndPunishment"]
```

**Case 5**

```
# BookSalesTracker
Expected: null
# bestSellers
Input:    books = ["alchemist", "bookThief", "catcherInTheRye", "daVinciCode"]
Input:    counts = [100, 100, 50, 150]
Input:    k = 2
Expected: ["daVinciCode", "alchemist"]
# bestSellers
Input:    books = ["alchemist", "bookThief", "catcherInTheRye"]
Input:    counts = [50, 50, 100]
Input:    k = 3
Expected: ["alchemist", "bookThief", "catcherInTheRye"]
# bestSellers
Input:    books = ["daVinciCode", "harryPotter", "lordOfRings"]
Input:    counts = [50, 200, 200]
Input:    k = 4
Expected: ["daVinciCode", "harryPotter", "lordOfRings", "alchemist"]
# bestSellers
Input:    books = ["alchemist", "bookThief", "catcherInTheRye", "daVinciCode", "harryPotter"]
Input:    counts = [50, 50, 50, 0, 0]
Input:    k = 5
Expected: ["alchemist", "bookThief", "catcherInTheRye", "daVinciCode", "harryPotter"]
```
