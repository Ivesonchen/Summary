# Property Booking System

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68b975288c4a0a9996afdd78/practice?questionId=68b975348c4a0a9996afdd79 |

## Problem

You are designing a booking system for a property management company specializing in group accommodations. The system needs to find an optimal set of properties to house a group of people in a specific neighborhood, based on a hierarchy of rules.

Implement the `BookingSystem` class:
- `BookingSystem(String[][] properties)`
  Initializes the system with a list of available properties. Each property in the input array is represented as `[id, neighborhood, capacity]`.
- `List<String> book(String neighborhood, int groupSize)`
  Finds and returns a list of property IDs for a booking request in a given `neighborhood` for a `groupSize`. The selection must follow these rules in order:
  1. The total capacity of the selected properties must be **greater than or equal to** `groupSize`.
  2. Among valid combinations, choose the one with the **minimal** total capacity.
  3. If there is a tie in capacity, choose the combination with the **fewest** properties.

  If no combination can accommodate the group, return an empty list.

**Constraints:**
- 1 ≤ `properties.length` ≤ 100
- `capacity` is a string representing a positive integer in [1, 1000].
- 1 ≤ `groupSize` ≤ 1000

**Example**
> **Input:**
> ["BookingSystem", "book", "book", "book", "book", "book"]
>
> [[["1", "downtown", "5"],
&nbsp;&nbsp;["2", "downtown", "3"],
&nbsp;&nbsp;["3", "downtown", "1"],
&nbsp;&nbsp;["4", "uptown", "4"],
&nbsp;&nbsp;["5", "uptown", "2"]],
&nbsp;["downtown", 6], ["downtown", 4], ["downtown", 10], ["uptown", 6], ["uptown", 7]]
>
> **Output:**
> [null, ["1", "3"], ["2", "3"], [], ["4", "5"], []]
>
> **Explanation:**
> - `BookingSystem sys = new BookingSystem(properties);`
> - `sys.book("downtown", 6);` // Returns ["1", "3"]. Properties "1"  and "3" have a total capacity of 6, which is the minimal capacity greater than or equal to 6.
> - `sys.book("downtown", 4);` // Returns ["2", "3"]. Properties "2" and "3"  have a total capacity of 4. Property "1" is also valid, but the combination of properties "2"  and "3" has a smaller total capacity.
> - `sys.book("downtown", 10);` // Returns [].
> - `sys.book("uptown", 6);` // Returns ["4", "5"]. Properties "4" and "5" have a total capacity of 6.
> - `sys.book("uptown", 7);` // Returns [].

## 推荐算法

**按街区分组，用 0/1 背包找最小可行容量**

先少浪费床位，总容量相同才少订房。对每个确切容量，只记录拼出它最少要几套房。容量上限可以取人数加最大房源容量再减一，因为再多就能去掉任意一套而仍然够住。这样不必枚举所有房源子集。

设共有 N 套房，查询街区有 m 套，容量上限为 B。建索引平均时间 O(N)，单次查询时间 O(mB)，索引空间 O(N)，用于还原选择的表占 O(mB) 空间。

## 伪代码

```text
按街区保存房源列表，查询时找到对应组，计算容量上限 B
令表格第 i 行表示只考虑前 i 套房，初始时只能用 0 套凑出 0 个床位
依次考虑一套容量为 c 的房，计算每个目标容量 t 的最少套数：
    不选就沿用上一行，选它则从上一行的 t − c 加一，两者取小
从团体人数开始向上找第一个可达的容量，找不到就返回空列表
倒着查看每一行，若当前套数比上一行少，就记下这套房并减去其容量
把收集的编号翻回输入顺序后返回
```

## Solution

