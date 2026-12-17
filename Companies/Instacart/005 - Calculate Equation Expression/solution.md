# Calculate Equation Expression

| Field | Value |
| --- | --- |
| Company | Instacart |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/instacart/coding-questions/68811adbf96758aa78e1d686/practice?questionId=68811ae3f96758aa78e1d687 |

## Problem

You are given a string array `arr` where the first element of it is the `target`, which is the name of a variable whose value you need to compute. The remaining elements each describe an assignment in the format:

```
variable = expression
```

Here, `expression` is either an **integer constant** or **another variable name**. The value of a `variable` may be a direct integer or may depend on a chain of assignments referencing other variables.  For example, `"T1 = 5"` and `"T2 = T1"`.

You may assume that all assignments are valid, and each variable is assigned **exactly once**. Return the string representation of the `target` value by resolving all dependencies.

**Constraints:**

* `arr.length` ≥ 2
* The first element of `arr` is the target variable (a non-empty string).
* All variable names are non-empty and assigned **exactly once**.
* There are **no cycles** or undefined variables.
* All values and results are strings representing integers, and are within the range \[`$$-10^3$$`, `$$10^3$$`].

**Example 1:**

> **Input:** arr = \["T2", "T1 = 5", "T2 = T1"]
> **Output:** "5"
> **Explanation:** The target value for "T2" can be determined as T2 = T1 = 5.

**Example 2:**

> **Input:** arr = \["X", "X = -10"]
> **Output:** "10"

**Example 3:**

> **Input:** arr = \["T3", "T1 = 2", "T2 = T1", "T3 = T2"]
> **Output:** "2"

## 推荐算法

**建立赋值表，迭代追踪目标变量的依赖链**

每条等式右侧只有一个整数或另一个变量，因此只要跟随目标所在的一条链。先把所有等式登记完，就不怕被引用的变量写在后面。示例二漏了负号，这里按赋值语义和测试用例把 X = -10 解析成「-10」。

输入总字符数为 L。每条等式解析一次，目标链无环，建表和查找的平均时间 O(L)，空间 O(L)，追踪时不需要递归栈。

## 伪代码

```text
把数组第一项记作当前要解析的变量
依次拆开其余等式，去掉等号两侧的空白
    在表中保存左侧变量和右侧表达式的对应关系
只要当前项仍是表里的变量，就用它的右侧表达式替换当前项
题目保证没有循环或缺失定义，停止时得到带符号整数
将整数转成规范的十进制字符串返回
```

## Solution

```java
import java.util.*;

class Solution {
    public String resolveExpression(String[] arr) {
        Map<String, String> assigned = new HashMap<>();
        for (int i = 1; i < arr.length; i++) {
            String row = arr[i];
            int split = row.indexOf('=');
            String name = row.substring(0, split).trim();
            String expression = row.substring(split + 1).trim();
            assigned.put(name, expression);
        }
        String current = arr[0];
        while (assigned.containsKey(current)) current = assigned.get(current);
        return Integer.toString(Integer.parseInt(current));
    }
}
```

## Signature

```java
public String resolveExpression(String[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = ["T2", "T1 = 5", "T2 = T1"]
Expected: "5"
```

**Case 2**

```
Input:    arr = ["X", "X = -10"]
Expected: "-10"
```

**Case 3**

```
Input:    arr = ["T3", "T1 = 2", "T2 = T1", "T3 = T2"]
Expected: "2"
```

**Case 4**

```
Input:    arr = ["Y", "X = 3", "Y = X"]
Expected: "3"
```

**Case 5**

```
Input:    arr = ["T5", "T1 = 1", "T2 = T1", "T3 = T2", "T4 = T3", "T5 = T4"]
Expected: "1"
```

**Case 6**

```
Input:    arr = ["Z", "A = 1", "B = A", "C = B", "Z = C"]
Expected: "1"
```
