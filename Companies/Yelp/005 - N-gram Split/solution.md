# N-gram Split

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fad653ba41b3368f4e5869/practice?questionId=67fad958ba41b3368f4e586c |

## Problem

Given an input text consisting of words separated by spaces, along with a dictionary of valid [bigram](https://en.wikipedia.org/wiki/Bigram) (each represented as two space-separated words), your task is to segment the string so that any two consecutive words forming a valid bigram are grouped together. All other words should remain as individual tokens, and your segmentation should follow these rules:
- Maintain the original relative order of the splitter words as they appear in the input.
- Merge any two consecutive words into a single token if they appear as a valid bigram in the dictionary.
- In cases where multiple bigram matches could overlap, always prioritize the **leftmost** valid match and skip over any overlapping words.

**Constraints:**
- The input text is a non-empty string and contains words separated by spaces.
- Each word consists only of lowercase letters.

**Example 1:**
> **Input:** text = "best iced coffee in new york", dictionary = ["iced coffee", "new york"]
> **Output:** ["best", "iced coffee", "in", "new york"]
> **Explanation:** Starting from the beginning, "best" is taken as is. Then the next two words "iced coffee" form a valid bigram from the dictionary, so they are merged. Next, "in" does not pair with "new" to form any bigram, so it remains separate, and finally, "new york" is a valid bigram.

**Example 2:**
> **Input:** text = "this is a test string", dictionary = ["not matched", "still no"]
> **Output:** ["this", "is", "a", "test", "string"]

**Example 3:**
> **Input:** text = "a b c d e", dictionary = ["a b", "b c", "c d", "d e"]
> **Output:** ["a b", "c d", "e"]

## 推荐算法

**从左到右贪心匹配相邻二元词组**

重叠时题目指定最左匹配优先。例如 a b 和 b c 都在词典时，读到 a 就应消费 a b，不能再用 b 匹配下一组。词典哈希集合让每次只需判断眼前两个词是否能合并。

正文总长 L，词典总长 D。每个词最多参与两次试拼，平均时间 O(L + D)，分词、词典和结果共占空间 O(L + D)。

## 伪代码

```text
把词典中的完整双词短语放入集合，正文按空格拆为单词
从第一个尚未输出的词开始向右扫描
    若还有下一个词，将两词用一个空格连接
        若短语在集合中，作为一个词元输出，前进两个词并继续
    否则输出当前单词，只前进一个词
所有词都处理完后，按生成顺序返回词元列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> splitByBigram(String text, List<String> dictionary) {
        Set<String> bigramSet = new HashSet<>(dictionary);
        List<String> result = new ArrayList<>();

        String[] words = text.split(" ");
        int i = 0;

        while (i < words.length) {
            // Check if a valid bigram starts at current position
            if (i + 1 < words.length) {
                String bigram = words[i] + " " + words[i + 1];
                if (bigramSet.contains(bigram)) {
                    result.add(bigram);
                    i += 2; // Skip the next word as it's part of the bigram
                    continue;
                }
            }
            result.add(words[i]);
            i++;
        }

        return result;
    }
}
```

## Signature

```java
public List<String> splitByBigram(String text, List<String> dictionary)
```

## Test cases

**Case 1**

```
Input:    text = "best iced coffee in new york"
Input:    dictionary = ["iced coffee", "new york"]
Expected: ["best", "iced coffee", "in", "new york"]
```

**Case 2**

```
Input:    text = "this is a test string"
Input:    dictionary = ["not matched", "still no"]
Expected: ["this", "is", "a", "test", "string"]
```

**Case 3**

```
Input:    text = "a b c d e"
Input:    dictionary = ["a b", "b c", "c d", "d e"]
Expected: ["a b", "c d", "e"]
```

**Case 4**

```
Input:    text = "red apple green tree blue sky"
Input:    dictionary = ["red apple", "green tree", "blue sky"]
Expected: ["red apple", "green tree", "blue sky"]
```

**Case 5**

```
Input:    text = "go go power rangers go go"
Input:    dictionary = ["go go", "power rangers"]
Expected: ["go go", "power rangers", "go go"]
```
