# Auto Email Generation

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ad9604cdaebe9459ce9a82/practice?questionId=68ad961ccdaebe9459ce9a83 |

## Problem

An online gaming platform needs to automate its content moderation process. You are tasked with developing a system that generates email notifications by summarizing detected rule violations. Given a list of flagged keywords, you need to group them by category and format them into a structured notification body.

You are given three inputs:
- `detectedWords`: A list of strings, where each string is a keyword flagged by the system (e.g., `["scam", "cheat", "bot", "cheat"]`).
- `categories`: A 2D list of strings, where each inner list `[<keyword>, <category>]` maps a keyword to its violation category (e.g., `[["scam", "Fraud"], ["cheat", "Gameplay"]]`).
- `instructions`: A 2D list of strings, where each inner list `[<category>, <instruction>]` maps a category to a corresponding user-facing instruction. The instruction string may have leading or trailing whitespace that needs to be removed (e.g., `[["Fraud", "  Financial fraud is prohibited.  "]]`).

Your goal is to return a list of lists, where each inner list represents a formatted notification for a specific category and contains two strings:
1.  A summary of detected keywords for that category.
2.  The corresponding instruction for that category.

The output must follow these rules:
- **Grouping:** All detected keywords should be grouped by their assigned category.
- **Uniqueness:** Each category should appear **only once** in the output. Within each category, each unique keyword should be listed **only once**, even if it was detected multiple times.
- **Formatting:**
    - The keyword summary must be a single string formatted as: `"Detected Keywords: <keyword1>, <keyword2>, ..."`
    - The instruction must be a single string formatted as: `"Instruction: <instruction_text>"`, where `<instruction_text>`is the trimmed version of the original instruction.
- **Ordering:**
    - The categories in the final output must be ordered based on the **first appearance** of any of their associated keywords in the `detectedWords` list.
    - The keywords within each category's summary string must be sorted **alphabetically**.

If a keyword from `detectedWords` does not appear in the `categories` mapping or if no keywords are detected, the output should be an empty list.

**Example 1:**

> **Input:**
> detectedWords = \["scam", "cheat", "bot"],
> categories = \[\["scam", "Fraud"], \["cheat", "Gameplay"], \["bot", "Gameplay"]],
> instructions = \[\["Fraud", "Financial fraud is prohibited and will result in account suspension"], \["Gameplay", "Unfair gameplay practices detected, please play fairly"]]
>
> **Output:**
> \[\["Detected Keywords: scam", "Instruction: Financial fraud is prohibited and will result in account suspension"], ["Detected Keywords: bot, cheat", "Instruction: Unfair gameplay practices detected, please play fairly"]]
>
> **Explanation:**
> The word "scam" maps to "Fraud", so the first entry lists "scam" and its instruction. Both "bot" and "cheat" map to "Gameplay", so both appear in the second entry, sorted as "bot", "cheat".

**Example 2:**

> **Input:**
> detectedWords = \["spam", "virus", "grief"],
> categories = \[\["spam", "Communication"], \["virus", "Security"], \["grief", "Behavior"]],
> instructions = \[\["Communication", "Please follow communication guidelines"], \["Security", "Security violation detected"], \["Behavior", "Inappropriate behavior reported"]]
>
> **Output:**
> \[\["Detected Keywords: spam", "Instruction: Please follow communication guidelines"], \["Detected Keywords: virus", "Instruction: Security violation detected"], \["Detected Keywords: grief", "Instruction: Inappropriate behavior reported"]]

**Example 3:**

> **Input:**
> detectedWords = \[],
> categories = \[\["test", "Category"]],
> instructions = \[\["Category", "Test instruction"]]
>
> **Output:**
> \[]

## 推荐算法

**按类别首次出现顺序分组，组内去重后按字母序拼接**

类别的展示顺序来自检测记录，组内关键词顺序却来自字典序，因此不能先把检测记录整体排序。保留分组的插入顺序，每组再单独排序。按题干，只要有一个词查不到类别，整次结果就是空列表。

设两张映射表共 m 行，检测到 n 次，第 i 组有 kᵢ 个不同词，输出长 L。按定长输入字段计，平均时间 O(m + n + Σ kᵢ log(kᵢ+1) + L)，空间 O(m + Σ kᵢ + L)。

