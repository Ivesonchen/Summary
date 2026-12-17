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

## 推荐算法

**按输入顺序试用姓和名的不同前缀，最后才加数字**

标准名优先保留姓。发生冲突时，先从姓中逐个让出位置给名，候选一旦变短，再缩短姓也不可能补足。数字后缀要从最初的标准名推导，而不是从最后一个调整版本推导，例如 parkerpe 满八位时去掉姓的末字母得到 parkepe1。

设有 n 个姓名，输入总长 L，最长姓名长 m。每人只试常数个至多八位的候选，平均时间 O(L + n)，已用集合、结果和逐人拆词共占 O(n + m) 空间。

## 伪代码

```text
按输入顺序处理姓名，只取首词为名、末词为姓，去掉连字符和撇号并转小写
    从姓取至多 7 个字母，用名的前缀补到最多 8 位，记为标准名
    标准名若已占用，每次少取一个姓的字母，至少保留一个，再尽量多取名的字母
        候选短于标准名就结束调整，等长且未用就选它
    若仍未找到，回到标准名，只有标准名满 8 位时才从姓的末端去掉一个字母
        依次追加数字 1 到 9，选第一个没有用过的候选
    将选定的用户名立刻加入已用集合，按顺序追加到结果
返回与输入姓名一一对应的用户名列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> generateUsernames(List<String> names) {
        Set<String> usedUsernames = new HashSet<>();
        List<String> results = new ArrayList<>();

        for (String fullName : names) {
            String[] parts = fullName.split(" ");
            String givenNameRaw = parts[0];
            String familyNameRaw = parts[parts.length - 1];

            String givenName = cleanName(givenNameRaw);
            String familyName = cleanName(familyNameRaw);

            // Default Rule: first up to 7 letters of family name + as many letters as possible from given name
            int famLen = Math.min(7, familyName.length());
            int givenLen = Math.min(givenName.length(), 8 - famLen);

            String username = familyName.substring(0, famLen) + givenName.substring(0, givenLen);
            int defaultLength = username.length();

            if (!usedUsernames.contains(username)) {
                usedUsernames.add(username);
                results.add(username);
                continue;
            }

            // Adjust letter distribution
            boolean uniqueFound = false;
            int currentFamLen = famLen - 1;

            while (currentFamLen >= 1) {
                int currentGivenLen = Math.min(givenName.length(), 8 - currentFamLen);
                String candidate = familyName.substring(0, currentFamLen) + givenName.substring(0, currentGivenLen);

                if (candidate.length() < defaultLength) {
                    break;
                }

                if (!usedUsernames.contains(candidate)) {
                    usedUsernames.add(candidate);
                    results.add(candidate);
                    uniqueFound = true;
                    break;
                }

                currentFamLen--;
            }

            if (uniqueFound) {
                continue;
            }

            // Append a digit
            int baseFamLen = famLen;
            int baseGivenLen = givenLen;
            String baseUsername = familyName.substring(0, baseFamLen) + givenName.substring(0, baseGivenLen);

            if (baseUsername.length() == 8) {
                // Drop one letter from family name
                baseFamLen--;
                baseUsername = familyName.substring(0, baseFamLen) + givenName.substring(0, baseGivenLen);
            }

            for (int i = 1; i < 10; i++) {
                String candidate = baseUsername + i;
                if (!usedUsernames.contains(candidate)) {
                    usedUsernames.add(candidate);
                    results.add(candidate);
                    uniqueFound = true;
                    break;
                }
            }
        }

        return results;
    }

    private String cleanName(String name) {
        // Lowercase and remove hyphens/apostrophes
        StringBuilder cleaned = new StringBuilder();
        for (char c : name.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }
        return cleaned.toString();
    }
}
```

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
