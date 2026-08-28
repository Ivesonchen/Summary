# Design a Spreadsheet with Formula Evaluation

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | GRAPH, DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69f789f030f41dfd539fc6bb/practice?questionId=69f78c6830f41dfd539fc6dc |

## Problem

*(This question is a variation of the LeetCode question [3484. Design Spreadsheet](https://leetcode.com/problems/design-spreadsheet/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design a simplified spreadsheet that supports a grid of cells addressed like a standard spreadsheet: columns labeled `A` through `Z` and rows numbered `1` through `100`. Each cell can hold a numeric value or a formula that references other cells.

Implement the `Spreadsheet` class:

- `Spreadsheet()`
  Initializes the spreadsheet grid. All cells default to the value `0.0`.

- `void setCell(String cell, String value)`
  Stores a value in the cell identified by `cell` (e.g., `"A1"`, `"Z100"`). 
  - `value` is either a **non-negative numeric string** (e.g., `"1"`, `"3.14"`) or a **formula string** beginning with `"="`.
  - A formula has the form `=<term><op><term>`, where each term is either a cell reference (e.g., `A1`) or a non-negative numeric literal, and `<op>` is one of `'+'`, `'-'`, `'*'`, `'/'` (e.g., `"=A1+5"`, `"=A1-C3"`).

- `double getCell(String cell)`
  Returns the current numeric value of `cell` as a `double`.
  - If `cell` has never been set, return `0.0`.
  - If `cell` stores a numeric value, return that value.
  - If `cell` stores a formula, resolve all referenced cells at the time of this call.
  - Values computed during one `getCell` call do not persist to future calls, so any `setCell` updates in between are reflected correctly.

**Constraints:**
- Column is a single uppercase letter `'A'`-`'Z'`.
- Row is an integer with 1 ≤ `row` ≤ 100.
- Formulas contain exactly two terms and one operator (`'+'`, `'-'`, `'*'`, `'/'`), with no whitespace.
- Formulas do not contain parentheses or nested expressions.
- Numeric strings and numeric literals are non-negative.
- Division by zero will not occur.
- It is guaranteed that the input contains no circular dependencies.

**Example:**

> **Input:**
> ["Spreadsheet", "setCell", "setCell", "setCell", "setCell", "setCell", "getCell", "setCell", "getCell", "getCell"]
> [[], ["B1", "3"], ["C1", "=B1+B1"], ["D1", "=C1+B1"], ["E1", "=C1\*B1"], ["F1", "=D1+E1"], ["F1"], ["B1", "4"], ["F1"], ["C1"]]
>
> **Output:**
> [null, null, null, null, null, null, 27.0, null, 44.0, 8.0]
>
> **Explanation:**
> - `Spreadsheet sheet = new Spreadsheet();`
> - `sheet.setCell("B1", "3");` // B1 stores the literal value 3.
> - `sheet.setCell("C1", "=B1+B1");` // C1 stores a formula depending on B1.
> - `sheet.setCell("D1", "=C1+B1");` // D1 stores a formula depending on C1 and B1.
> - `sheet.setCell("E1", "=C1*B1");` // E1 stores a formula depending on C1 and B1.
> - `sheet.setCell("F1", "=D1+E1");` // F1 stores a formula depending on D1 and E1.
> - `sheet.getCell("F1");` // Returns 27.0. C1 = 3 + 3 = 6, D1 = 6 + 3 = 9, E1 = 6 × 3 = 18, and F1 = 9 + 18 = 27. During this call, C1 is reachable through both D1 and E1, but it should be evaluated only once and reused.
> - `sheet.setCell("B1", "4");` // B1 is overwritten with the literal value 4.
> - `sheet.getCell("F1");` // Returns 44.0. The new call reflects the updated B1 value: C1 = 8, D1 = 12, E1 = 32, and F1 = 44.
> - `sheet.getCell("C1");` // Returns 8.0.

## Signature

```java
public void setCell(String cell, String value)
public double getCell(String cell)
```

## Test cases

**Case 1**

```
# Spreadsheet
Expected: null
# setCell
Input:    cell = "B1"
Input:    value = "3"
Expected: null
# setCell
Input:    cell = "C1"
Input:    value = "=B1+B1"
Expected: null
# setCell
Input:    cell = "D1"
Input:    value = "=C1+B1"
Expected: null
# setCell
Input:    cell = "E1"
Input:    value = "=C1*B1"
Expected: null
# setCell
Input:    cell = "F1"
Input:    value = "=D1+E1"
Expected: null
# getCell
Input:    cell = "F1"
Expected: 27
# setCell
Input:    cell = "B1"
Input:    value = "4"
Expected: null
# getCell
Input:    cell = "F1"
Expected: 44
# getCell
Input:    cell = "C1"
Expected: 8
```

**Case 2**

```
# Spreadsheet
Expected: null
# setCell
Input:    cell = "A1"
Input:    value = "10"
Expected: null
# setCell
Input:    cell = "B1"
Input:    value = "4"
Expected: null
# setCell
Input:    cell = "C1"
Input:    value = "=A1+B1"
Expected: null
# setCell
Input:    cell = "D1"
Input:    value = "=A1-B1"
Expected: null
# setCell
Input:    cell = "E1"
Input:    value = "=A1*B1"
Expected: null
# setCell
Input:    cell = "F1"
Input:    value = "=A1/B1"
Expected: null
# setCell
Input:    cell = "G1"
Input:    value = "=C1+D1"
Expected: null
# setCell
Input:    cell = "H1"
Input:    value = "=E1-F1"
Expected: null
# setCell
Input:    cell = "I1"
Input:    value = "=G1+H1"
Expected: null
# getCell
Input:    cell = "I1"
Expected: 57.5
```

**Case 3**

```
# Spreadsheet
Expected: null
# setCell
Input:    cell = "A1"
Input:    value = "1"
Expected: null
# setCell
Input:    cell = "B1"
Input:    value = "=A1+1"
Expected: null
# setCell
Input:    cell = "C1"
Input:    value = "=B1+1"
Expected: null
# setCell
Input:    cell = "D1"
Input:    value = "=C1+1"
Expected: null
# setCell
Input:    cell = "E1"
Input:    value = "=D1+1"
Expected: null
# getCell
Input:    cell = "E1"
Expected: 5
# setCell
Input:    cell = "C1"
Input:    value = "10"
Expected: null
# getCell
Input:    cell = "E1"
Expected: 12
# getCell
Input:    cell = "B1"
Expected: 2
```

**Case 4**

```
# Spreadsheet
Expected: null
# getCell
Input:    cell = "Z100"
Expected: 0
# setCell
Input:    cell = "A1"
Input:    value = "3.14"
Expected: null
# setCell
Input:    cell = "B1"
Input:    value = "=A1*2"
Expected: null
# setCell
Input:    cell = "C1"
Input:    value = "=B1+A1"
Expected: null
# setCell
Input:    cell = "D1"
Input:    value = "=2+3"
Expected: null
# setCell
Input:    cell = "E1"
Input:    value = "=Y50+5"
Expected: null
# getCell
Input:    cell = "B1"
Expected: 6.28
# getCell
Input:    cell = "C1"
Expected: 9.42
# getCell
Input:    cell = "D1"
Expected: 5
# getCell
Input:    cell = "E1"
Expected: 5
```

**Case 5**

```
# Spreadsheet
Expected: null
# setCell
Input:    cell = "A1"
Input:    value = "100"
Expected: null
# setCell
Input:    cell = "B1"
Input:    value = "25"
Expected: null
# setCell
Input:    cell = "C1"
Input:    value = "=A1/B1"
Expected: null
# setCell
Input:    cell = "D1"
Input:    value = "=C1-A1"
Expected: null
# setCell
Input:    cell = "F1"
Input:    value = "5"
Expected: null
# setCell
Input:    cell = "G1"
Input:    value = "=F1+F1"
Expected: null
# getCell
Input:    cell = "G1"
Expected: 10
# getCell
Input:    cell = "D1"
Expected: -96
# setCell
Input:    cell = "C1"
Input:    value = "0"
Expected: null
# getCell
Input:    cell = "C1"
Expected: 0
# getCell
Input:    cell = "D1"
Expected: -100
```
