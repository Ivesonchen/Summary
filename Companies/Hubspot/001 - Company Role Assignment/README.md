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
