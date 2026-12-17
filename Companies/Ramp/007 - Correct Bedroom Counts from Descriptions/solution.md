# Correct Bedroom Counts from Descriptions

| Field | Value |
| --- | --- |
| Company | Ramp |
| Difficulty | EASY |
| Topics | STRING, SIMULATION |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/ramp/coding-questions/69e8f13bfbaf3da64182852f/practice?questionId=69e8f141fbaf3da641828530 |

## Problem

An apartment rental agency has listings for studio and 1-bedroom apartments. However, some listings have incorrect bedroom counts recorded. Your task is to correct these values by analyzing the description text of each listing.

You are given two arrays: `descriptions` (an array of description strings for apartment listings) and `numBedrooms` (an array of currently recorded bedroom counts, either `0` for studio or `1` for 1-bedroom).  Return an array of corrected bedroom counts based on the following rules:

- If the description contains the keyword `"studio"`, the correct value is `0`
- If the description contains the keyword `"1-bedroom"`, the correct value is `1`
- If `"studio"` or `"1-bedroom"` is **immediately preceded** by the words `"yoga"`, `"dance"`, or `"art"`, ignore that occurrence
- If no valid keyword is found in the description, keep the original recorded value

Matching is case-insensitive, and punctuation should not affect keyword detection: treat punctuation as separators between words, so "1-bedroom" and "1 bedroom" are both matched as "1-bedroom". Each listing describes either a studio or a 1-bedroom apartment, never both.

**Constraints:**

- 1 ≤ `descriptions.length` ≤ 100
- `descriptions.length` == `numBedrooms.length`
- Each `numBedrooms[i]` is either `0` or `1`

**Example 1:**

> **Input:** descriptions = ["This luxurious studio apartment is in the heart of downtown.", "We have a 1-bedroom available on the third floor.", "Beautiful 1-bedroom apartment with nearby yoga studio.", "Beautiful studio with a nearby art studio."], numBedrooms = [1, 1, 1, 1]
> **Output:** [0, 1, 1, 0]
> **Explanation:**
> - First listing: "studio" is not preceded by an exception word → bedroom count is 0
> - Second listing: "1-bedroom" is present → bedroom count is 1
> - Third listing: "1-bedroom" is valid → 1; "studio" is preceded by "yoga" → ignored
> - Fourth listing: First "studio" is valid → 0; second "studio" is preceded by "art" → ignored

**Example 2:**

> **Input:** descriptions = ["STUDIO!!! Available NOW!!!", "Lovely 1 bedroom (no hyphen) for rent.", "Charming 1-bedroom with private balcony.", "quiet studio.near.dance.studio.area"], numBedrooms = [1, 0, 0, 1]
> **Output:** [0, 1, 1, 0]

**Example 3:**

> **Input:** descriptions = ["Located beside a yoga studio.", "Across from a dance studio.", "Next to an art studio.", "Near a yoga studio, this studio apartment is renovated."], numBedrooms = [1, 0, 1, 1]
> **Output:** [1, 0, 1, 0]

## 推荐算法

**统一切词后，用关键词前一个词判断是否指房型**

标点只分隔单词，因而 1-bedroom 和 1 bedroom 都会变成相邻的两个词。yoga、dance、art 只排除紧随其后的那一次匹配，不能因为见过 art studio 就忽略后面真正的房型描述。

设有 n 条描述，共 L 个字符，最长一条长 m。时间 O(n + L)，逐条切词的辅助空间 O(m)，结果占 O(n) 空间。

## 伪代码

