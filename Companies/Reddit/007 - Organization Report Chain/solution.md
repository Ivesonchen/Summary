# Organization Report Chain

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/6941cebce79fe20cf9ff443e/practice?questionId=6941d017e79fe20cf9ff443f |

## Problem

A company's reporting structure is described as a list `relationships`, where each element is a list of strings. The first string represents a manager, and the remaining strings are that manager's **direct reports**. Each employee name is unique, and there is exactly **one** top-level manager who does not report to anyone.

Write a function that prints the **complete organizational hierarchy** following the rules below:

* The top-level manager is printed on its own line with **no indentation**.
* Every direct report is indented by **exactly four dots** (`"...."`) more than their manager.
* The indentation depth equals the number of levels below the top-level manager.
* All direct reports under the same manager must be printed in **alphabetical order**.
* Each employee appears **exactly once** in the output, even if they only appear as a manager or only as a subordinate.

The input parameter `relationships` is a list of lists, where each inner list contains a manager followed by one or more direct reports.

The final result must be returned as a **single string**, with each employee on its own line separated by a newline character (`'\n'`). There should be **no trailing newline** after the last line.

**Constraints:**

* All names in `relationships` are non-empty and unique.
* There is exactly one top-level manager.
* `$$1$$` ≤ `relationships.length` ≤ `$$10^4$$`
* Each `relationships[i]` contains at least one string (the manager), and possibly multiple direct reports.

**Example 1:**

> **Input:** relationships = [["a", "b", "c"], ["b", "d"], ["d", "e"]]
> **Output:** "a\n....b\n........d\n............e\n....c"
> **Explanation:** The hierarchy is shown below:
> ```
> a
> ....b
> ........d
> ............e
> ....c
> ```
> * "a" is the top-level manager.
> * "b" and "c" report directly to "a" and are printed alphabetically.
> * "d" reports to "b", and "e" reports to "d".
>

**Example 2:**

> **Input:** relationships = [["ceo", "vp1", "vp2"], ["vp1", "mgr1", "mgr2"], ["vp2", "mgr3"]]
>
> **Output:** "ceo\n....vp1\n........mgr1\n........mgr2\n....vp2\n........mgr3"
> **Explanation:** The hierarchy is shown below:
> ```
> ceo
> ....vp1
> ........mgr1
> ........mgr2
> ....vp2
> ........mgr3
> ```

**Example 3:**

> **Input:** relationships = [["ceo", "cto", "cfo", "coo"], ["cto", "vp_eng", "vp_product"], ["cfo", "vp_finance", "vp_accounting"], ["vp_eng", "eng1", "eng2", "eng3"], ["vp_product", "pm1", "pm2"], ["eng1", "junior1", "junior2"]]
>
> **Output:** "ceo\n....cfo\n........vp_accounting\n........vp_finance\n....coo\n....cto\n........vp_eng\n............eng1\n................junior1\n................junior2\n............eng2\n............eng3\n........vp_product\n............pm1\n............pm2"
> **Explanation:** The hierarchy is shown below:
>```
> ceo
> ....cfo
> ........vp_accounting
> ........vp_finance
> ....coo
> ....cto
> ........vp_eng
> ............eng1
> ................junior1
> ................junior2
> ............eng2
> ............eng3
> ........vp_product
> ............pm1
> ............pm2
>```

## 推荐算法

**用下属集合找根，按字母序做迭代先序遍历**

唯一没有作为下属出现过的人就是最高主管。输出某个主管后要先写完第一名下属的整个团队，才能写第二名下属。把直属下属逆序压栈，就能按正序访问各个团队，长汇报链也不会耗尽递归栈。

设有 n 名员工、输出长 L，按定长姓名计，平均时间 O(n log n + L)，索引和栈占 O(n) 空间，文本占 O(L) 空间。链状组织的缩进本身就可能有 O(n²) 个字符。

## 伪代码

```text
为每个姓名建立直属下属列表，同时收集所有当过下属的姓名
按字母序排好每份下属列表，找到唯一不在下属集合中的员工
把这名员工和深度 0 放入栈，没有员工则返回空串
只要栈非空，取出栈顶的姓名和深度
    若已有输出，先写一个换行符
    每层深度写四个点，再写姓名
    将直属下属按逆字母序连同深度加 1 的结果压栈
返回全文，最后一行末尾不补换行
```

## Solution

```java
import java.util.*;

public class Solution {
    private record Employee(String name, int depth) {}

    public String printOrganization(List<List<String>> relationships) {
        if (relationships == null || relationships.isEmpty()) {
            return "";
        }
        Map<String, List<String>> reports = new HashMap<>();
        Set<String> subordinates = new HashSet<>();
        for (List<String> row : relationships) {
            String manager = row.get(0);
            List<String> team = reports.computeIfAbsent(manager, key -> new ArrayList<>());
            for (String child : row.subList(1, row.size())) {
                team.add(child);
                subordinates.add(child);
                reports.computeIfAbsent(child, key -> new ArrayList<>());
            }
        }

        Deque<Employee> stack = new ArrayDeque<>();
        for (var entry : reports.entrySet()) {
            Collections.sort(entry.getValue());
            if (!subordinates.contains(entry.getKey())) {
                stack.push(new Employee(entry.getKey(), 0));
            }
        }

        StringBuilder chart = new StringBuilder();
        while (!stack.isEmpty()) {
            Employee person = stack.pop();
            if (!chart.isEmpty()) {
                chart.append('\n');
            }
            chart.append("....".repeat(person.depth())).append(person.name());
            List<String> team = reports.get(person.name());
            for (int i = team.size() - 1; i >= 0; i--) {
                stack.push(new Employee(team.get(i), person.depth() + 1));
            }
        }
        return chart.toString();
    }
}
```

## Signature

```java
public String printOrganization(List<List<String>> relationships)
```

## Test cases

**Case 1**

```
Input:    relationships = [["a", "b", "c"], ["b", "d"], ["d", "e"]]
Expected: "a\n....b\n........d\n............e\n....c"
```

**Case 2**

```
Input:    relationships = [["ceo", "vp1", "vp2"], ["vp1", "mgr1", "mgr2"], ["vp2", "mgr3"]]
Expected: "ceo\n....vp1\n........mgr1\n........mgr2\n....vp2\n........mgr3"
```

**Case 3**

```
Input:    relationships = [["ceo", "cto", "cfo", "coo"], ["cto", "vp_eng", "vp_product"], ["cfo", "vp_finance", "vp_accounting"], ["vp_eng", "eng1", "eng2", "eng3"], ["vp_product", "pm1", "pm2"], ["eng1", "junior1", "junior2"]]
Expected: "ceo\n....cfo\n........vp_accounting\n........vp_finance\n....coo\n....cto\n........vp_eng\n............eng1\n................junior1\n................junior2\n............eng2\n............eng3\n........vp_product\n............pm1\n............pm2"
```

**Case 4**

```
Input:    relationships = [["level1", "level2"], ["level2", "level3"], ["level3", "level4"], ["level4", "level5"], ["level5", "level6"]]
Expected: "level1\n....level2\n........level3\n............level4\n................level5\n....................level6"
```

**Case 5**

```
Input:    relationships = [["alice"]]
Expected: "alice"
```

**Case 6**

```
Input:    relationships = [["manager", "zoe", "alice", "mike", "bob"], ["alice", "charlie", "adam"]]
Expected: "manager\n....alice\n........adam\n........charlie\n....bob\n....mike\n....zoe"
```
