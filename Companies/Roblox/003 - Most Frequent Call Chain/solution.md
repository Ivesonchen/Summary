# Most Frequent Call Chain

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ac0a961bf7d2097f647ee1/practice?questionId=68ac0aa71bf7d2097f647ee2 |

## Problem

A software system logs its execution traces as a sequence of program events, where each event records either a **function call** or a **function return**. Each entry in the input list `traces` is one of:

* `"-> function_name"`: indicates that `function_name` has been **called** and is added to the call chain.
* `"<- function_name"`: indicates that `function_name` has **returned** and is removed from the top of the call chain.

At any point, the **call chain** represents the list of active function calls, ordered from the first called (bottom) to the most recent (top). Every time a function is called (i.e., for every `"-> function_name"` in `traces`), record the current call chain immediately after the call.

Your task is to find the **most frequently occurring call chain** across the execution. The call chain should be output as a list of function names, from first called to last called, joined by `" -> "`.

If multiple call chains appear with the **same maximum frequency**, return the one with the **greatest depth** (most functions on the chain). And the result is guaranteed to be unique after applying these rules.

Return a string array of length 2, where:

* The first element is a single string representing the call chain.
* The second element is a string indicating the number of times this chain occurs.

**Constraints:**

* 1 ≤ `traces.length` ≤ `$$10^5$$`
* Each element in `traces` is a string in the format `"-> function_name"` or `"<- function_name"`.
* `function_name` contains only alphanumeric characters and underscores.
* The trace sequence is valid (no unmatched calls or returns).

**Example 1:**

> **Input:** traces = \["-> main", "-> onButtonPress", "-> validateUserInput", "<- validateUserInput", "-> validateUserInput", "<- validateUserInput", "<- onButtonPress", "-> onKeyboardInput", "<- onKeyboardInput", "<- main"]
> **Output:** \["main -> onButtonPress -> validateUserInput", "2"]
> **Explanation:** The function call traces are shown below:
> ```java
> -> main
>     -> onButtonPress
>         -> validateUserInput
>         <- validateUserInput
>         -> validateUserInput
>         <- validateUserInput
>     <- onButtonPress
>     -> onKeyboardInput
>     <- onKeyboardInput
> <- main
> ```
>  The call chain "main -> onButtonPress -> validateUserInput" appears twice, which is more than any other call chains.

**Example 2:**

> **Input:** traces = \["-> func1", "-> func2", "<- func2", "-> func2", "<- func2", "<- func1"]
> **Output:** \["func1 -> func2", "2"]

**Example 3:**
> **Input:** traces = \["-> level1", "-> level2", "-> level3", "-> level4", "<- level4", "<- level3", "<- level2", "-> level2", "-> level3", "-> level4", "<- level4", "<- level3", "<- level2", "<- level1"]
> **Output:** \["level1 -> level2 -> level3 -> level4", "2"]

## 推荐算法

**用前缀树共享调用栈，按调用次数和深度选出最佳节点**

相同的调用链由相同的上级链和函数名唯一确定。把一次调用看成走到子节点，返回看成退回父节点，就不用在每次调用后复制整条栈。只有进入函数才给节点计数，最终只展开获胜的那条链。

设日志总字符数为 L。每次调用或返回只走一条树边，按函数名做哈希查找，含结果拼接的平均时间 O(L)，空间 O(L)。

## 伪代码

```text
建立代表空调用栈的根，当前位置在根，暂时没有最佳链
按顺序读取日志
    函数返回时退回当前节点的父节点，不增加次数
    调用函数时，在当前节点下找到或创建同名子节点，记下父节点及深度
        移到该子节点，把整条链的出现次数加 1
        若次数更多，或次数相同但深度更大，就把它记为最佳链
从最佳节点沿父指针回到根，逆序得到从外到内的函数名
用「 -> 」连接函数名，返回 [调用链，次数字符串]
```

## Solution

```java
import java.util.*;

class Solution {
    private static class Chain {
        final Chain parent;
        final String function;
        final int depth;
        final Map<String, Chain> children = new HashMap<>();
        int count;

        Chain(Chain parent, String function) {
            this.parent = parent;
            this.function = function;
            this.depth = parent == null ? 0 : parent.depth + 1;
        }

        Chain call(String name) {
            return children.computeIfAbsent(name, key -> new Chain(this, key));
        }
    }

    public String[] findMostFrequentCallStack(List<String> traces) {
        Chain root = new Chain(null, "");
        Chain current = root;
        Chain best = root;
        for (String trace : traces) {
            if (trace.startsWith("<- ")) {
                current = current.parent;
                continue;
            }
            current = current.call(trace.substring(3));
            current.count++;
            if (current.count > best.count ||
                    (current.count == best.count && current.depth > best.depth)) {
                best = current;
            }
        }
        Deque<String> names = new ArrayDeque<>();
        for (Chain p = best; p != root; p = p.parent) {
            names.addFirst(p.function);
        }
        return new String[]{String.join(" -> ", names), Integer.toString(best.count)};
    }
}
```

## Signature

```java
public String[] findMostFrequentCallStack(List<String> traces)
```

## Test cases

**Case 1**

```
Input:    traces = ["-> main", "-> onButtonPress", "-> validateUserInput", "<- validateUserInput", "-> validateUserInput", "<- validateUserInput", "<- onButtonPress", "-> onKeyboardInput", "<- onKeyboardInput", "<- main"]
Expected: ["main -> onButtonPress -> validateUserInput", "2"]
```

**Case 2**

```
Input:    traces = ["-> func1", "-> func2", "<- func2", "-> func2", "<- func2", "<- func1"]
Expected: ["func1 -> func2", "2"]
```

**Case 3**

```
Input:    traces = ["-> level1", "-> level2", "-> level3", "-> level4", "<- level4", "<- level3", "<- level2", "-> level2", "-> level3", "-> level4", "<- level4", "<- level3", "<- level2", "<- level1"]
Expected: ["level1 -> level2 -> level3 -> level4", "2"]
```

**Case 4**

```
Input:    traces = ["-> main", "-> processA", "-> handleRequest", "<- handleRequest", "<- processA", "-> processB", "-> handleRequest", "<- handleRequest", "<- processB", "-> processA", "-> handleRequest", "<- handleRequest", "<- processA", "<- main"]
Expected: ["main -> processA -> handleRequest", "2"]
```

**Case 5**

```
Input:    traces = ["-> onlyFunction", "<- onlyFunction"]
Expected: ["onlyFunction", "1"]
```

**Case 6**

```
Input:    traces = ["-> func", "<- func", "-> func", "<- func", "-> func", "<- func"]
Expected: ["func", "3"]
```

**Case 7**

```
Input:    traces = ["-> root", "-> child1", "<- child1", "-> child1", "<- child1", "-> child2", "-> grandchild", "<- grandchild", "<- child2", "-> child2", "-> grandchild", "<- grandchild", "<- child2", "<- root"]
Expected: ["root -> child2 -> grandchild", "2"]
```
