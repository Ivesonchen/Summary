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