```text
复制原卧室数，作为没有有效线索时的答案
逐条处理描述，把字母转小写，按非字母数字字符切成单词
    依次寻找完整的 studio 或连续的 1 和 bedroom
        若关键词起点的前一个词是 yoga、dance 或 art，忽略本次匹配
        否则记下找到的房型，继续查看剩余单词
    有效的 1 bedroom 记为 1，否则有效的 studio 记为 0，都没有就不改
返回修正后的数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] correctNumBedrooms(String[] descriptions, int[] numBedrooms) {
        int[] result = Arrays.copyOf(numBedrooms, numBedrooms.length);

        for (int i = 0; i < descriptions.length; i++) {
            String[] tokens = toTokens(descriptions[i]);
            boolean hasOneBed = false;
            boolean hasStudio = false;

            for (int j = 0; j < tokens.length; j++) {
                String prev = (j > 0) ? tokens[j - 1] : null;

                if (tokens[j].equals("studio")) {
                    // Valid only if not immediately preceded by an exception word.
                    if (prev == null || !isExcluded(prev)) {
                        hasStudio = true;
                    }
                } else if (tokens[j].equals("1") && j + 1 < tokens.length && tokens[j + 1].equals("bedroom")) {
                    // "1-bedroom" is tokenized as ["1", "bedroom"]
                    if (prev == null || !isExcluded(prev)) {
                        hasOneBed = true;
                    }
                }
            }

            if (hasOneBed) {
                result[i] = 1;
            } else if (hasStudio) {
                result[i] = 0;
            } else {
                result[i] = numBedrooms[i];
            }
        }

        return result;
    }

    private boolean isExcluded(String token) {
        return token.equals("yoga") || token.equals("dance") || token.equals("art");
    }

    private String[] toTokens(String s) {
        if (s == null || s.isEmpty()) {
            return new String[0];
        }

        // Replace every non-alphanumeric character with a space and lowercase the rest.
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                normalized.append(Character.toLowerCase(c));
            } else {
                normalized.append(' ');
            }
        }

        String trimmed = normalized.toString().trim();
        if (trimmed.isEmpty()) {
            return new String[0];
        }

        return trimmed.split("\\s+");
    }
}
```

## Signature

```java
public int[] correctNumBedrooms(String[] descriptions, int[] numBedrooms)
```

## Test cases

**Case 1**

```
Input:    descriptions = ["This luxurious studio apartment is in the heart of downtown.", "We have a 1-bedroom available on the third floor.", "Beautiful 1-bedroom apartment with nearby yoga studio.", "Beautiful studio with a nearby art studio."]
Input:    numBedrooms = [1, 1, 1, 1]
Expected: [0, 1, 1, 0]
```

**Case 2**

```
Input:    descriptions = ["STUDIO!!! Available NOW!!!", "Lovely 1 bedroom (no hyphen) for rent.", "Charming 1-bedroom with private balcony.", "quiet studio.near.dance.studio.area"]
Input:    numBedrooms = [1, 0, 0, 1]
Expected: [0, 1, 1, 0]
```

**Case 3**

```
Input:    descriptions = ["Located beside a yoga studio.", "Across from a dance studio.", "Next to an art studio.", "Near a yoga studio, this studio apartment is renovated."]
Input:    numBedrooms = [1, 0, 1, 1]
Expected: [1, 0, 1, 0]
```

**Case 4**

```
Input:    descriptions = ["Tour the yoga 1-bedroom model room.", "Visit the dance 1 bedroom display.", "The art 1-bedroom gallery is downstairs.", "Yoga 1-bedroom display nearby; actual 1-bedroom unit available."]
Input:    numBedrooms = [0, 1, 0, 0]
Expected: [0, 1, 0, 1]
```

**Case 5**

```
Input:    descriptions = ["", "Beautiful apartment with city views.", "1 bath apartment near downtown.", "bedroom 1 layout available.", "!!!...???"]
Input:    numBedrooms = [0, 1, 0, 1, 1]
Expected: [0, 1, 0, 1, 1]
```

**Case 6**

```
Input:    descriptions = ["Near a YOGA studio, this STUDIO has charm.", "DANCE studio nearby; the 1-BEDROOM is upstairs.", "ART 1-bedroom exhibit nearby; actual 1 bedroom unit available."]
Input:    numBedrooms = [1, 0, 0]
Expected: [0, 1, 1]
```

**Case 7**

```
Input:    descriptions = ["Yoga nearby studio apartment available.", "Art inspired studio with open layout.", "Dance hall near 1-bedroom apartment."]
Input:    numBedrooms = [1, 1, 0]
Expected: [0, 0, 1]
```

**Case 8**

```
Input:    descriptions = ["Yoga studio, dance studio, and art studio are all nearby.", "Yoga 1-bedroom showcase, dance 1 bedroom model, art 1-bedroom gallery."]
Input:    numBedrooms = [1, 0]
Expected: [1, 0]
```
