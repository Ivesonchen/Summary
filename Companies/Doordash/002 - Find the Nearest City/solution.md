# Find the Nearest City

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | BINARY_SEARCH |
| Interview stage | ONSITE, OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/6781bdae3cd890ccd3798fbf/practice?questionId=6781dbee3cd890ccd3798fc0 |

## Problem

*(This question is a variation of the LeetCode question [1779. Find Nearest Point That Has the Same X or Y Coordinate
](https://leetcode.com/problems/find-nearest-point-that-has-the-same-x-or-y-coordinate/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of cities with their `(x, y)` coordinates. For each queried city, find the nearest city that shares the **same** `x` or `y` coordinate. The distance between two cities is calculated using *Manhattan distance*.  If there are multiple possible answers with the same distance, return the one that is lexicographically smallest. If such a city does not exist, return an empty string.

Note that the *Manhattan distance* between two coordinates `$$(x_1, y_1)$$` and `$$(x_2, y_2)$$` is calculated as `$$|x_1 - x_2| + |y_1 - y_2|$$`.

Implement the `CityMap` class:

- `CityMap(String[] cities, int[] xCoordinates, int[] yCoordinates)` Initialize the cities with names, `x` coordinates and `y` coordinates.
- `String getNearestCity(String query)` Return the name of the nearest city for the queried city name.

**Constraints:**
- The number of cities will be in the range [1, `$$10^5$$`].
- All city names are unique and consist of uppercase and lowercase English letters.
- Coordinates are integers within the range [`$$-10^6$$`, `$$10^6$$`].

**Example 1:**
> **Input:**
> [
> &emsp;[
> &emsp;&emsp;["London", "Toronto", "Ajax", "York", "Bayshore", "Paris", "Leduc", "Chicago"],
> &emsp;&emsp;[0, 1, 2, 4, 5, 0, 1, 0],
> &emsp;&emsp;[1, 2, 5, 3, 4, 2, 0, 0]
> &emsp;],
> &emsp;["London"],
> &emsp;["Toronto"],
> &emsp;["York"],
> &emsp;["Albert"]
> ]
> **Output:**
> [null, "Chicago", "Paris", "", ""]
> **Explanation:**
> - `CityMap cityMap = new CityMap(cities, xCoordinates, yCoordinates)`
> - `getNearestCity("London")` // Return "Chicago". Cities sharing `x = 0` or `y = 1` are "Paris", and "Chicago", both at a distance of 1. "Chicago" is lexicographically smaller than "Paris".
> - `getNearestCity("Toronto")` // Returns "Paris". Cities sharing `x = 1` or `y = 2` are "Leduc", and "Paris". Paris is the closest with a distance of 1.
> - `getNearestCity("York")` // Return "". No other city shares `x = 4` or `y = 3`
> - `getNearestCity("Albert")` //Return "", because "Albert" is not in the list.

## 推荐算法

**按横纵坐标分别分组排序，用二分查找相邻坐标组**

在同一横线或竖线上，曼哈顿距离就是另一个坐标的差的绝对值。只需检查紧邻的坐标组。同一坐标可能有多座城市，组内还要按名字排序。与查询城市重合时取前两个名字，就能排除自身后仍保留最小名字。

设有 n 座城市，名称比较按常数计。建索引时间 O(n log(n + 1))，单次查询平均时间 O(log(n + 1))，索引空间 O(n)，查询额外空间 O(1)。

## 伪代码

```text
按名称登记城市，另按相同 x、相同 y 分别建组
各组按另一坐标升序排序，坐标相同再按名字升序
若查不到城市就返回空字符串，否则分别在所属两组中查找
    二分找到与当前坐标相同的一段的起止边界
    若这一段至少有两座城市，只取该段开头的两个名字作候选
    否则分别取左、右最近坐标段中名字最小的一座，缺哪侧就略过哪侧
排除查询城市本身，选曼哈顿距离最小者，距离相同选名字字典序最小者
返回所选名称，没有候选时返回空字符串
```

## Solution

```java
import java.util.*;
import java.util.function.ToIntFunction;

class City {
    String name;
    int x, y;
    public City(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }
}

class CityMap {
    private final Map<String, City> byName = new HashMap<>();
    private final Map<Integer, List<City>> byX = new HashMap<>(), byY = new HashMap<>();

    public CityMap(String[] cities, int[] xCoordinates, int[] yCoordinates) {
        for (int i = 0; i < cities.length; i++) {
            City c = new City(cities[i], xCoordinates[i], yCoordinates[i]);
            byName.put(c.name, c);
            byX.computeIfAbsent(c.x, x -> new ArrayList<>()).add(c);
            byY.computeIfAbsent(c.y, y -> new ArrayList<>()).add(c);
        }
        for (List<City> row : byX.values()) {
            row.sort(Comparator.comparingInt((City c) -> c.y).thenComparing(c -> c.name));
        }
        for (List<City> column : byY.values()) {
            column.sort(Comparator.comparingInt((City c) -> c.x).thenComparing(c -> c.name));
        }
    }

    private int lowerBound(List<City> list, int value, ToIntFunction<City> coord) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (coord.applyAsInt(list.get(mid)) < value) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    public List<City> binarySearchClosest(List<City> list, int target, String direction) {
        ToIntFunction<City> coord = direction.equals("y") ? c -> c.y : c -> c.x;
        int first = lowerBound(list, target, coord);
        int past = lowerBound(list, target + 1, coord);
        List<City> result = new ArrayList<>();
        if (past - first >= 2) {
            result.add(list.get(first));
            result.add(list.get(first + 1));
        } else {
            if (first > 0) {
                int previous = coord.applyAsInt(list.get(first - 1));
                result.add(list.get(lowerBound(list, previous, coord)));
            }
            if (past < list.size()) result.add(list.get(past));
        }
        return result;
    }

    public String getNearestCity(String query) {
        City c = byName.get(query);
        if (c == null) return "";
        List<City> candidates = binarySearchClosest(byX.get(c.x), c.y, "y");
        candidates.addAll(binarySearchClosest(byY.get(c.y), c.x, "x"));
        return candidates.stream().filter(other -> other != c)
            .min(Comparator.comparingInt((City a) -> Math.abs(c.x - a.x) + Math.abs(c.y - a.y))
                           .thenComparing(a -> a.name))
            .map(a -> a.name).orElse("");
    }
}
```

## Signature

```java
public String getNearestCity(String query)
```

## Test cases

**Case 1**

```
# CityMap
Input:    arg0 = ["London", "Toronto", "Ajax", "York", "Bayshore", "Paris", "Leduc", "Chicago"]
Input:    arg1 = [0, 1, 2, 4, 5, 0, 1, 0]
Input:    arg2 = [1, 2, 5, 3, 4, 2, 0, 0]
Expected: null
# getNearestCity
Input:    query = "London"
Expected: "Chicago"
# getNearestCity
Input:    query = "Toronto"
Expected: "Paris"
# getNearestCity
Input:    query = "York"
Expected: ""
# getNearestCity
Input:    query = "Albert"
Expected: ""
```

**Case 2**

```
# CityMap
Input:    arg0 = ["A", "B", "C", "D", "E", "F"]
Input:    arg1 = [1, 3, 1, 2, 4, 8]
Input:    arg2 = [2, 1, 4, 3, 2, 8]
Expected: null
# getNearestCity
Input:    query = "A"
Expected: "C"
# getNearestCity
Input:    query = "B"
Expected: ""
# getNearestCity
Input:    query = "C"
Expected: "A"
# getNearestCity
Input:    query = "F"
Expected: ""
```

**Case 3**

```
# CityMap
Input:    arg0 = ["A", "B", "C", "D", "E", "F"]
Input:    arg1 = [0, 1, 4, 1, 2, 4]
Input:    arg2 = [2, 0, -1, 4, 3, 2]
Expected: null
# getNearestCity
Input:    query = "B"
Expected: "D"
# getNearestCity
Input:    query = "D"
Expected: "B"
# getNearestCity
Input:    query = "F"
Expected: "C"
# getNearestCity
Input:    query = "A"
Expected: "F"
```
