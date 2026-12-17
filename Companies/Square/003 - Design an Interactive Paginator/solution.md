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

## 推荐算法

**移动时只改当前页，静态渲染时把居中窗口平移到有效范围**

先让当前页左边有 ⌊窗口宽度/2⌋ 个页码，偶数宽度时它就位于中间两格的右格。靠近首尾时只调整窗口起点，避免少显示页码。箭头由当前页能否移动决定，与窗口是否已经贴边无关。

设渲染文本长 L。初始化和修改页码本身用时 O(1)，每次渲染及包含渲染的移动操作时间 O(L)，持久状态空间 O(1)，构造结果需要 O(L) 空间。

## 伪代码

```text
初始化总页数、可见页数上限和当前页
跳转时把目标夹到 1 与总页数之间，向左或向右等同于跳到当前页减 1 或加 1
保存新页码，把三个数交给不修改状态的渲染方法
    取宽度 w 为总页数与可见上限的较小值
    将「当前页 − ⌊w/2⌋」限制在 1 到「总页数 − w + 1」之间，得到起点
    若当前页大于 1，先写左箭头 < 和一个空格
    从起点连续写 w 个页码，页码间用单个空格分隔，当前页数字后加 *
    若当前页小于总页数，追加一个空格和右箭头 >
返回渲染出的字符串
```

## Solution

```java
public class Paginator {
    private final int totalPages;
    private final int visibleCount;
    private int currentPage;

    public Paginator(int totalPages, int visibleCount, int currentPage) {
        this.totalPages = totalPages;
        this.visibleCount = visibleCount;
        this.currentPage = currentPage;
    }

    public String left() {
        return jump(currentPage - 1);
    }

    public String right() {
        return jump(currentPage + 1);
    }

    public String jump(int pageNumber) {
        currentPage = Math.max(1, Math.min(pageNumber, totalPages));
        return renderPagination();
    }

    public String renderPagination() {
        return renderPagination(totalPages, visibleCount, currentPage);
    }

    public static String renderPagination(int totalPages, int visibleCount, int currentPage) {
        int width = Math.min(totalPages, visibleCount);
        int start = Math.max(1, Math.min(currentPage - width / 2, totalPages - width + 1));
        StringBuilder result = new StringBuilder();
        if (currentPage > 1) {
            result.append("< ");
        }
        for (int page = start; page < start + width; page++) {
            if (page > start) {
                result.append(' ');
            }
            result.append(page);
            if (page == currentPage) {
                result.append('*');
            }
        }
        if (currentPage < totalPages) {
            result.append(" >");
        }
        return result.toString();
    }
}
```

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
