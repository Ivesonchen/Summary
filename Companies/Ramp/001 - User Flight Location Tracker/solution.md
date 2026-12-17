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

## 推荐算法

**一次扫描找出首班航班和查询时刻前最后起飞的航班**

同一用户的航班不重叠。只要有航班已经起飞，最后起飞的那一班就决定了用户还在空中还是已到达。若一班也没起飞，则看首班航班的出发地。把 UTC 文本解析成时间点再比较，带小数秒的时间也能正确排序。

设共有 n 条航班记录，按定长时间字段计，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
解析查询时刻 t，暂时没有首班航班，也没有已起飞航班
扫描全部记录，跳过用户编号不符的记录
    用更早的起飞时间更新首班航班
    若起飞时间不晚于 t，用其中最晚的一班更新已起飞航班
没有该用户的记录就返回空串
没有已起飞航班就返回首班的出发机场
若 t 早于最后已起飞航班的到达时间，返回空串，否则返回它的到达机场
```

## Solution

```java
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.List;

class Solution {
    public String getUserLocation(List<List<String>> flights, int userId, String time) {
        Instant query = OffsetDateTime.parse(time).toInstant();
        Instant first = null;
        String origin = "";
        Instant lastDeparture = null;
        List<String> lastFlight = null;

        for (List<String> flight : flights) {
            if (Integer.parseInt(flight.get(4)) != userId) {
                continue;
            }
            Instant departure = OffsetDateTime.parse(flight.get(1)).toInstant();
            if (first == null || departure.isBefore(first)) {
                first = departure;
                origin = flight.get(0);
            }
            if (!departure.isAfter(query) &&
                    (lastDeparture == null || departure.isAfter(lastDeparture))) {
                lastDeparture = departure;
                lastFlight = flight;
            }
        }

        if (lastFlight == null) {
            return origin;
        }
        Instant arrival = OffsetDateTime.parse(lastFlight.get(3)).toInstant();
        return query.isBefore(arrival) ? "" : lastFlight.get(2);
    }
}
```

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
