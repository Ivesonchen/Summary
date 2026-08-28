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
