# Best Meeting Date by Country

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/6965d041d0c1ba0f1179599e/practice?questionId=6965d17bd0c1ba0f117959a2 |

## Problem

A company is hosting a virtual summit with participants from various countries. Each participant provides a list of dates (formatted as `"YYYY-MM-DD"`) when they are available to attend.

Given a list `participants`, where each entry contains `name`, `country`, and `availableDates`, schedule the meetings using these rules:

* Meetings are arranged separately for each country. Each country can have no more than one scheduled meeting.
* The meeting date for a country should be the date on which the **largest number** of its participants are available.
* If there are multiple dates with the same maximum number of available attendees, choose the **earliest** such date.

Return a list of result objects, each including the `country`, the chosen `meetingDate`, and the list of `participants` from that country who are available on that date. The order of results does not matter.

**Constraints:**

* 1 ≤ `participants.length` ≤ 10<sup>5</sup>
* 1 ≤ `availableDates.length` ≤ 100
* Each participant appears exactly once and belongs to one country.
* Participant names are unique within each country.

**Example 1:**

> **Input:** participants = 
> [
&nbsp;{name: "Alice", country: "US", availableDates: ["2024-01-01", "2024-01-02"]},
&nbsp;{name: "Bob", country: "US", availableDates: ["2024-01-02"]},
> &nbsp;{name: "Chen", country: "CN", availableDates: ["2024-01-01"]},
> &nbsp;{name: "Li", country: "CN", availableDates: ["2024-01-01", "2024-01-03"]}
]
> **Output:** 
> [
&nbsp;{country: "US", meetingDate: "2024-01-02", participants: ["Alice", "Bob"]},
> &nbsp;{country: "CN", meetingDate: "2024-01-01", participants: ["Chen", "Li"]}
]
> **Explanation:** For the US, a maximum of 2 participants can attend on "2024-01-02". For the CN, both attendees are free on "2024-01-01".

**Example 2:**

> **Input:** participants = 
[
&nbsp;{name: "A", country: "FR", availableDates: ["2024-02-01"]},
>&nbsp;{name: "B", country: "FR", availableDates: ["2024-02-01"]}
]
> **Output:** 
[
&nbsp;{country: "FR", meetingDate: "2024-02-01", participants: ["A", "B"]}
]

**Example 3:**

> **Input:** participants = 
[
&nbsp;{name: "A", country: "JP", availableDates: ["2024-03-02"]},
&nbsp;{name: "B", country: "JP", availableDates: ["2024-03-01"]}
]
> **Output:** 
[
&nbsp;{country: "JP", meetingDate: "2024-03-01", participants: ["B"]}
]
