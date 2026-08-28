# Generate Unique Usernames

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/699b53306e73e4abccc9a85a/practice?questionId=699bb8776e73e4abccc9aa11 |

## Problem

You are building a system to generate **unique** usernames for employees based on their full names. The system must produce usernames that are consistent, concise, and duplicate-free.

You are given a list of strings `names`, where each string is an employee's full name in the format `"<Given Name> <Middle Names...> <Family Name>"`. Your goal is to return a list of usernames corresponding to these names.

**Username Requirements:**
-   **Uniqueness:** Each username must be unique within the returned list.
-   **Format:** Usernames must contain only **lowercase English letters** and **digits**.
-   **Length:** Each username must have a **maximum length of 8 characters**. 
-   **Structure:** Usernames are derived from the **family name** and the **given name** (ignoring middle names). The generation process prioritizes using characters from the family name first, then filling the remaining space with characters from the given name.

**Generation Process:**
For each employee, process their name (after removing special characters like hyphens `'-'` and apostrophes `'''`) and attempt to generate a valid username using the following priority:

1.  **Standard Format:** Combine the family name (**up to 7** characters) and given name to form a username of **up to 8** characters, prioritizing the family name length.
2.  **Adjusted Format:** If the Standard Format is already taken, try a variation that shifts the character distribution. Using fewer characters from the family name and more from the given name. This process repeats as long as the resulting username length is **not shorter** than the Standard Format username.
3.  **Digit Suffix:** If both the Standard and Adjusted formats are taken (or if the Adjusted format would result in a shorter username), resolve the conflict by appending a single digit (`1`-`9`) to the standard username. If the standard username is already 8 characters long, drop one letter from the family name.

Return the list of generated usernames in the same order as the input.

**Constraints:**
-   1 ≤ `names.length` ≤ 1000
-   Names contain only English letters, spaces, hyphens, and apostrophes.
-   It is guaranteed that a **single digit is sufficient** to make usernames unique.

**Example 1:**
> **Input:** names = ["Peter Middle Parker", "Peter Parker", "Peter A. Parker", "Peter B. Parker", "Peter C. Parker", "Peter D. Parker"]
> **Output:** ["parkerpe", "parkepet", "parkpete", "parpeter", "parkepe1", "parkepe2"]
> **Explanation:**
> - "Peter Middle Parker" → "parkerpe" (Default: 6 chars from 'Parker', 2 from 'Peter'). The middle name is ignored.
> - "Peter Parker" → "parkepet" (Adjusted: 5 chars from family, 3 from given).
> - "Peter A. Parker" → "parkpete" (Adjusted: 4 chars from family, 4 from given).
> - "Peter B. Parker" → "parpeter" (Adjusted: 3 chars from family, 5 from given).
> - "Peter C. Parker" → Next adjusted is "papeter" (7 chars). The username is rejected because it is shorter than the original "parkerpe" (8 chars). So fallback to Digit Suffix: Base "parkerpe" (8 chars) → drop last char → "parkepe" + "1" → "parkepe1".
> - "Peter D. Parker" → "parkepe2".

**Example 2:**
> **Input:** names = ["John Doe", "John Doe", "John Doe"]
> **Output:** ["doejohn", "doejohn1", "doejohn2"]

**Example 3:**
> **Input:** names = ["Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker"]
> **Output:** ["parkerpe", "parkepet", "parkpete", "parpeter", "parkepe1", "parkepe2", "parkepe3", "parkepe4"]

## Signature

```java
public List<String> generateUsernames(List<String> names)
```

## Test cases

**Case 1**

```
Input:    names = ["Peter Middle Parker", "Peter Parker", "Peter A. Parker", "Peter B. Parker", "Peter C. Parker", "Peter D. Parker"]
Expected: ["parkerpe", "parkepet", "parkpete", "parpeter", "parkepe1", "parkepe2"]
```

**Case 2**

```
Input:    names = ["John Doe", "John Doe", "John Doe"]
Expected: ["doejohn", "doejohn1", "doejohn2"]
```

**Case 3**

```
Input:    names = ["Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker", "Peter Parker"]
Expected: ["parkerpe", "parkepet", "parkpete", "parpeter", "parkepe1", "parkepe2", "parkepe3", "parkepe4"]
```

**Case 4**

```
Input:    names = ["A B", "A B"]
Expected: ["ba", "ba1"]
```

**Case 5**

```
Input:    names = ["O'Connor O-Neil", "O'Connor O-Neil"]
Expected: ["oneiloco", "oneiocon"]
```

**Case 6**

```
Input:    names = ["Christopher Stephenson", "Christopher Stephenson"]
Expected: ["stephenc", "stephech"]
```