```java
import java.util.*;

class BookingSystem {
    private record Property(String id, int capacity) {}
    private final Map<String, List<Property>> byArea = new HashMap<>();

    public BookingSystem(String[][] properties) {
        for (String[] p : properties) {
            byArea.computeIfAbsent(p[1], k -> new ArrayList<>())
                    .add(new Property(p[0], Integer.parseInt(p[2])));
        }
    }

    public List<String> book(String neighborhood, int groupSize) {
        List<Property> options = byArea.get(neighborhood);
        if (options == null) return List.of();
        int max = options.stream().mapToInt(Property::capacity).max().orElseThrow();
        int limit = groupSize + max - 1;
        int n = options.size(), impossible = n + 1;
        int[][] dp = new int[n + 1][limit + 1];
        Arrays.fill(dp[0], impossible);
        dp[0][0] = 0;
        for (int i = 1; i <= n; i++) {
            int capacity = options.get(i - 1).capacity();
            for (int t = 0; t <= limit; t++) {
                dp[i][t] = dp[i - 1][t];
                if (t >= capacity) {
                    dp[i][t] = Math.min(dp[i][t], dp[i - 1][t - capacity] + 1);
                }
            }
        }
        int total = groupSize;
        while (total <= limit && dp[n][total] == impossible) total++;
        if (total > limit) return List.of();
        List<String> ids = new ArrayList<>();
        for (int i = n; i > 0; i--) {
            if (dp[i][total] < dp[i - 1][total]) {
                Property p = options.get(i - 1);
                ids.add(p.id());
                total -= p.capacity();
            }
        }
        Collections.reverse(ids);
        return ids;
    }
}
```

## Signature

```java
public List<String> book(String neighborhood, int groupSize)
```

## Test cases

**Case 1**

```
# BookingSystem
Input:    arg0 = [["1", "downtown", "5"], ["2", "downtown", "3"], ["3", "downtown", "1"], ["4", "uptown", "4"], ["5", "uptown", "2"]]
Expected: null
# book
Input:    neighborhood = "downtown"
Input:    groupSize = 6
Expected: ["1", "3"]
# book
Input:    neighborhood = "downtown"
Input:    groupSize = 4
Expected: ["2", "3"]
# book
Input:    neighborhood = "downtown"
Input:    groupSize = 10
Expected: []
# book
Input:    neighborhood = "uptown"
Input:    groupSize = 6
Expected: ["4", "5"]
# book
Input:    neighborhood = "uptown"
Input:    groupSize = 7
Expected: []
```

**Case 2**

```
# BookingSystem
Input:    arg0 = [["1", "downtown", "5"], ["2", "downtown", "3"], ["3", "uptown", "4"], ["4", "uptown", "2"]]
Expected: null
# book
Input:    neighborhood = "downtown"
Input:    groupSize = 7
Expected: ["1", "2"]
# book
Input:    neighborhood = "uptown"
Input:    groupSize = 6
Expected: ["3", "4"]
# book
Input:    neighborhood = "uptown"
Input:    groupSize = 3
Expected: ["3"]
```

**Case 3**

```
# BookingSystem
Input:    arg0 = [["A", "central", "10"], ["B", "central", "8"], ["C", "central", "6"], ["D", "central", "4"], ["E", "central", "3"], ["F", "central", "2"], ["G", "central", "1"]]
Expected: null
# book
Input:    neighborhood = "central"
Input:    groupSize = 12
Expected: ["A", "F"]
# book
Input:    neighborhood = "central"
Input:    groupSize = 15
Expected: ["A", "D", "G"]
# book
Input:    neighborhood = "central"
Input:    groupSize = 20
Expected: ["A", "B", "F"]
```

**Case 4**

```
# BookingSystem
Input:    arg0 = [["X1", "suburb", "25"], ["X2", "suburb", "20"], ["X3", "suburb", "15"], ["X4", "suburb", "10"], ["X5", "suburb", "5"]]
Expected: null
# book
Input:    neighborhood = "suburb"
Input:    groupSize = 50
Expected: ["X1", "X2", "X5"]
# book
Input:    neighborhood = "suburb"
Input:    groupSize = 75
Expected: ["X1", "X2", "X3", "X4", "X5"]
# book
Input:    neighborhood = "suburb"
Input:    groupSize = 80
Expected: []
```

**Case 5**

```
# BookingSystem
Input:    arg0 = [["P1", "edge", "1"], ["P2", "edge", "1"], ["P3", "edge", "1"]]
Expected: null
# book
Input:    neighborhood = "edge"
Input:    groupSize = 1
Expected: ["P1"]
# book
Input:    neighborhood = "edge"
Input:    groupSize = 3
Expected: ["P1", "P2", "P3"]
# book
Input:    neighborhood = "nonexistent"
Input:    groupSize = 1
Expected: []
```
