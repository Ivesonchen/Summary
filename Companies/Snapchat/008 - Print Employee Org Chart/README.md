# Print Employee Org Chart

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/691e0d9308ad7861624b5675/practice?questionId=691e0f0208ad7861624b5677 |

## Problem

A company maintains a list of employees, where each element contains three strings: the employee's unique ID, their direct manager's ID, and their name. The CEO is the **only** employee whose manager ID equals their own ID.

Your task is to generate the organisation chart as a hierarchical text structure. The output string should place each employee's name on a separate line, with a line break (`'\n'`) after each name except for the last employee. Every direct report must be indented by **four dashes** (`'-'`) more than their manager.

**Constraints:**

* There is exactly one CEO in the company.
* Every other employee reports to exactly one manager.
* All IDs are unique, and the input order may be arbitrary.
* 1 ≤ `employees.length` ≤ 10<sup>4</sup>

**Example 1:**

> **Input:** employees = [["8", "8", "Alice"], ["2", "8", "Bob"], ["3", "2", "Charlie"], ["4", "3", "David"], ["5", "4", "Eva"], ["6", "3", "Frank"], ["7", "8", "Grace"]]
> **Output:** "Alice\n----Bob\n--------Charlie\n----------------David\n----------------Eva\n------------Frank\n----Grace"
> **Explanation:** Alice is the CEO. Bob and Grace report directly to Alice. Bob manages Charlie, who manages David and Frank. David manages Eva. Each deeper level is indented by four dashes. The org chart is shown below:
>```
> Alice
> ----Bob
> --------Charlie
> ------------David
> ----------------Eva
> ------------Frank
> ----Grace
>```

**Example 2:**

> **Input:** employees = [["1", "1", "Alice"], ["2", "1", "Bob"], ["3", "2", "Charlie"]]
> **Output:** "Alice\n----Bob\n--------Charlie"
>  **Explanation:** The org chart is shown below:
> ```
> Alice
> ----Bob
> --------Charlie
> ```

**Example 3:**

> **Input:** employees = [["1", "1", "CEO"], ["2", "1", "Manager1"], ["3", "1", "Manager2"]]
> **Output:** "CEO\n----Manager1\n----Manager2"
> **Explanation:** The org chart is shown below:
>```
> CEO
> ----Manager1
> ----Manager2
> ```

## Signature

```java
public String printOrgChart(List<List<String>> employees)
```

## Test cases

**Case 1**

```
Input:    employees = [["8", "8", "Alice"], ["2", "8", "Bob"], ["3", "2", "Charlie"], ["4", "3", "David"], ["5", "4", "Eva"], ["6", "3", "Frank"], ["7", "8", "Grace"]]
Expected: "Alice\n----Bob\n--------Charlie\n------------David\n----------------Eva\n------------Frank\n----Grace"
```

**Case 2**

```
Input:    employees = [["1", "1", "Alice"], ["2", "1", "Bob"], ["3", "2", "Charlie"]]
Expected: "Alice\n----Bob\n--------Charlie"
```

**Case 3**

```
Input:    employees = [["1", "1", "CEO"], ["2", "1", "Manager1"], ["3", "1", "Manager2"]]
Expected: "CEO\n----Manager1\n----Manager2"
```

**Case 4**

```
Input:    employees = [["7", "4", "Eng1"], ["5", "2", "Dir2"], ["9", "5", "Eng3"], ["4", "2", "Dir1"], ["1", "1", "CEO"], ["8", "4", "Eng2"], ["2", "1", "VP1"], ["6", "3", "Dir3"], ["3", "1", "VP2"]]
Expected: "CEO\n----VP1\n--------Dir2\n------------Eng3\n--------Dir1\n------------Eng1\n------------Eng2\n----VP2\n--------Dir3"
```

**Case 5**

```
Input:    employees = [["1", "1", "SoloCEO"]]
Expected: "SoloCEO"
```

**Case 6**

```
Input:    employees = [["4", "3", "Level3"], ["6", "5", "Level5"], ["3", "2", "Level2"], ["5", "4", "Level4"], ["2", "1", "Level1"], ["1", "1", "Level0"]]
Expected: "Level0\n----Level1\n--------Level2\n------------Level3\n----------------Level4\n--------------------Level5"
```
