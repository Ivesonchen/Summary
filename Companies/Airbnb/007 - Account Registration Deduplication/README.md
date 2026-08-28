# Account Registration Deduplication

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/69fe5a43574d87bc4900687a/practice?questionId=69fe5a7f574d87bc4900687d |

## Problem

A platform processes user account registrations in sequence. You are given three parallel lists of length `n`: `names`, `emails`, and `phones`, where index `i` describes a single account. 

`names[i]` is part of the account record but is not used for duplicate detection. An account registers successfully **only if** neither its email nor its phone is already claimed by a previously registered account. 

Accounts that fail registration are considered duplicates and do **not** affect subsequent uniqueness checks; their email and phone are **not** added to the registered pool.

Return a list of the 0-based indices of all duplicate accounts, in ascending order.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^4$$`
- Each string is non-empty with no leading or trailing spaces
- String comparisons are case-sensitive

**Example 1:**
> **Input:** names = ["john", "amy", "johnny"], emails = ["john@example.com", "amy@example.com", "john@example.com"], phones = ["800 800 8800", "800 800 8800", "800 800 8888"]
> **Output:** [1, 2]
> **Explanation:** 
> - Account 0 ("john") registers successfully; its email and phone are new. 
> - Account 1 ("amy") shares phone "800 800 8800" with account 0, so it is a duplicate (index 1). 
> - Account 2 ("johnny") shares email "john@example.com" with account 0, so it is also a duplicate (index 2).

**Example 2:**
> **Input:** names = ["alice", "bob", "carol"], emails = ["alice@ex.com", "bob@ex.com", "carol@ex.com"], phones = ["111", "222", "333"]
> **Output:** []

**Example 3:**
> **Input:** names = ["alice", "bob", "carol", "dave", "eve"], emails = ["a@ex.com", "b@ex.com", "a@ex.com", "d@ex.com", "b@ex.com"], phones = ["111", "222", "333", "444", "555"]
> **Output:** [2, 4]

## Signature

```java
public List<Integer> detectDuplicates(List<String> names, List<String> emails, List<String> phones)
```

## Test cases

**Case 1**

```
Input:    names = ["john", "amy", "johnny"]
Input:    emails = ["john@example.com", "amy@example.com", "john@example.com"]
Input:    phones = ["800 800 8800", "800 800 8800", "800 800 8888"]
Expected: [1, 2]
```

**Case 2**

```
Input:    names = ["alice", "bob", "carol"]
Input:    emails = ["alice@ex.com", "bob@ex.com", "carol@ex.com"]
Input:    phones = ["111", "222", "333"]
Expected: []
```

**Case 3**

```
Input:    names = ["alice", "bob", "carol", "dave", "eve"]
Input:    emails = ["a@ex.com", "b@ex.com", "a@ex.com", "d@ex.com", "b@ex.com"]
Input:    phones = ["111", "222", "333", "444", "555"]
Expected: [2, 4]
```

**Case 4**

```
Input:    names = ["A", "B", "C", "D"]
Input:    emails = ["a@ex.com", "a@ex.com", "c@ex.com", "d@ex.com"]
Input:    phones = ["p1", "p2", "p2", "p1"]
Expected: [1, 3]
```

**Case 5**

```
Input:    names = ["u0", "u1", "u2", "u3", "u4", "u5", "u6", "u7", "u8"]
Input:    emails = ["e0@x.com", "e1@x.com", "e2@x.com", "e0@x.com", "e4@x.com", "e5@x.com", "e6@x.com", "e7@x.com", "e2@x.com"]
Input:    phones = ["p0", "p0", "p2", "p3", "p4", "p2", "p3", "p7", "p8"]
Expected: [1, 3, 5, 8]
```

**Case 6**

```
Input:    names = ["only"]
Input:    emails = ["only@ex.com"]
Input:    phones = ["000"]
Expected: []
```

**Case 7**

```
Input:    names = ["user1", "user2"]
Input:    emails = ["A@ex.com", "a@ex.com"]
Input:    phones = ["111", "222"]
Expected: []
```
