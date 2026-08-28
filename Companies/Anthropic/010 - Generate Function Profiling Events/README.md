# Generate Function Profiling Events

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | HASH_TABLE, STRING |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/69308191cd79766b0b310224/practice?questionId=69308197cd79766b0b310225 |

## Problem

*(This question is a variation of the LeetCode question [636. Exclusive Time of Functions](https://leetcode.com/problems/exclusive-time-of-functions/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A sampling profiler periodically records the execution state of a single thread.
Each recorded entry in `samples` is a string formatted as `"<time>:<stackTrace>"`, where:

* `time` is a strictly increasing timestamp represented as an integer.
* `stackTrace` is a list of function names separated by `"->"`, ordered from the **outermost** function to the **innermost** currently executing function.
  For example, `"main->worker->parse"` represents `main` calling `worker`, which then calls `parse`.

A stack may be empty (e.g., `"42:"`), meaning no functions are active at that moment.

Between two samples, an **unlimited amount of execution** may occur. Therefore, differences between snapshots must be interpreted to determine which functions have started or ended.

Your task is to convert the sampled stacks into a chronological list of **events**, formatted as `"<type>:<time>:<function>"`, where:

* `type` is either `"start"` or `"end"`.
* `time` is the timestamp of the current sample.
* `function` is the function name.

A function **starts** when it appears in the current stack after the shared prefix with the previous stack.
A function **ends** when it appears in the previous stack after the shared prefix but is missing from the current one.

When emitting `"end"` events, functions must be output from **innermost to outermost**, since an inner function always completes before its caller. Besides,
- A function name may appear multiple times in a stack (such as `"a->b->a->c"`) to represent the recursive call. 
- Each occurrence represents a **distinct call frame** and must be treated independently. 
- Functions that remain active after the final sample do not generate `"end"` events.

**Constraints:**

* 1 ≤ `samples.length` ≤ 1000
* Timestamps in `samples` appear in strictly increasing order.
* Function names consist of alphanumeric characters or underscores.

**Example**

**Example 1:**

> **Input:** samples = ["10:main->calc", "20:main->calc->helper", "30:main->calc->helper->helper", "40:main->calc->helper", "50:main"]
> **Output:** ["start:10:main", "start:10:calc", "start:20:helper", "start:30:helper", "end:40:helper", "end:50:helper", "end:50:calc"]
> **Explanation:** The call stack snapshot can be interpreted as follows:
> - The first sample activates "main" and "calc". 
> - The next two samples add "helper" calls, including a recursive "helper". 
> -  At time 40, the deepest "helper" ends. 
> -  At time 50, "helper" and "calc" both end while "main" remains active.

**Example 2:**

> **Input:** samples = ["5:main", "10:main->foo", "15:main->foo->bar", "20:main"]
> **Output:** ["start:5:main", "start:10:foo", "start:15:bar", "end:20:bar", "end:20:foo"]

**Example 3:**

> **Input:** samples = ["0:", "10:main", "20:main->process"]
> **Output:** ["start:10:main", "start:20:process"]

## Signature

```java
public List<String> stackEvents(List<String> samples)
```

## Test cases

**Case 1**

```
Input:    samples = ["10:main->calc", "20:main->calc->helper", "30:main->calc->helper->helper", "40:main->calc->helper", "50:main"]
Expected: ["start:10:main", "start:10:calc", "start:20:helper", "start:30:helper", "end:40:helper", "end:50:helper", "end:50:calc"]
```

**Case 2**

```
Input:    samples = ["5:main", "10:main->foo", "15:main->foo->bar", "20:main"]
Expected: ["start:5:main", "start:10:foo", "start:15:bar", "end:20:bar", "end:20:foo"]
```

**Case 3**

```
Input:    samples = ["0:", "10:main", "20:main->process"]
Expected: ["start:10:main", "start:20:process"]
```

**Case 4**

```
Input:    samples = ["10:main->funcA", "20:main->funcB"]
Expected: ["start:10:main", "start:10:funcA", "end:20:funcA", "start:20:funcB"]
```

**Case 5**

```
Input:    samples = ["10:main", "20:main->A", "30:main->A->B", "40:main->A->B->A", "50:main->A->B->A->B", "60:main->A->B", "70:main"]
Expected: ["start:10:main", "start:20:A", "start:30:B", "start:40:A", "start:50:B", "end:60:B", "end:60:A", "end:70:B", "end:70:A"]
```

**Case 6**

```
Input:    samples = ["100:main->init->run"]
Expected: ["start:100:main", "start:100:init", "start:100:run"]
```

**Case 7**

```
Input:    samples = ["10:main->worker", "20:"]
Expected: ["start:10:main", "start:10:worker", "end:20:worker", "end:20:main"]
```
