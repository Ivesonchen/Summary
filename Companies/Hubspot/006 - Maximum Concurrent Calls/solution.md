# Maximum Concurrent Calls

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/696336d8f731aa3969ef52a6/practice?questionId=696336dcf731aa3969ef52a7 |

## Problem

A telecom company charges its customers based on usage of its calling system.
To bill customers correctly, the billing team needs to know the **maximum** number of concurrent calls each customer had **on each day**.

You are given a list of phone `Call` records. Each record represents a single phone call and contains:
- `customerId`: an integer identifying the customer.
- `callId`: a unique string identifying the call.
- `startTimestamp`: the moment the call started, as a Unix timestamp in milliseconds **(inclusive)**.
- `endTimestamp`: the moment the call ended, as a Unix timestamp in milliseconds **(exclusive)**.


For each customer and each day where the customer had at least one call in progress, return a `Result` object with the following fields:
- `customerId`: an integer identifying the customer.
- `date`: formatted as `"YYYY-MM-DD"` (using UTC).
- `maxConcurrentCalls`: the largest number of calls the customer had active at the same time during that day.
- `timestamp`: the **earliest** Unix millisecond timestamp within that day when the maximum number of concurrent calls occurred.
- `callIds`: a list of all `callId` strings that were active at that timestamp.

Return a list of such result objects, with **at most one result per customer and date pair**, which indicates the peak call concurrency for that customer on that specific day by summarizing their highest simultaneous call usage on each date.

**Constraints:**
- 1 ≤ `calls.length` ≤ 10<sup>5</sup>
- Each customer has at most 10<sup>4</sup> calls.
- `endTimestamp` > `startTimestamp` for every call.
- Each `callId` is distinct and can contribute to multiple days if it spans midnight.
- All timestamps are in milliseconds since the Unix epoch.
- If a call ends at the exact same millisecond another call starts, they do not overlap.

**Example 1:**
> **Input:** calls = [{customerId: 1, callId: "A", startTimestamp: 1707436800000, endTimestamp: 1707440400000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "B", startTimestamp: 1707437700000, endTimestamp: 1707441300000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "C", startTimestamp: 1707438600000, endTimestamp: 1707442200000}]
> **Output:** [{customerId: 1, date: "2024-02-09", maxConcurrentCalls: 3, timestamp: 1707438600000, callIds: ["A", "B", "C"]}]
> **Explanation:** All three calls belong to the same customer and occur on the same day (2024-02-09 in UTC).
> - Call "A" is active from 1707436800000 to 1707440400000.
> - Call "B" is active from 1707437700000 to 1707441300000.
> - Call "C" is active from 1707438600000 to 1707442200000.

> <img src="https://res.cloudinary.com/algro/image/upload/v1768533043/production/post/696336d8f731aa3969ef52a6/ez3ipcunt1wmake9hvbt.png" alt=""/>

**Example 2:**
> **Input:** calls = [{customerId: 2, callId: "X", startTimestamp: 1707523200000, endTimestamp: 1707609600000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 2, callId: "Y", startTimestamp: 1707696000000, endTimestamp: 1707782400000}]
**Output:** [{customerId: 2, date: "2024-02-10", maxConcurrentCalls: 1, timestamp: 1707523200000, callIds: ["X"]},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 2, date: "2024-02-12", maxConcurrentCalls: 1, timestamp: 1707696000000, callIds: ["Y"]}]

**Example 3:**
> **Input:** calls = [{customerId: 1, callId: "A", startTimestamp: 1707436800000, endTimestamp: 1707609600000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "B", startTimestamp: 1707523200000, endTimestamp: 1707609600000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "C", startTimestamp: 1707480000000, endTimestamp: 1707566400000}]
**Output:** [{customerId: 1, date: "2024-02-09", maxConcurrentCalls: 2, timestamp: 1707480000000, callIds: ["A", "C"]},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, date: "2024-02-10", maxConcurrentCalls: 3, timestamp: 1707523200000, callIds: ["A", "B", "C"]}]

