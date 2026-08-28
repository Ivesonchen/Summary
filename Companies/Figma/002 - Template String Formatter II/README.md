# Template String Formatter II

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/6a0616e2e94b1341e4df5dd8/practice?questionId=69d18cb017b72775cc49c0c4 |

## Problem

You are given a `text` string that may contain two types of template expressions:

1. **Variable placeholders** in the form `"{varName}"`.
2. **Plural format blocks** in the form `"{varName, plural, one{# singularText} other{# pluralText}}"`.

You are also given two lists `keys` and `values`, where each `keys[i]` maps to `values[i]`.

For a variable placeholder `"{varName}"`, replace it with the corresponding value.

For a plural block:

* Interpret the value of `varName` as a non-negative integer count.
* Use the `one` branch if the count equals `1`. Otherwise, use the `other` branch.
* Within the selected branch, replace every `'#'` character with the count value.

You may assume:

* Every referenced variable exists in `keys`
* All placeholders and plural blocks are well-formed
* Plural blocks are not nested
* Variable values are plain strings and do not contain placeholders or plural blocks

Return the fully formatted string.

**Constraints:**

* 1 ≤ length of `text` ≤ `$$10^4$$`
* Variable names use only lowercase English letters `['a'-'z']`
* Variable names are non-empty
* 0 ≤ length of `keys` ≤ 100
* Values used as plural counts are valid non-negative integer strings

**Example 1:**

> **Input:** text = "I have {count, plural, one{# dog} other{# dogs}}.", keys = ["count"], values = ["1"]
> **Output:** "I have 1 dog."
> **Explanation:** The count is 1, so the singular form is used, and the '#' token is replaced by the digit 1.

**Example 2:**

> **Input:** text = "I have {count, plural, one{# dog} other{# dogs}}.", keys = ["count"], values = ["5"]
> **Output:** "I have 5 dogs."

**Example 3:**

> **Input:** text = "{name} has {count, plural, one{# cat} other{# cats}}.", keys = ["name", "count"], values = ["Alice", "2"]
> **Output:** "Alice has 2 cats."

## Signature

```java
public String translate(String text, List<String> keys, List<String> values)
```

## Test cases

**Case 1**

```
Input:    text = "I have {count, plural, one{# dog} other{# dogs}}."
Input:    keys = ["count"]
Input:    values = ["1"]
Expected: "I have 1 dog."
```

**Case 2**

```
Input:    text = "I have {count, plural, one{# dog} other{# dogs}}."
Input:    keys = ["count"]
Input:    values = ["5"]
Expected: "I have 5 dogs."
```

**Case 3**

```
Input:    text = "{name} has {count, plural, one{# cat} other{# cats}}."
Input:    keys = ["name", "count"]
Input:    values = ["Alice", "2"]
Expected: "Alice has 2 cats."
```

**Case 4**

```
Input:    text = "There {count, plural, one{is # item} other{are # items}} in the cart."
Input:    keys = ["count"]
Input:    values = ["0"]
Expected: "There are 0 items in the cart."
```

**Case 5**

```
Input:    text = "Hello {name}!"
Input:    keys = ["name"]
Input:    values = ["Bob"]
Expected: "Hello Bob!"
```

**Case 6**

```
Input:    text = "{a, plural, one{# apple} other{# apples}} and {b, plural, one{# banana} other{# bananas}}"
Input:    keys = ["a", "b"]
Input:    values = ["1", "3"]
Expected: "1 apple and 3 bananas"
```

**Case 7**

```
Input:    text = "{n, plural, one{a single item} other{multiple items}}"
Input:    keys = ["n"]
Input:    values = ["5"]
Expected: "multiple items"
```
