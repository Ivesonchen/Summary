# Text Box Formatter

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68d566de569e57bd10bbd431/practice?questionId=68d56825569e57bd10bbd432 |

## Problem

*(This question is a variation of the LeetCode question [68. Text Justification](https://leetcode.com/problems/text-justification/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of sentences, where each element in `sentences` is a non-empty string containing printable ASCII characters and spaces.

Return the formatted text as a list of strings, where each sentence appears inside its own ASCII box, using the following formatting rules:

* Each box's inner width is set to the **length of the longest sentence** in `sentences`.
* Each sentence appears **left-aligned** in its box. If the sentence is shorter than the box width, pad the right side with spaces so its visible length matches the box width.
* Each box has borders:

  * The **top and bottom** use a plus sign `'+'` at both corners and hyphens `'-'` for the horizontal edges.
  * The sides use vertical bars `'|'`.
* The output should list all lines in the exact order to be printed: for each sentence, first the top border, then the sentence line, then the bottom border.

Return all lines, including borders and padding, as a list of strings.

**Constraints:**

* 1 ≤ `sentences.length` ≤ 100
* 1 ≤ length of each sentence ≤ 100
* Each sentence contains only printable ASCII characters and spaces.

**Examples**

**Example 1:**

> **Input:** sentences = ["first word", "my second sentence", "now it's third"]
> **Output:** ["+------------------+","|first word        |","+------------------+","|my second sentence|","+------------------+","|now it's third    |","+------------------+"]
> **Explanation:** 
> ```
> +------------------+
> |first word        |
> +------------------+
> |my second sentence|
> +------------------+
> |now it's third    |
> +------------------+
>```
>The longest sentence is "my second sentence" (length 18). Each box is therefore 18 characters wide.
> * "first word" is padded with 8 spaces on the right.
> * "my second sentence" already matches the full width.
> * "now it's third" is padded with 5 spaces on the right.
>   Each sentence is wrapped in its own box with matching borders.

**Example 2:**

> **Input:** sentences = ["a", "bc"]
> **Output:** ["+--+","|a |","+--+","|bc|","+--+"]
>```
> +--+
> |a |
> +--+
> |bc|
> +--+
>```

**Example 3:**

> **Input:** sentences = ["hi"]
> **Output:** ["+--+","|hi|","+--+"]
> ```
> +--+
> |hi|
> +--+
> ```

## Signature

```java
public List<String> formatBox(List<String> sentences)
```

## Test cases

**Case 1**

```
Input:    sentences = ["first word", "my second sentence", "now it's third"]
Expected: ["+------------------+", "|first word        |", "+------------------+", "|my second sentence|", "+------------------+", "|now it's third    |", "+------------------+"]
```

**Case 2**

```
Input:    sentences = ["a", "bc"]
Expected: ["+--+", "|a |", "+--+", "|bc|", "+--+"]
```

**Case 3**

```
Input:    sentences = ["hi"]
Expected: ["+--+", "|hi|", "+--+"]
```

**Case 4**

```
Input:    sentences = ["This is a very long sentence that pushes the boundaries", "short", "medium length."]
Expected: ["+-------------------------------------------------------+", "|This is a very long sentence that pushes the boundaries|", "+-------------------------------------------------------+", "|short                                                  |", "+-------------------------------------------------------+", "|medium length.                                         |", "+-------------------------------------------------------+"]
```

**Case 5**

```
Input:    sentences = ["xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"]
Expected: ["+------------------------------------------------------------------------------------------------+", "|xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx|", "+------------------------------------------------------------------------------------------------+"]
```

**Case 6**

```
Input:    sentences = ["   ", "a"]
Expected: ["+---+", "|   |", "+---+", "|a  |", "+---+"]
```
