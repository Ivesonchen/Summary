# Event Logger with Rate Limiting

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68edc9bc5abdefad4f6693fb/practice?questionId=68edc9c15abdefad4f6693fc |

## Problem

You are developing a rate-limited event logger for a streaming system. Each event has a `name` and a `timestamp`, arriving in **non-decreasing** order of `timestamp`. To avoid excessive output, the system must enforce that an event name is printed only if no event with the same name has been printed in the last `window` seconds.

Implement the `EventLogger` class:

* `EventLogger(int window)` Initializes the logger with a cooldown window, `window`, representing the **minimum** interval (in seconds) that must pass before the same event name can be printed again.

* `String printEvent(String name, int timestamp)` Receives an event with parameters `name` and `timestamp`. Returns the event name if it can be printed (i.e., no event with the same name has been printed in the last window seconds). If the event is suppressed, return an empty string.

**Constraints:**

* 1 ≤ `window` ≤ `$$10^4$$`
* Up to `$$10^5$$` calls to `printEvent` will be made.

**Example:**
> **Input:**
> ["EventLogger", "printEvent", "printEvent", "printEvent", "printEvent", "printEvent"]
> [[60], ["A", 1], ["B", 10], ["A", 30], ["A", 62], ["B", 65]]
>
> **Output:**
> ["", "A", "B", "", "A", ""]
>
> **Explanation:**
> - `EventLogger logger = new EventLogger(60);`   
> - `logger.printEvent(new Event("A", 1));`               // Returns "A". 
> - `logger.printEvent(new Event("B", 10));`              // Returns "B". 
> - `logger.printEvent(new Event("A", 30));`              // Returns "". 
> - `logger.printEvent(new Event("A", 62));`              // Returns "A". 
> - `logger.printEvent(new Event("B", 65));`              // Returns "".

## Signature

```java
public String printEvent(String name, int timestamp)
```

## Test cases

**Case 1**

```
# EventLogger
Input:    arg0 = 60
Expected: null
# printEvent
Input:    name = "A"
Input:    timestamp = 1
Expected: "A"
# printEvent
Input:    name = "B"
Input:    timestamp = 10
Expected: "B"
# printEvent
Input:    name = "A"
Input:    timestamp = 30
Expected: ""
# printEvent
Input:    name = "A"
Input:    timestamp = 62
Expected: "A"
# printEvent
Input:    name = "B"
Input:    timestamp = 65
Expected: ""
```

**Case 2**

```
# EventLogger
Input:    arg0 = 10
Expected: null
# printEvent
Input:    name = "C"
Input:    timestamp = 0
Expected: "C"
# printEvent
Input:    name = "C"
Input:    timestamp = 9
Expected: ""
# printEvent
Input:    name = "C"
Input:    timestamp = 10
Expected: "C"
# printEvent
Input:    name = "D"
Input:    timestamp = 11
Expected: "D"
# printEvent
Input:    name = "C"
Input:    timestamp = 20
Expected: "C"
```

**Case 3**

```
# EventLogger
Input:    arg0 = 20
Expected: null
# printEvent
Input:    name = "X"
Input:    timestamp = 0
Expected: "X"
# printEvent
Input:    name = "Y"
Input:    timestamp = 5
Expected: "Y"
# printEvent
Input:    name = "Z"
Input:    timestamp = 10
Expected: "Z"
# printEvent
Input:    name = "X"
Input:    timestamp = 15
Expected: ""
# printEvent
Input:    name = "Y"
Input:    timestamp = 24
Expected: ""
# printEvent
Input:    name = "X"
Input:    timestamp = 20
Expected: "X"
# printEvent
Input:    name = "Z"
Input:    timestamp = 30
Expected: "Z"
# printEvent
Input:    name = "Y"
Input:    timestamp = 35
Expected: "Y"
# printEvent
Input:    name = "X"
Input:    timestamp = 39
Expected: ""
```

**Case 4**

```
# EventLogger
Input:    arg0 = 1
Expected: null
# printEvent
Input:    name = "A"
Input:    timestamp = 100
Expected: "A"
# printEvent
Input:    name = "A"
Input:    timestamp = 100
Expected: ""
# printEvent
Input:    name = "B"
Input:    timestamp = 100
Expected: "B"
# printEvent
Input:    name = "A"
Input:    timestamp = 101
Expected: "A"
# printEvent
Input:    name = "B"
Input:    timestamp = 101
Expected: "B"
```

**Case 5**

```
# EventLogger
Input:    arg0 = 5
Expected: null
# printEvent
Input:    name = "A"
Input:    timestamp = 10
Expected: "A"
# printEvent
Input:    name = "B"
Input:    timestamp = 10
Expected: "B"
# printEvent
Input:    name = "A"
Input:    timestamp = 10
Expected: ""
# printEvent
Input:    name = "A"
Input:    timestamp = 14
Expected: ""
# printEvent
Input:    name = "A"
Input:    timestamp = 15
Expected: "A"
```
