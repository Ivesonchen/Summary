# Company Role Assignment

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/696294908742114304441df1/practice?questionId=696294968742114304441df4 |

## Problem

A company manages associations between companies, contacts, and their roles. Each association is represented by three strings: `companyId`, `contactId`, and `role`.

You are given two lists:
- `existingAssociations`: associations currently in the system.
- `newAssociations`: a batch of new associations to validate.

For each item in `newAssociations`, validate in the given order using these rules:

1. **Duplicate Association:** If the exact same association (`companyId`, `contactId`, `role`) exists in `existingAssociations`, the new association is invalid. Failure reason: `"ALREADY_EXISTS"`
2. **Role Capacity Limit Per Company:** For each (`companyId`, `role`), there can be **at most** 5 distinct contacts with that role in the company, including all `existingAssociations` and all `newAssociations` already accepted in this batch. If adding the new association would exceed this limit, it is invalid. Failure reason: `"WOULD_EXCEED_LIMIT"`
3. **Role Limit Per Contact in a Company:** For each (`companyId`, `contactId`), a contact may hold **at most** 2 distinct roles in that company, counting both `existingAssociations` and new valid `newAssociations` in this batch. If adding the new association would exceed this limit, it is invalid. Failure reason: `"WOULD_EXCEED_LIMIT"`

A new association is considered valid only if it satisfies all validation rules. When processing the batch, valid new associations should be included when evaluating constraints for subsequent associations. Invalid associations should **not** be counted.

Return a list where the `$$i^{\text{th}}$$` entry represents the outcome of attempting to add the`$$i^{\text{th}}$$` new association to the existing group. If the association is valid, the result should be `"VALID"`; otherwise, provide the specific failure reason.

**Constraints:**
- 1 ≤ `existingAssociations.length` ≤ 10<sup>5</sup>
- 1 ≤ `newAssociations.length` ≤ 10<sup>5</sup>
- All input strings are non-empty.

**Example 1:**
> **Input:** existingAssociations = [["1", "A", "Engineer"]], newAssociations = [["1", "A", "Engineer"], ["1", "A", "Manager"]]
> **Output:** ["ALREADY_EXISTS", "VALID"]
> **Explanation:** The first new association duplicates an existing one, so it is invalid ("ALREADY_EXISTS"). The second gives A a new role in the company, which is valid.

**Example 2:**
> **Input:** existingAssociations = [["1", "A", "Dev"], ["1", "B", "Dev"], ["1", "C", "Dev"], ["1", "D", "Dev"], ["1", "E", "Dev"]], newAssociations = [["1", "F", "Dev"]]
> **Output:** ["WOULD_EXCEED_LIMIT"]

**Example 3:**
> **Input:** existingAssociations = [["1", "A", "Engineer"], ["1", "A", "Manager"]], newAssociations = [["1", "A", "Director"]]
> **Output:** ["WOULD_EXCEED_LIMIT"]

## 推荐算法

**用两张按公司分开的集合表逐条校验角色分配**

一个角色有哪些联系人、一个联系人有哪些角色，分别决定两种限额。先查重复，再查容量，才能在名额已满时仍给重复项正确的原因。键保留两个独立字段，不拼接字符串，避免编号中含下划线时混淆不同公司。

已有 n 条关系，新批次有 m 条。按字段长度有界计，建表平均时间 O(n)，每条校验平均时间 O(1)，总时间和空间均为 O(n + m)。

## 伪代码

```text
从已有关系建立两张表，分别按「公司、角色」收集联系人，按「公司、联系人」收集角色
按输入顺序处理每条新关系，找到它对应的两个集合
    若这个角色已有此人，记录 ALREADY_EXISTS
    否则若该角色已有 5 人，或此人在该公司已有 2 个角色，记录 WOULD_EXCEED_LIMIT
    否则记录 VALID，并立即将联系人和角色分别加入两个集合
    失败项不占名额，后续条目只看原有和已接受的关系
按原顺序返回每条关系的判定
```

## Solution

