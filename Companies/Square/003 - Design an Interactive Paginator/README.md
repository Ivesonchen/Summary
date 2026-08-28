# Design an Interactive Paginator

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/69026c68d18315042523a912/practice?questionId=69026c73d18315042523a913 |

## Problem

You are designing a component for a data browser that requires interactive pagination. Your implementation must include a stateful class to manage the pagination state and a separate, stateless static method to render the UI string.

Implement the `Paginator` class:

* `Paginator(int totalPages, int visibleCount, int currentPage)` Initializes the paginator object.

    - `totalPages`: The total number of pages available (1-indexed).
    - `visibleCount`: The maximum number of page numbers to display in the rendered UI.
    - `currentPage`: The page that is currently active (1-indexed). 

* `String jump(int pageNumber)` Moves directly to the specified `pageNumber`. If `pageNumber` is outside the range `[1, totalPages]`, it is clamped to the nearest valid page. Returns the **newly rendered UI string** after the jump, following the rules below:
    - Page numbers are separated by a single space.
    - A left arrow and space (`"< "`) is prepended if the `currentPage` is greater than `1`.
    - A right arrow and space (`" >"`) is appended if the `currentPage` is less than `totalPages`.
    - The `currentPage` is marked with an asterisk (`'*'`).
    - The window always includes `currentPage` and is as **centered** as possible.
        - If `visibleCount` is even, the window will lean slightly left (i.e., `currentPage` will appear as the right-center element).
        - If the window would otherwise extend beyond page `1` or `totalPages`, shift the window fully to the left or right as needed.

* `String left()` Moves one page to the left if possible, and returns the newly rendered UI string. If already on the first page, it stays there and returns the UI string for the current page.

* `String right()` Moves one page to the right if possible, and returns the newly rendered UI string. If already at the last page, it stays there and returns the UI string for the current page.

**Constraints:**

* 1 ≤ `totalPages` ≤ 10<sup>5</sup>
* 1 ≤ `visibleCount` ≤ 1000
* 1 ≤ `currentPage`, `pageNumber` ≤ `totalPages`

**Example:**
> **Input:**
> ["Paginator", "left", "left", "right", "right", "jump"]
> [[10, 7, 5], [], [], [], [], [10]]
>
> **Output:**
> [null, "< 1 2 3 4\* 5 6 7 >", "< 1 2 3\* 4 5 6 7 >", "< 1 2 3 4\* 5 6 7 >", "< 2 3 4 5\* 6 7 8 >", "< 4 5 6 7 8 9 10\*"]
>
> **Explanation:**
>
> - `Paginator paginator = new Paginator(10, 7, 5);` // Current state: "< 2 3 4 5* 6 7 8 >"
> - `paginator.left();` // Returns "< 1 2 3 4\* 5 6 7 >", the current page moves to page 4, and window starts with page 1.
> - `paginator.left();` // Returns "< 1 2 3\* 4 5 6 7 >".
> - `paginator.right();` // Returns "< 1 2 3 4\* 5 6 7 >", the current page moves back to page 4.
> - `paginator.right();` // Returns "< 2 3 4 5\* 6 7 8 >".
> - `paginator.jump(10);` // Returns "< 4 5 6 7 8 9 10\*", since it jumps to page 10, window shows last 7 pages.

## Signature

```java
public String left()
public String right()
public String jump(int pageNumber)
```

## Test cases

**Case 1**

```
# Paginator
Input:    arg0 = 10
Input:    arg1 = 7
Input:    arg2 = 5
Expected: null
# left
Expected: "< 1 2 3 4* 5 6 7 >"
# left
Expected: "< 1 2 3* 4 5 6 7 >"
# right
Expected: "< 1 2 3 4* 5 6 7 >"
# right
Expected: "< 2 3 4 5* 6 7 8 >"
# jump
Input:    pageNumber = 10
Expected: "< 4 5 6 7 8 9 10*"
```

**Case 2**

```
# Paginator
Input:    arg0 = 5
Input:    arg1 = 5
Input:    arg2 = 1
Expected: null
# left
Expected: "1* 2 3 4 5 >"
# jump
Input:    pageNumber = 5
Expected: "< 1 2 3 4 5*"
# right
Expected: "< 1 2 3 4 5*"
```

**Case 3**

```
# Paginator
Input:    arg0 = 100
Input:    arg1 = 5
Input:    arg2 = 50
Expected: null
# jump
Input:    pageNumber = 1
Expected: "1* 2 3 4 5 >"
# jump
Input:    pageNumber = 100
Expected: "< 96 97 98 99 100*"
# jump
Input:    pageNumber = 3
Expected: "< 1 2 3* 4 5 >"
# jump
Input:    pageNumber = 99
Expected: "< 96 97 98 99* 100 >"
```

**Case 4**

```
# Paginator
Input:    arg0 = 1
Input:    arg1 = 5
Input:    arg2 = 1
Expected: null
# left
Expected: "1*"
# right
Expected: "1*"
# jump
Input:    pageNumber = 2
Expected: "1*"
```

**Case 5**

```
# Paginator
Input:    arg0 = 5
Input:    arg1 = 1
Input:    arg2 = 2
Expected: null
# left
Expected: "1* >"
# right
Expected: "< 2* >"
# right
Expected: "< 3* >"
# jump
Input:    pageNumber = 5
Expected: "< 5*"
```

**Case 6**

```
# Paginator
Input:    arg0 = 10
Input:    arg1 = 5
Input:    arg2 = 5
Expected: null
# jump
Input:    pageNumber = -2
Expected: "1* 2 3 4 5 >"
# left
Expected: "1* 2 3 4 5 >"
# jump
Input:    pageNumber = 999
Expected: "< 6 7 8 9 10*"
# right
Expected: "< 6 7 8 9 10*"
```

**Case 7**

```
# Paginator
Input:    arg0 = 10
Input:    arg1 = 4
Input:    arg2 = 4
Expected: null
# left
Expected: "< 1 2 3* 4 >"
# left
Expected: "< 1 2* 3 4 >"
# jump
Input:    pageNumber = 8
Expected: "< 6 7 8* 9 >"
# right
Expected: "< 7 8 9* 10 >"
# right
Expected: "< 7 8 9 10*"
# right
Expected: "< 7 8 9 10*"
```
