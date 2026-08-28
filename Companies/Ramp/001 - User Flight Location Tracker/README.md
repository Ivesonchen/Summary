# User Flight Location Tracker

| Field | Value |
| --- | --- |
| Company | Ramp |
| Difficulty | MEDIUM |
| Topics | SORTING, STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/ramp/coding-questions/69f3a12842791c82ab992d98/practice?questionId=69f3a12f42791c82ab992d99 |

## Problem

You are building a travel analytics service. Given a list of `flights` and a query `(userId, time)`, return the IATA airport code where the specified user is located at the given time.

Each flight record in `flights` is a list of exactly 5 strings in this fixed order:

`[<departureAirport>, <departureTime>, <arrivalAirport>, <arrivalTime>, <userId>]`

- `departureAirport`, `arrivalAirport`: IATA airport codes (e.g., `"SFO"`, `"JFK"`)
- `departureTime`, `arrivalTime`: ISO 8601 UTC datetime strings (e.g., `"2021-10-26T16:15:00Z"`)
- `userId`: numeric user identifier stored as a string

The user's location at the given `time` is determined by the following rules:

1. If the user has **no flights**, return `""`.
2. If `time` is **strictly before** the user's first departure, return the `departureAirport` of their first flight.
3. If `departureTime[i]` ≤ `time` < `arrivalTime[i]` for some flight `i`, the user is **in the air**; return `""`.
4. If `arrivalTime[i]` ≤ `time` < `departureTime[i+1]` for consecutive flights `i` and `i+1`, the user is **on the ground between flights**; return `arrivalAirport[i]`.
5. If `time` ≥ `arrivalTime` of the **last flight**, return the `arrivalAirport` of that last flight.

**Constraints:**
- 1 ≤ `flights.size()` ≤ 10<sup>5</sup>
- Each inner list has exactly 5 elements.
- All `userId` values are positive integers in range [1, 10<sup>9</sup>].
- `departureTime` < `arrivalTime` for every flight.
- For each user, after sorting by `departureTime`, flight intervals do not overlap.

**Example 1:**
> **Input:** flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["JFK", "2021-10-29T18:31:00Z", "MIA", "2021-10-29T21:36:00Z", "1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["MIA", "2021-11-15T15:10:00Z", "MSY", "2021-11-15T18:21:00Z", "1"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["SFO", "2021-10-28T11:47:00Z", "SEA", "2021-10-28T14:02:00Z", "2"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["SEA", "2021-11-04T03:47:00Z", "JFK", "2021-11-04T09:12:00Z", "2"]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;userId = 1, time = "2021-10-26T15:00:00Z"
> **Output:** "SFO"
> **Explanation:** User 1's first flight departs SFO at 16:15 on Oct 26. The query time 15:00 is before this departure, so the user has not yet boarded and is still at SFO.

**Example 2:**
> **Input:** flights = [["BOS", "2023-01-05T06:00:00Z", "DFW", "2023-01-05T10:00:00Z", "2"], ["DFW", "2023-01-08T12:00:00Z", "SEA", "2023-01-08T15:00:00Z", "2"]], userId = 2, time = "2023-01-06T12:00:00Z"
> **Output:** "DFW"

**Example 3:**
> **Input:** flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "1"]], userId = 99, time = "2021-10-26T15:00:00Z"
> **Output:** ""

## Signature

```java
public String getUserLocation(List<List<String>> flights, int userId, String time)
```

## Test cases

**Case 1**

```
Input:    flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "1"], ["JFK", "2021-10-29T18:31:00Z", "MIA", "2021-10-29T21:36:00Z", "1"], ["MIA", "2021-11-15T15:10:00Z", "MSY", "2021-11-15T18:21:00Z", "1"], ["SFO", "2021-10-28T11:47:00Z", "SEA", "2021-10-28T14:02:00Z", "2"], ["SEA", "2021-11-04T03:47:00Z", "JFK", "2021-11-04T09:12:00Z", "2"]]
Input:    userId = 1
Input:    time = "2021-10-26T15:00:00Z"
Expected: "SFO"
```

**Case 2**

```
Input:    flights = [["BOS", "2023-01-05T06:00:00Z", "DFW", "2023-01-05T10:00:00Z", "2"], ["DFW", "2023-01-08T12:00:00Z", "SEA", "2023-01-08T15:00:00Z", "2"]]
Input:    userId = 2
Input:    time = "2023-01-06T12:00:00Z"
Expected: "DFW"
```

**Case 3**

```
Input:    flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "1"]]
Input:    userId = 99
Input:    time = "2021-10-26T15:00:00Z"
Expected: ""
```

**Case 4**

```
Input:    flights = [["LAX", "2022-03-10T08:00:00Z", "ORD", "2022-03-10T14:30:00Z", "5"]]
Input:    userId = 5
Input:    time = "2022-03-10T10:00:00Z"
Expected: ""
```

**Case 5**

```
Input:    flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "3"]]
Input:    userId = 3
Input:    time = "2021-10-26T21:34:00Z"
Expected: "JFK"
```

**Case 6**

```
Input:    flights = [["MIA", "2021-11-15T15:10:00Z", "MSY", "2021-11-15T18:21:00Z", "7"], ["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "7"], ["JFK", "2021-10-29T18:31:00Z", "MIA", "2021-10-29T21:36:00Z", "7"]]
Input:    userId = 7
Input:    time = "2021-11-01T00:00:00Z"
Expected: "MIA"
```

**Case 7**

```
Input:    flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "3"]]
Input:    userId = 3
Input:    time = "2021-10-26T16:15:00Z"
Expected: ""
```

**Case 8**

```
Input:    flights = [["SFO", "2021-10-26T16:15:00Z", "JFK", "2021-10-26T21:34:00Z", "1"], ["LAX", "2021-10-27T08:00:00Z", "SEA", "2021-10-27T11:00:00Z", "2"], ["JFK", "2021-10-29T18:31:00Z", "MIA", "2021-10-29T21:36:00Z", "1"], ["SEA", "2021-10-30T06:00:00Z", "DFW", "2021-10-30T10:00:00Z", "2"]]
Input:    userId = 1
Input:    time = "2021-10-28T12:00:00Z"
Expected: "JFK"
```
