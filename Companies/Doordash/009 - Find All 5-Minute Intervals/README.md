# Find All 5-Minute Intervals

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/6782d1833cd890ccd3798fc4/practice?questionId=6782d18f3cd890ccd3798fc5 |

## Problem

Generate all timestamps at 5-minute intervals between a given start datetime and end datetime. The datetime format is `"Day HH:MM AM/PM"`, such as `"Mon 10:00 AM"` or `"Fri 12:00 PM"`. The result should be returned in ascending chronological order.

Note that the week is cyclic and the start time should **not** be included in the result, but the end time can be, and the initial generation time should be exactly 5 minutes after the start time.

**Constraints:**
- The input datetimes are valid and follow the `"Day HH:MM AM/PM"` format.
- `start` and `end` can span across different days, considering the week cycle.
- `start` and `end` are within the same week cycle

**Example 1:**
> **Input:** start = "Mon 10:57 AM", end = "Mon 11:15 AM"
**Output:** ["Mon 11:02 AM", "Mon 11:07 AM", "Mon 11:12 AM"]
**Explanation:** Starting just after "Mon 10:57 AM", the next 5-minute intervals are "Mon 11:02 AM", "Mon 11:07 AM", and "Mon 11:12 AM", all of which are before or equal to the end time "Mon 11:15 AM".

**Example 2:**
> **Input:** start = "Fri 11:55 AM", end = "Fri 12:10 PM"
**Output:** ["Fri 12:00 PM", "Fri 12:05 PM", "Fri 12:10 PM"]

**Example 3:**
> **Input:** start = "Sun 11:50 PM", end = "Mon 12:10 AM"
**Output:** ["Sun 11:55 PM", "Mon 12:00 AM", "Mon 12:05 AM", "Mon 12:10 AM"]

## Signature

```java
public List<String> getAllIntervals(String start, String end)
```

## Test cases

**Case 1**

```
Input:    start = "Mon 10:57 AM"
Input:    end = "Mon 11:15 AM"
Expected: ["Mon 11:02 AM", "Mon 11:07 AM", "Mon 11:12 AM"]
```

**Case 2**

```
Input:    start = "Fri 11:55 AM"
Input:    end = "Fri 12:10 PM"
Expected: ["Fri 12:00 PM", "Fri 12:05 PM", "Fri 12:10 PM"]
```

**Case 3**

```
Input:    start = "Sun 11:50 PM"
Input:    end = "Mon 12:10 AM"
Expected: ["Sun 11:55 PM", "Mon 12:00 AM", "Mon 12:05 AM", "Mon 12:10 AM"]
```

**Case 4**

```
Input:    start = "Wed 12:00 AM"
Input:    end = "Wed 12:01 AM"
Expected: []
```

**Case 5**

```
Input:    start = "Thu 11:58 PM"
Input:    end = "Fri 12:27 AM"
Expected: ["Fri 12:03 AM", "Fri 12:08 AM", "Fri 12:13 AM", "Fri 12:18 AM", "Fri 12:23 AM"]
```
