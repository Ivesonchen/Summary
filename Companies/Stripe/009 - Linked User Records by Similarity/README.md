# Linked User Records by Similarity

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/697c3da69731315964cfb08a/practice?questionId=697c3db29731315964cfb08b |

## Problem

A data-quality team is working to identify duplicate or highly similar user profiles within a large dataset. Each user profile is represented as a row in a 2D string array `records`, where the first row is a header specifying field names (such as `"id"`, `"name"`, `"email"`, `"company"`). All subsequent rows contain string values for each field.

You are also given an array `weights`, where each element is formatted as `"<field>:<weight>"`. Each `<field>` corresponds to a field in the header **other than** `"id"`, and `<weight>` is a decimal number between `[0, 1]`. The sum of all `<weight>` values is exactly `1.0`. A higher weight means that matching on that field is more important.

The **similarity score** between two user profiles is defined as the sum of the weights for all fields where their values are **equal**. Fields not listed in `weights` do not contribute to the similarity score.

Given a similarity threshold `threshold`, and a `targetUserId`, find all user profiles that are **directly linked** to the target profile. A profile is directly linked if its similarity score with the target profile is **greater than or equal to** `threshold`. The target profile itself should not be included in the result. Return the list of matching `id` values in any order. If the target profile itself does not exist in the records, return an empty list.

**Constraints:**

* 2 ≤ `records.length` ≤ 10<sup>4</sup>
* `records[0]` contains field names; one of them is always `id`
* All `id` values are unique strings that represent integers.
* 1 ≤ `weights.length` ≤ `records[0].length - 1` 
* 0 < `threshold` ≤ 1.0

**Example 1:**

> **Input:** records = [["id", "name", "email", "company"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "Alice", "[alice@gmail.com](mailto:alice@gmail.com)", "Stripe"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "Alicia", "[alice@gmail.com](mailto:alice@gmail.com)", "Stripe"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "Alice", "[alice@yahoo.com](mailto:alice@yahoo.com)", "Google"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "Bob", "[bob@gmail.com](mailto:bob@gmail.com)", "Stripe"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;weights = ["name:0.2", "email:0.5", "company:0.3"], threshold = 0.5, targetUserId = 1
> **Output:** [2]
> **Explanation:** Profile 2 shares both "email" and "company" with the target (ID = 1), resulting in a similarity score of 0.5 + 0.3 = 0.8, which meets the threshold. Profiles 3 and 4 do not reach the threshold.

**Example 2:**

> **Input:** records = [["id", "city", "age"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "NYC", "25"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "NYC", "25"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "NYC", "30"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "LA", "25"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;weights = ["city:0.6", "age:0.4"], threshold = 0.6, targetUserId = 1
> **Output:** [2, 3]

**Example 3:**

> **Input:** records = [["id", "name", "email"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "Alice", "[alice@a.com](mailto:alice@a.com)"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "Bob", "[bob@b.com](mailto:bob@b.com)"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "Charlie", "[charlie@c.com](mailto:charlie@c.com)"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;weights = ["name:0.5", "email:0.5"], threshold = 0.5, targetUserId = 1
> **Output:** []

## Signature

```java
public List<Integer> findLinkedUsers(String[][] records, String[] weights, double threshold, int targetUserId)
```

## Test cases

**Case 1**

```
Input:    records = [["id", "name", "email", "company"], ["1", "Alice", "alice@gmail.com", "Stripe"], ["2", "Alicia", "alice@gmail.com", "Stripe"], ["3", "Alice", "alice@yahoo.com", "Google"], ["4", "Bob", "bob@gmail.com", "Stripe"]]
Input:    weights = ["name:0.2", "email:0.5", "company:0.3"]
Input:    threshold = 0.5
Input:    targetUserId = 1
Expected: [2]
```

**Case 2**

```
Input:    records = [["id", "city", "age"], ["1", "NYC", "25"], ["2", "NYC", "25"], ["3", "NYC", "30"], ["4", "LA", "25"]]
Input:    weights = ["city:0.6", "age:0.4"]
Input:    threshold = 0.6
Input:    targetUserId = 1
Expected: [2, 3]
```

**Case 3**

```
Input:    records = [["id", "name", "email"], ["1", "Alice", "alice@a.com"], ["2", "Bob", "bob@b.com"], ["3", "Charlie", "charlie@c.com"]]
Input:    weights = ["name:0.5", "email:0.5"]
Input:    threshold = 0.5
Input:    targetUserId = 1
Expected: []
```

**Case 4**

```
Input:    records = [["id", "dept", "level", "location", "skill"], ["10", "Eng", "Senior", "SF", "Java"], ["20", "Eng", "Senior", "SF", "Python"], ["30", "Eng", "Junior", "SF", "Java"], ["40", "Sales", "Senior", "NY", "Java"], ["50", "Eng", "Senior", "SF", "Java"], ["60", "Eng", "Mid", "LA", "C++"]]
Input:    weights = ["dept:0.3", "level:0.25", "location:0.25", "skill:0.2"]
Input:    threshold = 0.75
Input:    targetUserId = 10
Expected: [20, 30, 50]
```

**Case 5**

```
Input:    records = [["id", "color", "size"], ["1", "red", "M"], ["2", "red", "M"], ["3", "red", "L"], ["4", "blue", "M"]]
Input:    weights = ["color:0.5", "size:0.5"]
Input:    threshold = 1
Input:    targetUserId = 1
Expected: [2]
```