## 推荐算法

**按客户和 UTC 日期拆分通话，再扫描起止事件**

通话包含开始时刻，不包含结束时刻。用结束前一毫秒确定最后覆盖的日期，恰好在午夜结束的通话就不会多算一天。同一毫秒先移除结束的通话，只有并发数严格增加到新高时才保存名单，便能留下最早的峰值。

拆分后共 S 段，第 i 个客户日期组有 sᵢ 段。按编号长度有界计，排序和反复复制峰值集合的总时间上界为 O(S log(S + 1) + Σ sᵢ²)，空间 O(S)。

## 伪代码

```text
把每通电话加入该客户从开始日到结束前一毫秒所在日的所有 UTC 日期组
逐组处理，把每通电话裁到当天零点至次日零点的范围内
    为裁出的区间生成开始和结束事件，按毫秒升序排，同刻结束在先
    扫描事件，结束时从活跃集合移除编号，开始时加入编号
    若活跃数严格超过历史峰值，就记录数量、当前毫秒和一份活跃编号副本
    将峰值时的编号排序，连同客户、日期、峰值和时刻写入结果
按客户编号、日期依次排序后返回
```

## Solution

```java
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Call {
    int customerId;
    String callId;
    long startTimestamp;
    long endTimestamp;

    Call(int customerId, String callId, long start, long end) {
        this.customerId = customerId;
        this.callId = callId;
        this.startTimestamp = start;
        this.endTimestamp = end;
    }

    @Override
    public String toString() {
        return "Call{customerId=" + customerId + ", callId='" + callId + "', startTimestamp=" + startTimestamp
                + ", endTimestamp=" + endTimestamp + "}";
    }
}

class Result {
    int customerId;
    String date;
    int maxConcurrentCalls;
    long timestamp;
    List<String> callIds;

    Result(int customerId, String date, int max, long timestamp, List<String> callIds) {
        this.customerId = customerId;
        this.date = date;
        this.maxConcurrentCalls = max;
        this.timestamp = timestamp;
        this.callIds = callIds;
    }

    @Override
    public String toString() {
        return "\n{\n\tcustomerId=" + customerId + ",\n\tdate=" + date + ",\n\tmaxConcurrentCalls=" + maxConcurrentCalls
                + ",\n\ttimestamp=" + timestamp + ",\n\tcallIds=" + callIds + "\n}";
    }
}

class Event {
    long timestamp;
    String callId;
    boolean isStart;

    Event(long timestamp, String callId, boolean isStart) {
        this.timestamp = timestamp;
        this.callId = callId;
        this.isStart = isStart;
    }
}

class Solution {
    public List<Result> findMaxConcurrentCalls(List<Call> records) {
        Map<Integer, Map<String, List<Call>>> customerDateCalls = new HashMap<>();

        // Group calls by customer and date
        for (Call record : records) {
            Set<String> dates = getDatesInRange(record.startTimestamp, record.endTimestamp);

            for (String date : dates) {
                if (!customerDateCalls.containsKey(record.customerId)) {
                    customerDateCalls.put(record.customerId, new HashMap<>());
                }
                if (!customerDateCalls.get(record.customerId).containsKey(date)) {
                    customerDateCalls.get(record.customerId).put(date, new ArrayList<>());
                }
                customerDateCalls.get(record.customerId).get(date).add(record);
            }
        }

        List<Result> results = new ArrayList<>();

        // Process each customer-date combination
        for (int customerId : customerDateCalls.keySet()) {
            for (String date : customerDateCalls.get(customerId).keySet()) {
                List<Call> calls = customerDateCalls.get(customerId).get(date);
                Result result = findMaxForDate(customerId, date, calls);
                results.add(result);
            }
        }

        // Sort for consistent output
        results.sort((a, b) -> {
            if (a.customerId != b.customerId)
                return a.customerId - b.customerId;
            return a.date.compareTo(b.date);
        });

        return results;
    }

    private Result findMaxForDate(int customerId, String date, List<Call> calls) {
        long dayStart = getDateStart(date);
        long dayEnd = dayStart + 86400000L; // +24 hours

        List<Event> events = new ArrayList<>();

        for (Call call : calls) {
            long start = Math.max(call.startTimestamp, dayStart);
            long end = Math.min(call.endTimestamp, dayEnd);

            events.add(new Event(start, call.callId, true));
            events.add(new Event(end, call.callId, false));
        }

        // Sort events: by timestamp, then end events before start events
        events.sort((a, b) -> {
            if (a.timestamp != b.timestamp)
                return Long.compare(a.timestamp, b.timestamp);
            return Boolean.compare(a.isStart, b.isStart);
        });

        Set<String> activeCalls = new HashSet<>();
        int maxConcurrent = 0;
        long maxTimestamp = dayStart;
        List<String> maxCallIds = new ArrayList<>();

        for (Event event : events) {
            if (event.isStart) {
                activeCalls.add(event.callId);
                if (activeCalls.size() > maxConcurrent) {
                    maxConcurrent = activeCalls.size();
                    maxTimestamp = event.timestamp;
                    maxCallIds = new ArrayList<>(activeCalls);
                }
            } else {
                activeCalls.remove(event.callId);
            }
        }

        Collections.sort(maxCallIds);
        return new Result(customerId, date, maxConcurrent, maxTimestamp, maxCallIds);
    }

    private Set<String> getDatesInRange(long start, long end) {
        Set<String> dates = new LinkedHashSet<>();
        LocalDate startDate = Instant.ofEpochMilli(start).atZone(ZoneOffset.UTC).toLocalDate();
        LocalDate endDate = Instant.ofEpochMilli(end - 1).atZone(ZoneOffset.UTC).toLocalDate();

        LocalDate current = startDate;
        while (!current.isAfter(endDate)) {
            dates.add(current.format(DateTimeFormatter.ISO_LOCAL_DATE));
            current = current.plusDays(1);
        }

        return dates;
    }

    private long getDateStart(String date) {
        LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
        return localDate.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli();
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }

    private static void test1() {
        System.out.println("\n--- Test Case 1 ---");
        List<Call> test1 = Arrays.asList(
                new Call(1, "A", 1707436800000L, 1707440400000L),  // Feb 9 00:00 - Feb 9 01:00
                new Call(1, "B", 1707437700000L, 1707441300000L),  // Feb 9 00:15 - Feb 9 01:15
                new Call(1, "C", 1707438600000L, 1707442200000L)   // Feb 9 00:30 - Feb 9 01:30
        );
        List<Result> res1 = (new Solution()).findMaxConcurrentCalls(test1);
        System.out.println(res1);
        // Expected:
        // [
        //   {
        //     customerId=1,
        //     date=2024-02-09,
        //     maxConcurrentCalls=3,
        //     timestamp=1707438600000,
        //     callIds=[A, B, C]
        //   }
        // ]
    }

    private static void test2() {
        System.out.println("\n--- Test Case 2 ---");
        List<Call> test2 = Arrays.asList(
                new Call(2, "X", 1707523200000L, 1707609600000L),  // Feb 10 00:00 - Feb 11 00:00
                new Call(2, "Y", 1707696000000L, 1707782400000L)   // Feb 12 00:00 - Feb 13 00:00
        );
        List<Result> res2 = (new Solution()).findMaxConcurrentCalls(test2);
        System.out.println(res2);
        // Expected:
        // [
        //   {
        //     customerId=2,
        //     date=2024-02-10,
        //     maxConcurrentCalls=1,
        //     timestamp=1707523200000,
        //     callIds=[X]
        //   },
        //   {
        //     customerId=2,
        //     date=2024-02-12,
        //     maxConcurrentCalls=1,
        //     timestamp=1707696000000,
        //     callIds=[Y]
        //   }
        // ]
    }

    private static void test3() {
        System.out.println("\n--- Test Case 3 ---");
        List<Call> test3 = Arrays.asList(
                new Call(1, "A", 1707436800000L, 1707609600000L),  // Feb 9 00:00 - Feb 11 00:00
                new Call(1, "B", 1707523200000L, 1707609600000L),  // Feb 10 00:00 - Feb 11 00:00
                new Call(1, "C", 1707480000000L, 1707566400000L)   // Feb 9 12:00 - Feb 10 12:00
        );
        List<Result> res3 = (new Solution()).findMaxConcurrentCalls(test3);
        System.out.println(res3);
        // Expected:
        // [
        //   {
        //     customerId=1,
        //     date=2024-02-09,
        //     maxConcurrentCalls=2,
        //     timestamp=1707480000000,
        //     callIds=[A, C]
        //   },
        //   {
        //     customerId=1,
        //     date=2024-02-10,
        //     maxConcurrentCalls=3,
        //     timestamp=1707523200000,
        //     callIds=[A, B, C]
        //   }
        // ]
    }

    private static void test4() {
        System.out.println("\n--- Test Case 4 ---");
        List<Call> test4 = Arrays.asList(
                new Call(1, "A", 1707436800000L, 1707440400000L),  // Feb 9 00:00 - Feb 9 01:00
                new Call(1, "B", 1707438000000L, 1707441600000L),  // Feb 9 00:20 - Feb 9 01:20
                new Call(2, "X", 1707437000000L, 1707440600000L),  // Feb 9 00:03 - Feb 9 01:03
                new Call(2, "Y", 1707438000000L, 1707441600000L),  // Feb 9 00:20 - Feb 9 01:20
                new Call(2, "Z", 1707439000000L, 1707442600000L)   // Feb 9 00:36 - Feb 9 01:36
        );
        List<Result> res4 = (new Solution()).findMaxConcurrentCalls(test4);
        System.out.println(res4);
        // Expected:
        // [
        //   {
        //     customerId=1,
        //     date=2024-02-09,
        //     maxConcurrentCalls=2,
        //     timestamp=1707438000000,
        //     callIds=[A, B]
        //   },
        //   {
        //     customerId=2,
        //     date=2024-02-09,
        //     maxConcurrentCalls=3,
        //     timestamp=1707439000000,
        //     callIds=[X, Y, Z]
        //   }
        // ]
    }

    private static void test5() {
        System.out.println("\n--- Test Case 5 ---");
        List<Call> test5 = Arrays.asList(new Call(1, "A", 1709078400000L, 1709251200000L), // Feb 28 00:00 - Mar 1 00:00
                new Call(1, "B", 1709164800000L, 1709337600000L) // Feb 29 00:00 - Mar 2 00:00
        );
        List<Result> res5 = (new Solution()).findMaxConcurrentCalls(test5);
        System.out.println(res5);
        // Expected:
        // [
        //  {
        //      customerId=1,
        //      date=2024-02-28,
        //      maxConcurrentCalls=1,
        //      timestamp=1709078400000,
        //      callIds=[A]
        //  },
        //  {
        //      customerId=1,
        //      date=2024-02-29,
        //      maxConcurrentCalls=2,
        //      timestamp=1709164800000,
        //      callIds=[A, B]
        //  },
        //  {
        //      customerId=1,
        //      date=2024-03-01,
        //      maxConcurrentCalls=1,
        //      timestamp=1709251200000,
        //      callIds=[B]
        //  }
        // ]
    }

    private static void test6() {
        System.out.println("\n--- Test Case 6 ---");
        List<Call> test6 = Arrays.asList(
                new Call(1, "A", 1707436800000L, 1707440400000L),  // Feb 9 00:00 - Feb 9 01:00
                new Call(1, "B", 1707440400000L, 1707444000000L),  // Feb 9 01:00 - Feb 9 02:00
                new Call(1, "C", 1707444000000L, 1707447600000L)   // Feb 9 02:00 - Feb 9 03:00
        );
        List<Result> res6 = (new Solution()).findMaxConcurrentCalls(test6);
        System.out.println(res6);
        // Expected:
        // [
        //   {
        //     customerId=1,
        //     date=2024-02-09,
        //     maxConcurrentCalls=1,
        //     timestamp=1707436800000,
        //     callIds=[A]
        //   }
        // ]
    }

    private static void test7() {
        System.out.println("\n--- Test Case 7 ---");
        List<Call> test7 = Arrays.asList(
                new Call(1, "A", 1707436800000L, 1707520000000L), // Feb 9 00:00 - Feb 9 23:06
                new Call(1, "B", 1707450000000L, 1707530000000L), // Feb 9 03:40 - Feb 10 01:53
                new Call(1, "C", 1707460000000L, 1707540000000L), // Feb 9 06:26 - Feb 10 04:40
                new Call(1, "D", 1707470000000L, 1707480000000L), // Feb 9 09:13 - Feb 9 12:00
                new Call(2, "X", 1707516000000L, 1707524000000L), // Feb 9 22:00 - Feb 10 00:13
                new Call(2, "Y", 1707518000000L, 1707526000000L), // Feb 9 22:33 - Feb 10 00:46
                new Call(2, "Z", 1707520000000L, 1707528000000L), // Feb 9 23:06 - Feb 10 01:20
                new Call(3, "M", 1707436800000L, 1707609600000L) // Feb 9 00:00 - Feb 11 00:00
        );
        List<Result> res7 = (new Solution()).findMaxConcurrentCalls(test7);
        System.out.println(res7);
        // Expected:
        // [
        //  {
        //      customerId=1,
        //      date=2024-02-09,
        //      maxConcurrentCalls=4,
        //      timestamp=1707470000000,
        //      callIds=[A, B, C, D]
        //  },
        //  {
        //      customerId=1,
        //      date=2024-02-10,
        //      maxConcurrentCalls=2,
        //      timestamp=1707523200000,
        //      callIds=[B, C]
        //  },
        //  {
        //      customerId=2,
        //      date=2024-02-09,
        //      maxConcurrentCalls=3,
        //      timestamp=1707520000000,
        //      callIds=[X, Y, Z]
        //  },
        //  {
        //      customerId=2,
        //      date=2024-02-10,
        //      maxConcurrentCalls=3,
        //      timestamp=1707523200000,
        //      callIds=[X, Y, Z]
        //  },
        //  {
        //      customerId=3,
        //      date=2024-02-09,
        //      maxConcurrentCalls=1,
        //      timestamp=1707436800000,
        //      callIds=[M]
        //  },
        //  {
        //      customerId=3,
        //      date=2024-02-10,
        //      maxConcurrentCalls=1,
        //      timestamp=1707523200000,
        //      callIds=[M]
        //  }
        // ]
    }

    private static void test8() {
        System.out.println("\n--- Test Case 8 ---");
        List<Call> test8 = Arrays.asList(
                new Call(1, "A", 1707436800000L, 1707696000000L)   // Feb 9 00:00 - Feb 12 00:00
        );
        List<Result> res8 = (new Solution()).findMaxConcurrentCalls(test8);
        System.out.println(res8);
        // Expected:
        // [
        //   {
        //     customerId=1,
        //     date=2024-02-09,
        //     maxConcurrentCalls=1,
        //     timestamp=1707436800000,
        //     callIds=[A]
        //   },
        //   {
        //     customerId=1,
        //     date=2024-02-10,
        //     maxConcurrentCalls=1,
        //     timestamp=1707523200000,
        //     callIds=[A]
        //   },
        //   {
        //     customerId=1,
        //     date=2024-02-11,
        //     maxConcurrentCalls=1,
        //     timestamp=1707609600000,
        //     callIds=[A]
        //   }
        // ]
    }
}
```
