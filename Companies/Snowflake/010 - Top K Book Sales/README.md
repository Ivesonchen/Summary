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
