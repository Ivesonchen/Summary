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
