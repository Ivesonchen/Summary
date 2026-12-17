# Find Lowest Common Manager

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | RECURSION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67cb45939db31a8671abf92b/practice?questionId=67cb459e9db31a8671abf92c |

## Problem

*(This question is a variation of the LeetCode question [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/). If you haven't completed that question yet, it is recommended to solve it first.)*

A company hierarchy is represented by a **n-ary** tree-like structure, where each employee is represented by the `Employee` class. Each employee has a unique name and a list of direct reports. The hierarchy is structured as a tree with the root representing the top-level executive.

Given the root of the company hierarchy and two employee nodes, find the **lowest common manager (LCM)** of them. The LCM is defined as the deepest employee node in the hierarchy that has both employee descendants (a node can be a descendant of itself).

Implement the `Company` class with the following method:
- `Company(Employee root)` Initialize the company hierarchy with the root employee.
- `Employee findLowestCommonManager(Employee emp1, Employee emp2)`. Returns the lowest common manager (LCM) of two given employees.

**Example:**
> **Input:**
>   ```
>                     CEO
>                  /        \
>                 VP1       VP2
>               /     \
>          Manager1  Manager2
>             |         |
>           Lead1      Lead2
>             |          |
>          Engineer1  Engineer2
>   ```
> [["CEO"], ["Engineer1", "Engineer2"], ["Engineer1", "Manager2"], ["Lead1", "VP2"]]
>["Company", "findLowestCommonManager", "findLowestCommonManager", "findLowestCommonManager"]
> **Output:**
> [null, "VP1", "VP1", "CEO"]
> **Explanation:**
> - `Company company = new Company()；`
> - `company.findLowestCommonManager(Engineer1, Engineer2);` // Return "VP1". The search explores from "CEO" downward. The first time it finds "Engineer1" in "Manager1"’s branch, then "Engineer2" in "Manager2"’s branch, so their closest manager is "VP1".
> - `company.findLowestCommonManager(Engineer1, Manager2);` // Return "VP1".
> - `company.findLowestCommonManager(Lead1, VP2);` // Return "CEO".

## 推荐算法

**在多叉组织树中向上汇报命中的分支**

如果两个目标在不同的直属分支里，它们第一次汇合的地方就是最低共同经理。若只有一个分支有结果，就把下面找到的人继续向上交。本人也可以是自己的上级候选，所以走到任一目标时可以直接返回该人。

设有 n 名员工、树高 h，且两名目标都在树中。最坏时间 O(n)，递归栈空间 O(h)。

## 伪代码

```text
从组织根节点开始查找两名目标
    访问空节点就返回空，当前员工是任一目标就返回本人
    分别向每个直属下级的团队递归询问
    如果有两个不同的团队返回非空结果，立刻返回当前员工
    只有一个团队命中则转交它的结果，全部没有命中就返回空
根节点收到的最终结果是最低共同经理
```

## Solution

```java
import java.util.*;

class Employee {
    String name;
    List<Employee> reports;

    Employee(String name) {
        this.name = name;
        this.reports = new ArrayList<>();
    }
}

public class Company {
    private Employee root;

    public Company(Employee root) {
        this.root = root;

    }

    public Employee findLowestCommonManager(Employee emp1, Employee emp2) {
        return helper(this.root, emp1, emp2);
    }

    public Employee helper(Employee root, Employee emp1, Employee emp2){
        if (root == null)
            return null;
        if (root == emp1 || root == emp2)
            return root;

        int foundCount = 0;
        Employee tempManager = null;

        for (Employee report : root.reports) {
            Employee manager = helper(report, emp1, emp2);
            if (manager != null) {
                foundCount++;
                if (foundCount == 2) {
                    return root;
                }
                tempManager = manager;
            }
        }

        return tempManager;
    }

    public static void main(String[] args) {
        testCase1();
        testCase2();
        testCase3();
    }

    private static void testCase1() {
        //             CEO
        //         /        \
        //        VP1       VP2
        //      /     \
        // Manager1  Manager2
        //    |         |
        //  Lead1      Lead2
        //    |          |
        // Engineer1  Engineer2

        Employee ceo = new Employee("CEO");
        Employee vp1 = new Employee("VP1");
        Employee vp2 = new Employee("VP2");
        Employee manager1 = new Employee("Manager1");
        Employee manager2 = new Employee("Manager2");
        Employee lead1 = new Employee("Lead1");
        Employee lead2 = new Employee("Lead2");
        Employee engineer1 = new Employee("Engineer1");
        Employee engineer2 = new Employee("Engineer2");
        ceo.reports.add(vp1);
        ceo.reports.add(vp2);
        vp1.reports.add(manager1);
        vp1.reports.add(manager2);
        manager1.reports.add(lead1);
        manager2.reports.add(lead2);
        lead1.reports.add(engineer1);
        lead2.reports.add(engineer2);

        System.out.println("========== Test Case 1 ==========");
        Company company = new Company(ceo);
        System.out.println("LCM of Engineer1 and Engineer2: " +
                company.findLowestCommonManager(engineer1, engineer2).name); // Expected output: VP1
        System.out.println("LCM of Engineer1 and Manager2: " +
                company.findLowestCommonManager(engineer1, manager2).name); // Expected output: VP1
        System.out.println("LCM of Lead1 and VP2: " +
                company.findLowestCommonManager(lead1, vp2).name); // Expected output: CEO
    }

    private static void testCase2() {
        /*
                      Director
                    /    |    \
                  PM1   PM2   PM3
                 /  \    |    /  \
               TL1  TL2 TL3  TL4  TL5
              / |   |    |    |   / \
            D1  D2  D3   D4   D5  D6  D7
        */

        Employee director = new Employee("Director");
        Employee pm1 = new Employee("PM1");
        Employee pm2 = new Employee("PM2");
        Employee pm3 = new Employee("PM3");
        Employee tl1 = new Employee("TL1");
        Employee tl2 = new Employee("TL2");
        Employee tl3 = new Employee("TL3");
        Employee tl4 = new Employee("TL4");
        Employee tl5 = new Employee("TL5");
        Employee dev1 = new Employee("Dev1");
        Employee dev2 = new Employee("Dev2");
        Employee dev3 = new Employee("Dev3");
        Employee dev4 = new Employee("Dev4");
        Employee dev5 = new Employee("Dev5");
        Employee dev6 = new Employee("Dev6");
        Employee dev7 = new Employee("Dev7");
        director.reports.add(pm1);
        director.reports.add(pm2);
        director.reports.add(pm3);
        pm1.reports.add(tl1);
        pm1.reports.add(tl2);
        pm2.reports.add(tl3);
        pm3.reports.add(tl4);
        pm3.reports.add(tl5);
        tl1.reports.add(dev1);
        tl1.reports.add(dev2);
        tl2.reports.add(dev3);
        tl3.reports.add(dev4);
        tl4.reports.add(dev5);
        tl5.reports.add(dev6);
        tl5.reports.add(dev7);

        System.out.println("========== Test Case 2 ==========");
        Company company = new Company(director);
        System.out.println("LCM of Dev1 and Dev3: " +
                company.findLowestCommonManager(dev1, dev3).name); // Expected: PM1
        System.out.println("LCM of Dev2 and Dev4: " +
                company.findLowestCommonManager(dev2, dev4).name); // Expected: Director
        System.out.println("LCM of Dev6 and Dev7: " +
                company.findLowestCommonManager(dev6, dev7).name); // Expected: TL5
        System.out.println("LCM of TL1 and PM3: " +
                company.findLowestCommonManager(tl1, pm3).name); // Expected: Director
    }

    private static void testCase3() {
        /*
                        CTO
                        /  \
                      VP1   VP2
                     /     /   \
                    D1    D2    D3
                   / \   / \   / | \
                  A1 A2 B1 B2 C1 C2 C3
                  |      |     \
                 AA1    BB1    CC1
                  |      |       \
                 AAA1   BBB1     CCC1
        */

        Employee cto = new Employee("CTO");
        Employee vp1 = new Employee("VP1");
        Employee vp2 = new Employee("VP2");
        Employee d1 = new Employee("D1");
        Employee d2 = new Employee("D2");
        Employee d3 = new Employee("D3");
        Employee a1 = new Employee("A1");
        Employee a2 = new Employee("A2");
        Employee b1 = new Employee("B1");
        Employee b2 = new Employee("B2");
        Employee c1 = new Employee("C1");
        Employee c2 = new Employee("C2");
        Employee c3 = new Employee("C3");
        Employee aa1 = new Employee("AA1");
        Employee bb1 = new Employee("BB1");
        Employee cc1 = new Employee("CC1");
        Employee aaa1 = new Employee("AAA1");
        Employee bbb1 = new Employee("BBB1");
        Employee ccc1 = new Employee("CCC1");
        cto.reports.add(vp1);
        cto.reports.add(vp2);
        vp1.reports.add(d1);
        vp2.reports.add(d2);
        vp2.reports.add(d3);
        d1.reports.add(a1);
        d1.reports.add(a2);
        d2.reports.add(b1);
        d2.reports.add(b2);
        d3.reports.add(c1);
        d3.reports.add(c2);
        d3.reports.add(c3);
        a1.reports.add(aa1);
        b2.reports.add(bb1);
        c3.reports.add(cc1);
        aa1.reports.add(aaa1);
        bb1.reports.add(bbb1);
        cc1.reports.add(ccc1);

        System.out.println("========== Test Case 3 ==========");
        Company company = new Company(cto);
        System.out.println("LCM of AAA1 and BBB1: " + company.findLowestCommonManager(aaa1, bbb1).name); // Expected:  CTO
        System.out.println("LCM of AAA1 and A2: " + company.findLowestCommonManager(aaa1, a2).name); // Expected: D1
        System.out.println("LCM of BBB1 and CCC1: " + company.findLowestCommonManager(bbb1, ccc1).name); // Expected: VP2
        System.out.println("LCM of C1 and C3: " + company.findLowestCommonManager(c1, c3).name); // Expected: D3
        System.out.println("LCM of D1 and VP2: " + company.findLowestCommonManager(d1, vp2).name); // Expected: CTO
    }
}
```