## 伪代码

```text
建立词到类别、类别到说明的索引，去掉说明两端的空白
按检测顺序逐词查找类别，若找不到就返回空列表
    若首次见到该类别，在已有分组末尾新建一个集合
    将这个词加入对应集合，重复词不再增加条目
按建组顺序生成通知
    把组内词按字典序排列，用逗号和空格连接，前缀为「Detected Keywords: 」
    给该类别的说明加上「Instruction: 」前缀，把这两行作为一组写入结果
返回全部分组，没有检测词就返回空列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> generateEmailBody(String[] detectedWords, String[][] categories,
                                                String[][] instructions) {
        Map<String, String> categoryOf = new HashMap<>();
        for (String[] row : categories) {
            categoryOf.put(row[0], row[1]);
        }
        Map<String, String> instructionOf = new HashMap<>();
        for (String[] row : instructions) {
            instructionOf.put(row[0], row[1].strip());
        }
        Map<String, Set<String>> groups = new LinkedHashMap<>();
        for (String word : detectedWords) {
            String category = categoryOf.get(word);
            if (category == null) {
                return List.of();
            }
            groups.computeIfAbsent(category, key -> new HashSet<>()).add(word);
        }
        List<List<String>> result = new ArrayList<>();
        for (var group : groups.entrySet()) {
            List<String> keywords = new ArrayList<>(group.getValue());
            Collections.sort(keywords);
            result.add(List.of("Detected Keywords: " + String.join(", ", keywords),
                    "Instruction: " + instructionOf.get(group.getKey())));
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> generateEmailBody(String[] detectedWords, String[][] categories, String[][] instructions)
```

## Test cases

**Case 1**

```
Input:    detectedWords = ["scam", "cheat", "bot"]
Input:    categories = [["scam", "Fraud"], ["cheat", "Gameplay"], ["bot", "Gameplay"]]
Input:    instructions = [["Fraud", "Financial fraud is prohibited and will result in account suspension"], ["Gameplay", "Unfair gameplay practices detected, please play fairly"]]
Expected: [["Detected Keywords: scam", "Instruction: Financial fraud is prohibited and will result in account suspension"], ["Detected Keywords: bot, cheat", "Instruction: Unfair gameplay practices detected, please play fairly"]]
```

**Case 2**

```
Input:    detectedWords = ["spam", "virus", "grief"]
Input:    categories = [["spam", "Communication"], ["virus", "Security"], ["grief", "Behavior"]]
Input:    instructions = [["Communication", "Please follow communication guidelines"], ["Security", "Security violation detected"], ["Behavior", "Inappropriate behavior reported"]]
Expected: [["Detected Keywords: spam", "Instruction: Please follow communication guidelines"], ["Detected Keywords: virus", "Instruction: Security violation detected"], ["Detected Keywords: grief", "Instruction: Inappropriate behavior reported"]]
```

**Case 3**

```
Input:    detectedWords = []
Input:    categories = [["test", "Category"]]
Input:    instructions = [["Category", "Test instruction"]]
Expected: []
```

**Case 4**

```
Input:    detectedWords = ["unknown", "word", "test"]
Input:    categories = [["other", "Category"]]
Input:    instructions = [["Category", "Test instruction"]]
Expected: []
```

**Case 5**

```
Input:    detectedWords = ["cocaine", "exploit", "marijuana", "cheat", "heroin", "bot", "cocaine", "exploit"]
Input:    categories = [["cocaine", "Drug"], ["exploit", "Security"], ["marijuana", "Drug"], ["cheat", "Gameplay"], ["heroin", "Drug"], ["bot", "Gameplay"]]
Input:    instructions = [["Drug", "   Drug content is strictly prohibited   "], ["Security", "Security threats must be reported"], ["Gameplay", "Fair play violations detected"]]
Expected: [["Detected Keywords: cocaine, heroin, marijuana", "Instruction: Drug content is strictly prohibited"], ["Detected Keywords: exploit", "Instruction: Security threats must be reported"], ["Detected Keywords: bot, cheat", "Instruction: Fair play violations detected"]]
```
