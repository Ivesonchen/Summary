# Evaluate JSON Expression Tree

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | EASY |
| Topics | RECURSION |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/694f5cb393309f91cc14412c/practice?questionId=694f5ef093309f91cc14412f |

## Problem

Given a mathematical expression represented as a JSON object, evaluate its value. The expression is encoded as a binary expression tree with these rules:

1. **Constant node**: `operation` is `"CONSTANT_NUMBER"` and `value` is an integer.

2. **Operator node**: `operation` is one of  `"ADD"`, `"SUBTRACT"`, `"MULTIPLY"`, or `"DIVIDE"`. And  `inputs` is a list of **exactly two** child nodes, each of which is itself a valid expression tree node.

Example expression tree response in JSON format:
```json
{
  "operation": "ADD",
  "inputs": [
    {
      "operation": "CONSTANT_NUMBER",
      "value": 5
    },
    {
      "operation": "CONSTANT_NUMBER",
      "value": 3
    },
  ]
}

```

**Constraints:**
- All node values and intermediate results fit in the 32-bit signed integer range.
- The expression tree is guaranteed to be valid and complete.
- All expressions are valid, and integer division **must truncate toward zero**.
- Each operator node has exactly two inputs.

**Example 1:**

> **Input:**
> {
&nbsp;&nbsp;"operation":"MULTIPLY",
&nbsp;&nbsp;"inputs":[
&nbsp;&nbsp;&nbsp;&nbsp;{
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"operation":"SUBTRACT",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"inputs":[
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":10},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":4}
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;]
&nbsp;&nbsp;&nbsp;&nbsp;},
&nbsp;&nbsp;&nbsp;&nbsp;{
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"operation":"ADD",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"inputs":[
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":2},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":3}
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;]
&nbsp;&nbsp;&nbsp;&nbsp;}
&nbsp;&nbsp;]
}
> **Output:** 30
> **Explanation:** The expression represents (10 - 4) * (2 + 3). Evaluating the tree yields 30.

**Example 2:**

> **Input:**
> {
&nbsp;&nbsp;"operation":"ADD",
&nbsp;&nbsp;"inputs":[
&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":5},
&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":3}]
}
> **Output:** 8

**Example 3:**

> **Input:**
> {
&nbsp;&nbsp;"operation":"DIVIDE",
&nbsp;&nbsp;"inputs":[
&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":7},
&nbsp;&nbsp;&nbsp;&nbsp;{"operation":"CONSTANT_NUMBER","value":2}
&nbsp;&nbsp;]
}
> **Output:** 3

## 推荐算法

**后序求值，按输入顺序应用二元运算**

JSON 树已经用父子关系给出了运算顺序，常量是递归终点。父节点只需要两个孩子各自的整数值。减法和除法不能交换左右输入，尤其是负数相除要按 Java 整数除法向零截断。

表达式树有 n 个节点、高度 h。每个节点只计算一次，时间 O(n)，递归栈占 O(h) 空间。

## 伪代码

```text
读取当前对象的 operation
    若为 CONSTANT_NUMBER，把 value 当作整数直接返回
    否则从 inputs 依次取第一个和第二个子表达式，递归求出左值和右值
    ADD 返回两者之和，MULTIPLY 返回两者之积
    SUBTRACT 返回左值减右值，DIVIDE 返回左值除以右值后向零截断的整数
    不认识的操作抛出 IllegalArgumentException
从根对象开始求值，返回根的整数结果
```

## Solution

```java
import java.util.*;

public class Solution {
    public int evaluate(Map<String, Object> node) {
        String operation = (String) node.get("operation");

        if ("CONSTANT_NUMBER".equals(operation)) {
            Object valueObj = node.get("value");
            return ((Number) valueObj).intValue();
        }

        List<Object> inputs = (List<Object>) node.get("inputs");
        Map<String, Object> leftNode = (Map<String, Object>) inputs.get(0);
        Map<String, Object> rightNode = (Map<String, Object>) inputs.get(1);

        int left = evaluate(leftNode);
        int right = evaluate(rightNode);

        switch (operation) {
        case "ADD":
            return left + right;
        case "SUBTRACT":
            return left - right;
        case "MULTIPLY":
            return left * right;
        case "DIVIDE":
            return left / right;
        default:
            throw new IllegalArgumentException("Unknown operation: " + operation);
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println(" ========= Test 1: 5 + 3 =========");
        Solution solution = new Solution();
        Map<String, Object> t1 = Map.of("operation", "ADD", "inputs",
                List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 5),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 3)));
        System.out.println(solution.evaluate(t1)); // Expected: 8
    }

    private static void test2() {
        System.out.println(" ========= Test 2: (10 - 4) * (2 + 3) =========");
        Solution solution = new Solution();
        Map<String, Object> t2 = Map.of("operation", "MULTIPLY", "inputs", List.of(
                Map.of("operation", "SUBTRACT", "inputs",
                        List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 10),
                                Map.of("operation", "CONSTANT_NUMBER", "value", 4))),
                Map.of("operation", "ADD", "inputs", List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 2),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 3)))));
        System.out.println(solution.evaluate(t2)); // Expected: 30
    }

    private static void test3() {
        System.out.println(" ========= Test 3: 7 / 2 =========");
        Solution solution = new Solution();
        Map<String, Object> t3 = Map.of("operation", "DIVIDE", "inputs",
                List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 7),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 2)));
        System.out.println(solution.evaluate(t3)); // Expected: 3
    }

    private static void test4() {
        System.out.println(" ========= Test 4: -5 - 3 =========");
        Solution solution = new Solution();
        Map<String, Object> t4 = Map.of("operation", "SUBTRACT", "inputs",
                List.of(Map.of("operation", "CONSTANT_NUMBER", "value", -5),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 3)));
        System.out.println(solution.evaluate(t4)); // Expected: -8
    }

    private static void test5() {
        System.out.println(" ========= Test 5: (3 * 4) + (20 / 5) =========");
        Solution solution = new Solution();
        Map<String, Object> t5 = Map.of("operation", "ADD", "inputs", List.of(
                Map.of("operation", "MULTIPLY", "inputs",
                        List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 3),
                                Map.of("operation", "CONSTANT_NUMBER", "value", 4))),
                Map.of("operation", "DIVIDE", "inputs", List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 20),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 5)))));
        System.out.println(solution.evaluate(t5)); // Expected: 16
    }
}
```
