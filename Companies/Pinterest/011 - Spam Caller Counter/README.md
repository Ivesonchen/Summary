# Spam Caller Counter

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/684271e361bdd61d17676952/practice?questionId=6842720b61bdd61d17676953 |

## Problem

You are building a daily spam summary using call and report logs to determine how many times each caller is linked to reported spam activity. Given:

* A list of call logs `calls`, where each element is a triplet `[caller, receiver, timestamp]`, and timestamp is in *ISO 8601* format: `"YYYY-MM-DDTHH:MM:SS"`.
* A list of spam report logs `reports`, where each element is a pair `[receiver, timestamp]`, indicating that the given receiver reported a spam call at that timestamp. 
* An integer `window` representing the maximum allowed time difference **(in seconds)** for matching a spam report with a call.

A spam report matches a call only if the call was made to the same `receiver`, and the **absolute difference** between the call's timestamp and the report's timestamp is **less than or equal to** `window` seconds. 

Each spam report can be linked to only one caller. If multiple eligible calls match a report, choose the one with the **smallest absolute time difference**. If there's a tie, select the call that appears **earliest** in the `calls` list.

Return a list of strings in the format `"caller:count"`, where `count` is the number of times that a `caller` was matched to a spam report. You only include callers with at least one match.  

You may assume that the `calls` and `reports` lists are both **sorted** in ascending order by time. And you can return the result in any order.

**Constraints:**

* All timestamps are in *ISO 8601* format `"YYYY-MM-DDTHH:MM:SS"` and use UTC.
* The given lists `calls` and `reports` are sorted in ascending order by time.
* `window` is a non-negative integer (seconds).
* You may assume there are no duplicate call entries with identical caller, receiver, and timestamp.

**Example 1:**

> **Input:** calls = [["Alice", "Bob", "2023-01-01T13:45:00"], ["Carol", "Bob", "2023-01-01T13:45:02"], ["Dave", "Eve", "2023-01-01T13:46:00"]], reports = [["Bob", "2023-01-01T13:45:01"], ["Bob", "2023-01-01T13:45:03"], ["Eve", "2023-01-01T13:46:05"]], window = 2
> **Output:** ["Alice:1", "Carol:1"]
> **Explanation:** The result can be obtained by analyzing each report entry as follows:
>
> * **Report 1:** receiver = "Bob", timestamp = "2023-01-01T13:45:01"
>
>   * Call by Alice at "2023-01-01T13:45:00" → Time difference: 1s.
>   * Call by Carol at "2023-01-01T13:45:02" → Time difference:  1s.
>   - Since Alice's call comes first, this report is linked to Alice. 
>
> * **Report 2:** receiver = "Bob", timestamp = "2023-01-01T13:45:03"
>
>   * Call by Alice at "2023-01-01T13:45:00" → Time difference: 3s
>   * Call by Carol at "2023-01-01T13:45:02" → Time difference: 1s
>   * Since Carol's call has less absolute time difference, this report is linked to Carol. 
> * **Report 3:** receiver = "Eve", timestamp = "2023-01-01T13:46:05"
>
>   * Call by Dave at "2023-01-01T13:46:00" → Time difference: 5s
>   * Since Dave's call falls outside the time window (2s), this report is not linked to any caller.

**Example 2:**

> **Input:** calls = [["John", "Sarah", "2023-01-01T10:00:00"], ["John", "Sarah", "2023-01-01T10:00:10"], ["John",  "Mike", "2023-01-01T10:01:00"], ["Peter", "Mike", "2023-01-01T10:01:15"]], reports = [["Sarah", "2023-01-01T10:00:08"], ["Sarah", "2023-01-01T10:00:12"], ["Mike", "2023-01-01T10:01:05"]], window = 15
> **Output:** ["John:3"]

**Example 3:**

> **Input:** calls = [["Emma", "David", "2023-01-01T12:00:00"], ["Lisa", "David", "2023-01-01T12:00:05"], ["Tom", "David", "2023-01-01T12:00:10"]], reports = [["David", "2023-01-01T12:00:03"], ["David", "2023-01-01T12:00:08"], ["David", "2023-01-01T12:00:13"]], window = 3
> **Output:** ["Lisa:1", "Tom:2"]

## Signature

```java
public List<String> countSpamCallers(List<List<String>> calls, List<List<String>> reports, int window)
```

## Test cases

**Case 1**

```
Input:    calls = [["Alice", "Bob", "2023-01-01T13:45:00"], ["Carol", "Bob", "2023-01-01T13:45:02"], ["Dave", "Eve", "2023-01-01T13:46:00"]]
Input:    reports = [["Bob", "2023-01-01T13:45:01"], ["Bob", "2023-01-01T13:45:03"], ["Eve", "2023-01-01T13:46:05"]]
Input:    window = 2
Expected: ["Alice:1", "Carol:1"]
```

**Case 2**

```
Input:    calls = [["John", "Sarah", "2023-01-01T10:00:00"], ["John", "Sarah", "2023-01-01T10:00:10"], ["John", "Mike", "2023-01-01T10:01:00"], ["Peter", "Mike", "2023-01-01T10:01:15"]]
Input:    reports = [["Sarah", "2023-01-01T10:00:08"], ["Sarah", "2023-01-01T10:00:12"], ["Mike", "2023-01-01T10:01:05"]]
Input:    window = 15
Expected: ["John:3"]
```

**Case 3**

```
Input:    calls = [["Emma", "David", "2023-01-01T12:00:00"], ["Lisa", "David", "2023-01-01T12:00:05"], ["Tom", "David", "2023-01-01T12:00:10"]]
Input:    reports = [["David", "2023-01-01T12:00:03"], ["David", "2023-01-01T12:00:08"], ["David", "2023-01-01T12:00:13"]]
Input:    window = 3
Expected: ["Lisa:1", "Tom:2"]
```

**Case 4**

```
Input:    calls = []
Input:    reports = [["Jennifer", "2023-01-01T13:45:01"]]
Input:    window = 2
Expected: []
```

**Case 5**

```
Input:    calls = [["Mark", "Jessica", "2023-01-01T13:45:00"], ["Kevin", "Rachel", "2023-01-01T13:50:00"]]
Input:    reports = [["Jessica", "2023-01-01T13:47:00"], ["Rachel", "2023-01-01T13:45:00"]]
Input:    window = 10
Expected: []
```
