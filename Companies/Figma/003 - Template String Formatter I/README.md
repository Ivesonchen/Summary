# Template String Formatter I

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | MEDIUM |
| Topics | RECURSION |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d18c8117b72775cc49c0c1/practice?questionId=69d18c8717b72775cc49c0c2 |

## Problem

You are given a `text` string that may contain placeholders enclosed in `'{'` and `'}'`, where the content between them is the variable name `varName`, along with two lists `keys` and `values` pairing each variable name to its replacement text. 

Replace every placeholder in `text` with its corresponding value and return the full resulting string. Literal characters outside placeholders are copied unchanged. You may assume every placeholder in `text` has a corresponding entry in `keys` and that all curly braces in `text` are well-formed.

**Constraints:**
- 1 ≤ length of `text` ≤ `$$10^4$$`
- Variable names use only lowercase English letters `['a'-'z']`
- Variable names are non-empty
- 0 ≤ length of `keys` ≤ 100

**Example 1:**
> **Input:** text = "I like {animal}. {animal} is great!", keys = ["animal"], values = ["dog"]
> **Output:** "I like dog. dog is great!"
> **Explanation:** Placeholders with the same name are filled with the same value each time they appear. Text outside braces is left as-is.

**Example 2:**
> **Input:** text = "Hello {name}, welcome to {place}!", keys = ["name", "place"], values = ["Alice", "Wonderland"]
> **Output:** "Hello Alice, welcome to Wonderland!"

**Example 3:**
> **Input:** text = "No variables here.", keys = [], values = []
> **Output:** "No variables here."

## Signature

```java
public String translate(String text, List<String> keys, List<String> values)
```

## Test cases

**Case 1**

```
Input:    text = "I like {animal}. {animal} is great!"
Input:    keys = ["animal"]
Input:    values = ["dog"]
Expected: "I like dog. dog is great!"
```

**Case 2**

```
Input:    text = "Hello {name}, welcome to {place}!"
Input:    keys = ["name", "place"]
Input:    values = ["Alice", "Wonderland"]
Expected: "Hello Alice, welcome to Wonderland!"
```

**Case 3**

```
Input:    text = "No variables here."
Input:    keys = []
Input:    values = []
Expected: "No variables here."
```

**Case 4**

```
Input:    text = "{a}{b}{c}"
Input:    keys = ["a", "b", "c"]
Input:    values = ["X", "Y", "Z"]
Expected: "XYZ"
```

**Case 5**

```
Input:    text = "{greeting} world {end}"
Input:    keys = ["greeting", "end"]
Input:    values = ["Hello", "!"]
Expected: "Hello world !"
```

**Case 6**

```
Input:    text = "{msg}"
Input:    keys = ["msg"]
Input:    values = ["done"]
Expected: "done"
```

**Case 7**

```
Input:    text = "A{x}B"
Input:    keys = ["x"]
Input:    values = [""]
Expected: "AB"
```
