# Same Word of HTML Labels

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ae8e14c8631a6568126dd7/practice?questionId=68aebce1c8631a6568126eb4 |

## Problem

You are given the roots of two N-ary trees, each representing a hierarchical HTML-like label structure. In this structure, every label can contain either:

* A **non-empty string value**, which appears only in labels without any children, or
* **No string value** (empty or null `text`) but can group together one or more child labels, arranged from top to bottom.

A **leaf label** is any label that holds a non-empty string and does not contain any child labels. All other labels are simply used for grouping and their `text` should be considered empty or ignored.

Your task is to extract the text values of all leaf labels from top to bottom, and concatenate them in their appearance order within the structure.

Return `true` if the resulting strings for both label structures are **identical** (matching in both case and character order). Otherwise, return `false`. 

The HTML label data structure is as follows:

```java
class HtmlLabel {
    String text;
    List<HtmlLabel> children;
    ...
}
```

**Constraints**
* Every leaf label contains a non-empty string of up to 100 characters.
* The top-to-bottom order of children must be preserved.
* 0 ≤ number of labels in each structure ≤ `$$10^5$$`

 **Example**
> **Input:**
> ```js
>      Label 1:
>          <root>
>              <container>
>                  <div> "He" </div>
>                  <div> "llo" </div>
>              </container>
>              <p> "World" </p>
>          </root>
> 
>      Label 2:
>          <root>
>              <div> "Hello" </div>
>              <container>
>                  <span> "Wor" </span>
>                  <span> "ld" </span>
>              </container>
>          </root>
> ```
>
> **Output:**
> true
>
> **Explanation:**
> - In the first structure, the leaf labels are "He" + "llo" + "World" → "HelloWorld".
> - In the second, the leaves are "Hello" + "Wor" + "ld" → "HelloWorld".
>
> The final concatenated strings are equal.
