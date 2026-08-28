# Prefix to Postfix

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | STACK |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/678069276fee41e51af73ddd/practice?questionId=67806bd26fee41e51af73dde |

## Problem

Given a string prefix expression, convert it to the corresponding postfix expression. 
- A **prefix expression** is one where the operator precedes its operands. For example, "*+AB-CD" corresponds to the infix expression "(A+B) * (C-D)".
- A **postfix expression** is one where the operator follows its operands. For example, "AB+CD-*" corresponds to the same infix expression "(A+B) * (C-D)".

Assume the input only contains single-digit numbers, single uppercase letters, and operators (`+`, `-`, `*`, `/`). The input will always be a valid prefix expression.

**Constraints:**
- The length of the prefix expression will be between 1 and 100.
- The expression contains only single-digit numbers, uppercase letters, and the operators `+`, `-`, `*`, `/`.

**Example 1:**
> **Input:** "+12"
**Output:** "12+"
**Explanation:** The prefix expression "+12" equals to infix expression "1+2", which can be converted to the postfix expression "12+".

**Example 2:**
> **Input:** "-\*345"
**Output:** "34\*5-"
**Explanation:** The prefix expression "-\*345" equals to infix expression "3\*4-5", which can be converted to the postfix expression "34\*5-".

**Example 3:**
> **Input:** "\*+AB-CD"
**Output:** "AB+CD-\*"
**Explanation:** The prefix expression "\*+AB-CD" equals to infix expression "(A+B)\*(C-D)", which can be converted to the postfix expression "AB+CD-\*".

## Signature

```java
public String prefixToPostfix(String prefix)
```

## Test cases

**Case 1**

```
Input:    prefix = "+12"
Expected: "12+"
```

**Case 2**

```
Input:    prefix = "-*345"
Expected: "34*5-"
```

**Case 3**

```
Input:    prefix = "*+AB-CD"
Expected: "AB+CD-*"
```

**Case 4**

```
Input:    prefix = "*-+6789"
Expected: "67+8-9*"
```

**Case 5**

```
Input:    prefix = "+*-/12345"
Expected: "12/3-4*5+"
```
