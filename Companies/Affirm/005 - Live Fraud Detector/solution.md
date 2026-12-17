# Live Fraud Detector

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6a594182665efda9311fa413/practice?questionId=6a5941a8665efda9311fa417 |

## Problem

An underwriting system receives customer events one at a time. Implement `DistinctPIIValuesCounter` to track the number of **distinct** *PII (Personally Identifiable Information)* values found across all underwriting events processed so far.

Each event is represented by a `String[]` with exactly five elements: `[eventType, address, phone, email, ssn]`. The `address`, `phone`, `email`, and `ssn` elements are PII fields.

Implement the `DistinctPIIValuesCounter` class:

* `DistinctPIIValuesCounter()` initializes the counter with no recorded PII values.

* `void handleEvent(String[] event)` processes one event in stream order.

  * If `eventType` is `"underwriting"`, record each non-empty value in `address` through `ssn`. Each distinct value is recorded only once, even if it appears in multiple fields or multiple underwriting events. PII values are compared exactly as provided. Comparisons are case-sensitive, and values are not trimmed or normalized.
  * If `eventType` is `"fraud_flag"`, ignore the event.

* `int getTotalUniquePIIValues()` returns the number of distinct PII values recorded from all underwriting events processed so far.

**Constraints:**

- `event.length` == 5.
- `event[0]` is either `"underwriting"` or `"fraud_flag"`.
- `event[1]` through `event[4]` are strings and may be empty.
- At most 10<sup>5</sup> calls to `handleEvent` will be made.
- Each PII string has a length between 0 and 100.

**Example:**

> **Input:**
> ["DistinctPIIValuesCounter", "handleEvent", "handleEvent", "handleEvent", "getTotalUniquePIIValues"]
> [[], [["underwriting", "123 Main St", "111", "a@example.com", "999"]], [["fraud_flag", "456 King St", "", "", ""]], [["underwriting", "123 Main St", "222", "b@example.com", "999"]], []]
>
> **Output:**
> [null, null, null, null, 6]
>
> **Explanation:**
> - `counter = new DistinctPIIValuesCounter();`
> - `counter.handleEvent(["underwriting", "123 Main St", "111", "a@example.com", "999"]);`
> - `counter.handleEvent(["fraud_flag", "456 King St", "", "", ""]);` // Fraud flag events are ignored.
> - `counter.handleEvent(["underwriting", "123 Main St", "222", "b@example.com", "999"]);` // "123 Main St" and "999" are already recorded, so only "222" and "b@example.com" are added.
> - `counter.getTotalUniquePIIValues();` // Returns 6.

## 推荐算法

**跨事件共享一个去重集合**

统计目标是核保事件里出现过的不同字段值总数，不是事件数或每个字段的种类数。把所有非空值放在同一个集合中，跨字段、跨事件的重复都只计一次。

设一条事件的字段总长度为 L，处理时间平均 O(L)，查询时间 O(1)，空间与不同非空值的总长度成正比。

## 伪代码

```text
初始化时创建一个空集合，之后每次事件都用同一份
新事件到来时，若首字段不是 underwriting，直接结束
从第二个字段开始逐个查看：
    跳过缺失值和空字符串，其余值加入集合
查询时返回集合大小，不清空历史
```

## Solution

```java
import java.util.*;

class DistinctPIIValuesCounter {
    private final Set<String> uniquePii = new HashSet<>();

    public DistinctPIIValuesCounter() {
    }

    public void handleEvent(String[] event) {
        if (!"underwriting".equals(event[0])) {
            return;
        }

        for (int index = 1; index < event.length; index++) {
            addIfPresent(event[index]);
        }
    }

    public int getTotalUniquePIIValues() {
        return uniquePii.size();
    }

    private void addIfPresent(String value) {
        if (value != null && !value.isEmpty()) {
            uniquePii.add(value);
        }
    }
}
```

## Signature

```java
public void handleEvent(String[] event)
public int getTotalUniquePIIValues()
```

## Test cases

**Case 1**

```
# DistinctPIIValuesCounter
Expected: null
# handleEvent
Input:    event = ["underwriting", "123 Main St", "111", "a@example.com", "999"]
Expected: null
# handleEvent
Input:    event = ["fraud_flag", "456 King St", "", "", ""]
Expected: null
# handleEvent
Input:    event = ["underwriting", "123 Main St", "222", "b@example.com", "999"]
Expected: null
# getTotalUniquePIIValues
Expected: 6
```

**Case 2**

```
# DistinctPIIValuesCounter
Expected: null
# handleEvent
Input:    event = ["underwriting", "SAME", "SAME", "SAME", "SAME"]
Expected: null
# getTotalUniquePIIValues
Expected: 1
# handleEvent
Input:    event = ["underwriting", "SAME", "NEW", "SAME", "NEW"]
Expected: null
# getTotalUniquePIIValues
Expected: 2
# handleEvent
Input:    event = ["underwriting", "NEW", "SAME", "third@example.com", "NEW"]
Expected: null
# getTotalUniquePIIValues
Expected: 3
```

**Case 3**

```
# DistinctPIIValuesCounter
Expected: null
# handleEvent
Input:    event = ["fraud_flag", "Ignored", "P0", "ignored@example.com", "S0"]
Expected: null
# getTotalUniquePIIValues
Expected: 0
# handleEvent
Input:    event = ["underwriting", "Case", "", "A@example.com", ""]
Expected: null
# getTotalUniquePIIValues
Expected: 2
# handleEvent
Input:    event = ["underwriting", "case", "A@example.com", "", "S1"]
Expected: null
# getTotalUniquePIIValues
Expected: 4
```

**Case 4**

```
# DistinctPIIValuesCounter
Expected: null
# handleEvent
Input:    event = ["underwriting", "", "", "", ""]
Expected: null
# getTotalUniquePIIValues
Expected: 0
# handleEvent
Input:    event = ["underwriting", "only", "only", "only", "only"]
Expected: null
# getTotalUniquePIIValues
Expected: 1
```
