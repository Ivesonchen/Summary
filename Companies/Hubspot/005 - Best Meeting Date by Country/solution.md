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

## 推荐算法

**在各国内按日期统计人数，再找出最佳日期的参加者**

每个国家单独排期，同一人重复列出某天也只能算一票。固定宽度的年、月、日按字典序比较就是时间顺序，因此人数相同时选较小的日期即可。Java 入口按国家、姓名两层组织输入，输出名单字段采用示例中的 participants。

共有 A 个可用日期条目，一国最多有 D 个不同日期，输出共 r 人。平均时间 O(A)，逐国统计的辅助空间 O(D)，结果空间 O(r)。

## 伪代码

```text
逐国读取「姓名到日期列表」的映射，为这个国家新建日期计数表
    逐人查看可用日期，同一天在此人名下第一次出现才加一票
    比较各日期的人数，人数更多或同人数但日期更早时替换最佳日期
    若没有可用日期，跳过该国
    再逐人检查日期表，收集所有包含最佳日期的姓名
    追加一条包含国家、会议日期和参加者名单的结果
返回各国的结果，不要求国家顺序
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Map<String, Object>> bestMeetingByCountry(Map<String, Object> participants) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (var country : participants.entrySet()) {
            Map<?, ?> people = (Map<?, ?>) country.getValue();
            Map<String, Integer> count = new HashMap<>();
            for (Object dates : people.values()) {
                Set<String> seen = new HashSet<>();
                for (Object item : (List<?>) dates) {
                    String date = (String) item;
                    if (seen.add(date)) count.merge(date, 1, Integer::sum);
                }
            }
            String best = null;
            for (String date : count.keySet()) {
                if (best == null || count.get(date) > count.get(best)
                        || (count.get(date).equals(count.get(best)) && date.compareTo(best) < 0)) {
                    best = date;
                }
            }
            if (best == null) continue;
            List<String> names = new ArrayList<>();
            for (var person : people.entrySet()) {
                if (((List<?>) person.getValue()).contains(best)) names.add((String) person.getKey());
            }
            result.add(Map.of("country", country.getKey(), "meetingDate", best, "participants", names));
        }
        return result;
    }
}
```
