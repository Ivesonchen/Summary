# String Replacement

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER, STRING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688bd3c53867670cfb894185/practice?questionId=688bd40e3867670cfb894186 |

## Problem

You are asked to implement a custom version of the standard string replace operation without using any built-in substring, slice, or replace functions.

Given three inputs:

* `source`: the original text
* `target`: a substring to find within `source`
* `replacement`: the string to substitute in place of each occurrence of `target`

Return a new string where **every non-overlapping** occurrence of `target` in `source` is replaced by `replacement`. 

**Constraints:**

* `$$0$$` ≤ `source.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `target.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `replacement.length` ≤ `$$10^5$$`

**Example 1:**

> **Input:** source = "hello world", target = "world", replacement = "java"
> **Output:** "hello java"
> **Explanation:** The substring "world" begins at index 6. Replacing it with "java" yields "hello java".

**Example 2:**

> **Input:** source = "abc abc abc", target = "abc", replacement = "xyz"
> **Output:** "xyz xyz xyz"

**Example 3:**

> **Input:** source = "hello world", target = "xyz", replacement = "abc"
> **Output:** "hello world"

## Signature

```java
public String replace(String source, String target, String replacement)
```

## Test cases

**Case 1**

```
Input:    source = "hello world"
Input:    target = "world"
Input:    replacement = "java"
Expected: "hello java"
```

**Case 2**

```
Input:    source = "abc abc abc"
Input:    target = "abc"
Input:    replacement = "xyz"
Expected: "xyz xyz xyz"
```

**Case 3**

```
Input:    source = "hello world"
Input:    target = "xyz"
Input:    replacement = "abc"
Expected: "hello world"
```

**Case 4**

```
Input:    source = "hello world world"
Input:    target = "world"
Input:    replacement = ""
Expected: "hello  "
```

**Case 5**

```
Input:    source = "cat dog"
Input:    target = "cat"
Input:    replacement = "elephant"
Expected: "elephant dog"
```

**Case 6**

```
Input:    source = "ababab"
Input:    target = "aba"
Input:    replacement = "xyz"
Expected: "xyzbab"
```

**Case 7**

```
Input:    source = ""
Input:    target = "abc"
Input:    replacement = "xyz"
Expected: ""
```

**Case 8**

```
Input:    source = "test"
Input:    target = "test"
Input:    replacement = "replaced"
Expected: "replaced"
```
