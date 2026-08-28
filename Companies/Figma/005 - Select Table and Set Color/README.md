# Select Table and Set Color

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d17a8217b72775cc49bfdf/practice?questionId=69d17a8817b72775cc49bfe0 |

## Problem

In FigJam, you can create tables in your file. These tables can be edited by selecting a subset of cells and setting a color property on the entire selection. 

Design a `Table` class that supports creating a table with a given number of rows and columns, selecting the entire table, a single row, or a single cell, setting a color on the current selection, and querying the color of any cell. 

You may assume all cells initially have an **empty** color `""`. Only one selection can be active at a time. A new `select*` function call always replaces the previous selection.

Implement the `Table` class:
- `Table(int numRows, int numColumns)` Initializes a table with `numRows` rows and `numColumns` columns. All cells start with empty color `""`.
- `void selectTable()` Selects the entire table.  
- `void selectRow(int rowIndex)` Selects all cells in the row at index `rowIndex`.
- `void selectCell(int rowIndex, int columnIndex)` Selects the single cell at position (`rowIndex`, `columnIndex`).
- `String getColor(int rowIndex, int columnIndex)` Returns the current color of the cell at position (`rowIndex`, `columnIndex`).
- `void setColorOnSelection(String color)` Sets the given `color` on every cell in the current selection.

**Constraints:**
- 1 ≤ `numRows`, `numColumns` ≤ 1000
- 0 ≤ `rowIndex` < `numRows`
- 0 ≤ `columnIndex` < `numColumns`
- `color` is a non-null string
- A selection must be made before calling `setColorOnSelection`
- Only one selection is active at a time; any `select*` call replaces the previous selection
- Total number of method calls will not exceed `$$10^5$$`

**Example 1:**

> **Input:**
> ["Table", "selectTable", "setColorOnSelection", "getColor", "selectCell", "setColorOnSelection", "getColor", "getColor"]
> [[2, 3], [], ["red"], [0, 0], [0, 0], ["blue"], [0, 0], [0, 1]]
>
> **Output:**
> [null, null, null, "red", null, null, "blue", "red"]
>
> **Explanation:**
> - `Table table = new Table(2, 3);` 
> - `table.selectTable();` // Selects the entire table (all 6 cells).
> - `table.setColorOnSelection("red");` // Sets all 6 cells to "red".
> - `table.getColor(0, 0);` // Returns "red". Cell (0, 0) was colored by the table-wide selection.
> - `table.selectCell(0, 0);` // Selects only cell (0, 0). Replaces the previous table selection.
> - `table.setColorOnSelection("blue");` // Sets cell (0, 0) to "blue". All other cells remain "red".
> - `table.getColor(0, 0);` // Returns "blue".
> - `table.getColor(0, 1);` // Returns "red". Only cell (0, 0) was changed.

## Signature

```java
public void selectTable()
public void selectRow(int rowIndex)
public void selectCell(int rowIndex, int columnIndex)
public String getColor(int rowIndex, int columnIndex)
public void setColorOnSelection(String color)
```

## Test cases

**Case 1**

```
# Table
Input:    arg0 = 2
Input:    arg1 = 3
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: ""
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 2
Expected: ""
# selectTable
Expected: null
# setColorOnSelection
Input:    color = "red"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "red"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 2
Expected: "red"
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "blue"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "blue"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "red"
# selectRow
Input:    rowIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "blue"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "blue"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "blue"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 2
Expected: "blue"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 0
Expected: "red"
```

**Case 2**

```
# Table
Input:    arg0 = 2
Input:    arg1 = 3
Expected: null
# selectTable
Expected: null
# setColorOnSelection
Input:    color = "red"
Expected: null
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 2
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "green"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "green"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 2
Expected: "green"
# selectRow
Input:    rowIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "blue"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "blue"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "blue"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 2
Expected: "blue"
```

**Case 3**

```
# Table
Input:    arg0 = 3
Input:    arg1 = 2
Expected: null
# selectTable
Expected: null
# setColorOnSelection
Input:    color = "white"
Expected: null
# selectRow
Input:    rowIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "red"
Expected: null
# selectRow
Input:    rowIndex = 2
Expected: null
# setColorOnSelection
Input:    color = "blue"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "red"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "red"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 0
Expected: "white"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 1
Expected: "white"
# getColor
Input:    rowIndex = 2
Input:    columnIndex = 0
Expected: "blue"
# getColor
Input:    rowIndex = 2
Input:    columnIndex = 1
Expected: "blue"
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: null
# setColorOnSelection
Input:    color = "yellow"
Expected: null
# selectCell
Input:    rowIndex = 2
Input:    columnIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "yellow"
# getColor
Input:    rowIndex = 2
Input:    columnIndex = 0
Expected: "green"
# selectRow
Input:    rowIndex = 1
Expected: null
# setColorOnSelection
Input:    color = "purple"
Expected: null
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 0
Expected: "purple"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 1
Expected: "purple"
```

**Case 4**

```
# Table
Input:    arg0 = 1
Input:    arg1 = 1
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: ""
# selectTable
Expected: null
# setColorOnSelection
Input:    color = "red"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "red"
# selectRow
Input:    rowIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "blue"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "blue"
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "green"
# selectTable
Expected: null
# setColorOnSelection
Input:    color = "yellow"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "yellow"
```

**Case 5**

```
# Table
Input:    arg0 = 2
Input:    arg1 = 2
Expected: null
# selectTable
Expected: null
# setColorOnSelection
Input:    color = "red"
Expected: null
# selectCell
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: null
# selectRow
Input:    rowIndex = 1
Expected: null
# selectCell
Input:    rowIndex = 1
Input:    columnIndex = 1
Expected: null
# setColorOnSelection
Input:    color = "blue"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "red"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "red"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 0
Expected: "red"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 1
Expected: "blue"
# selectRow
Input:    rowIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# selectRow
Input:    rowIndex = 0
Expected: null
# setColorOnSelection
Input:    color = "green"
Expected: null
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 0
Expected: "green"
# getColor
Input:    rowIndex = 0
Input:    columnIndex = 1
Expected: "green"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 0
Expected: "red"
# getColor
Input:    rowIndex = 1
Input:    columnIndex = 1
Expected: "blue"
```
