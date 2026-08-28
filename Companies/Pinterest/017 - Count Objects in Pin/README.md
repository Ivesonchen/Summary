# Count Objects in Pin

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/681babe1a73bd75b806cb97a/practice?questionId=681bafaba73bd75b806cb981 |

## Problem

A pin grid is a 2D grid of pixels depicting a visual scene. Some regions on the grid form identifiable objects, such as accessories or clothing. An object is defined as a group of connected pixels (represented as `'*'`), while background pixels (represented as `'_'`) are not part of any object.

You are asked to identify all objects on a pin grid. And you are not given explicit information about which pixels belong to which object. Instead, you have access to a black-box API:

```java
boolean isSameObject(Pixel p1, Pixel p2)
```

This function returns `true` if and only if both `p1` and `p2` are part of the **same object** in the grid. It returns `false` if they belong to different objects, or if either pixel is part of the background.

Your task is to implement a method that determines how many distinct objects exist in the grid:

```java
int countObjects(Pixel[][] grid)
```

**Constraints:**
* You can only determine pixel relationships by calling `isSameObject()`.
* `$$1 ≤ $$` `grid.length`, `grid[0].length` `$$ ≤ 10⁴$$`

**Example:**
> **Input:** grid = [["\_","\*","\*","\*","\_"],
&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp;&nbsp; ["\_","\_","\*","\*","\_"],
&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp;&nbsp; ["\_","\_","\*","\*","\_"],
&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;["\_","\*","\*","\_","\_"]]
> **Output:** 3
> **Explanation:** The relationships among the hidden objects are shown below. By calling the `isSameObject()` function, you can identify three connected components in total, labeled as "X", "Y", and "Z" for clarity.
> <img src="https://res.cloudinary.com/algro/image/upload/v1748281491/production/post/681babe1a73bd75b806cb97a/s6ewp9l4ruzmjmsefmxi.png" alt="" height="200" width="200" />

## Test cases

**Case 1**

```
Input:    arg0 = [["X", "X", "X", "_", "_"], ["_", "Y", "Y", "_", "_"], ["Z", "Z", "_", "_", "_"]]
Expected: 3
```

**Case 2**

```
Input:    arg0 = [["_", "_"], ["_", "_"]]
Expected: 0
```

**Case 3**

```
Input:    arg0 = [["A", "A", "A"], ["A", "_", "A"], ["A", "A", "A"]]
Expected: 1
```

**Case 4**

```
Input:    arg0 = [["X", "_", "Y", "Y"], ["X", "_", "_", "Y"], ["X", "Z", "_", "W"], ["_", "Z", "W", "W"]]
Expected: 4
```

**Case 5**

```
Input:    arg0 = [["A", "_", "B", "_", "C"], ["_", "_", "_", "_", "_"], ["D", "_", "_", "_", "E"]]
Expected: 5
```
