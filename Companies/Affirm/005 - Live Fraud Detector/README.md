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
