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

## 推荐算法

**比较相邻调用栈的最长公共前缀**

两个样本中，只有从最外层开始连续相同的栈帧可以视为同一次调用。分叉之后即使函数同名也要重新进入。旧调用先从内往外结束，新调用再从外往内开始，所有变化都记在当前采样时刻。

输入总字符数 N，最大单次样本长度 L，输出总字符数 B。时间 O(N + B)，辅助空间 O(L)，输出占 O(B)。

## 伪代码

```text
把上一次调用栈设为空，按时间顺序读取样本
    按第一个冒号拆出时间和调用栈，空串表示没有栈帧
    把栈按箭头拆成从外到内的帧，逐层比较得到公共前缀长度 p
    从旧栈最内层倒退到下标 p，逐帧输出 end:当前时间:函数名
    从新栈下标 p 前进到最内层，逐帧输出 start:当前时间:函数名
    保存新栈供下一次比较
返回事件列表，不为末次样本仍在执行的函数补结束事件
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> stackEvents(List<String> samples) {
        List<String> events = new ArrayList<>();
        List<String> prevStack = new ArrayList<>();

        for (String sample : samples) {
            String[] parts = sample.split(":", 2);
            String time = parts[0];
            String stackTrace = parts.length > 1 ? parts[1] : "";

            List<String> currStack = new ArrayList<>();
            if (!stackTrace.isEmpty()) {
                String[] frames = stackTrace.split("->");
                for (String frame : frames) {
                    currStack.add(frame);
                }
            }

            // Find common prefix length
            int len = 0;
            while (len < prevStack.size() && len < currStack.size()
                    && prevStack.get(len).equals(currStack.get(len))) {
                len++;
            }

            // Generate end events for functions that disappeared
            for (int i = prevStack.size() - 1; i >= len; i--) {
                events.add("end:" + time + ":" + prevStack.get(i));
            }

            // Generate start events for new functions
            for (int i = len; i < currStack.size(); i++) {
                events.add("start:" + time + ":" + currStack.get(i));
            }

            prevStack = currStack;
        }

        return events;
    }
}
```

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
