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

## 推荐算法

**按编号建直属下属表，用先序遍历保留同级输入顺序**

先看编号而不是姓名，员工编号等于主管编号的那一行标明了根，不能再把它连成自环。按用例 4，同级人员沿用他们在输入中的先后次序。用栈先输出主管再展开团队，即使下属记录先于主管出现也不影响层级。

设有 n 人、输出共 L 个字符，按定长编号计，平均时间 O(n + L)，索引和显式栈占 O(n) 辅助空间，文本占 O(L) 空间。

## 伪代码

```text
逐行登记员工编号与姓名
    本人和主管编号相同就记为最高主管，否则把员工编号追加到主管的下属表
把最高主管及层数 0 压栈
每次弹出一名员工和他的层数
    除第一行外先写换行符，然后每层写四个短横线，再写姓名
    从后往前把直属下属压入栈，层数比当前多 1
返回整张组织图，最后一行不加换行
```

## Solution

```java
import java.util.*;

public class Solution {
    private record Visit(String id, int level) {}

    public String printOrgChart(List<List<String>> employees) {
        Map<String, String> names = new HashMap<>();
        Map<String, List<String>> reports = new HashMap<>();
        String ceo = null;
        for (List<String> employee : employees) {
            String id = employee.get(0), manager = employee.get(1);
            names.put(id, employee.get(2));
            if (id.equals(manager)) {
                ceo = id;
            } else {
                reports.computeIfAbsent(manager, key -> new ArrayList<>()).add(id);
            }
        }

        Deque<Visit> stack = new ArrayDeque<>();
        stack.push(new Visit(ceo, 0));
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            Visit next = stack.pop();
            if (!result.isEmpty()) {
                result.append('\n');
            }
            result.append("----".repeat(next.level())).append(names.get(next.id()));
            List<String> team = reports.getOrDefault(next.id(), List.of());
            for (int i = team.size() - 1; i >= 0; i--) {
                stack.push(new Visit(team.get(i), next.level() + 1));
            }
        }
        return result.toString();
    }
}
```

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