```java
import java.util.*;

class Solution {
    private record CompanyRole(String company, String role) {}
    private record CompanyContact(String company, String contact) {}

    public List<String> validateAssociations(List<List<String>> existingAssociations,
                                             List<List<String>> newAssociations) {
        Map<CompanyRole, Set<String>> contacts = new HashMap<>();
        Map<CompanyContact, Set<String>> roles = new HashMap<>();
        for (List<String> row : existingAssociations) {
            String company = row.get(0), contact = row.get(1), role = row.get(2);
            contacts.computeIfAbsent(new CompanyRole(company, role), k -> new HashSet<>()).add(contact);
            roles.computeIfAbsent(new CompanyContact(company, contact), k -> new HashSet<>()).add(role);
        }
        List<String> result = new ArrayList<>();
        for (List<String> row : newAssociations) {
            String company = row.get(0), contact = row.get(1), role = row.get(2);
            CompanyRole group = new CompanyRole(company, role);
            CompanyContact person = new CompanyContact(company, contact);
            Set<String> members = contacts.getOrDefault(group, Set.of());
            Set<String> assigned = roles.getOrDefault(person, Set.of());
            if (members.contains(contact)) {
                result.add("ALREADY_EXISTS");
            } else if (members.size() >= 5 || assigned.size() >= 2) {
                result.add("WOULD_EXCEED_LIMIT");
            } else {
                contacts.computeIfAbsent(group, k -> new HashSet<>()).add(contact);
                roles.computeIfAbsent(person, k -> new HashSet<>()).add(role);
                result.add("VALID");
            }
        }
        return result;
    }
}
```

## Signature

```java
public List<String> validateAssociations(List<List<String>> existingAssociations, List<List<String>> newAssociations)
```

## Test cases

**Case 1**

```
Input:    existingAssociations = [["1", "A", "Engineer"]]
Input:    newAssociations = [["1", "A", "Engineer"], ["1", "A", "Manager"]]
Expected: ["ALREADY_EXISTS", "VALID"]
```

**Case 2**

```
Input:    existingAssociations = [["1", "A", "Dev"], ["1", "B", "Dev"], ["1", "C", "Dev"], ["1", "D", "Dev"], ["1", "E", "Dev"]]
Input:    newAssociations = [["1", "F", "Dev"]]
Expected: ["WOULD_EXCEED_LIMIT"]
```

**Case 3**

```
Input:    existingAssociations = [["1", "A", "Engineer"], ["1", "A", "Manager"]]
Input:    newAssociations = [["1", "A", "Director"]]
Expected: ["WOULD_EXCEED_LIMIT"]
```

**Case 4**

```
Input:    existingAssociations = [["1", "A", "Dev"], ["1", "B", "Dev"], ["1", "C", "Dev"], ["1", "D", "Dev"]]
Input:    newAssociations = [["1", "E", "Dev"], ["1", "F", "Dev"], ["1", "E", "Manager"], ["1", "A", "Manager"]]
Expected: ["VALID", "WOULD_EXCEED_LIMIT", "VALID", "VALID"]
```

**Case 5**

```
Input:    existingAssociations = [["1", "A", "Dev"], ["1", "B", "Dev"], ["2", "A", "Manager"], ["2", "B", "Manager"], ["2", "C", "Manager"], ["2", "D", "Manager"], ["2", "E", "Manager"]]
Input:    newAssociations = [["1", "C", "Dev"], ["1", "D", "Dev"], ["1", "E", "Dev"], ["2", "F", "Manager"], ["2", "A", "Dev"], ["2", "A", "Director"]]
Expected: ["VALID", "VALID", "VALID", "WOULD_EXCEED_LIMIT", "VALID", "WOULD_EXCEED_LIMIT"]
```

**Case 6**

```
Input:    existingAssociations = []
Input:    newAssociations = [["1", "A", "Dev"], ["1", "A", "Manager"], ["1", "B", "Dev"]]
Expected: ["VALID", "VALID", "VALID"]
```

**Case 7**

```
Input:    existingAssociations = [["1", "A", "Dev"], ["1", "B", "Dev"], ["1", "C", "Dev"], ["1", "D", "Dev"]]
Input:    newAssociations = [["1", "A", "Manager"], ["1", "E", "Dev"], ["1", "A", "Dev"]]
Expected: ["VALID", "VALID", "ALREADY_EXISTS"]
```
