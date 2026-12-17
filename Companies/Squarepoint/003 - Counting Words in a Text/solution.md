# Counting Words in a Text

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/69beea4721f6ab4226963c0f/practice?questionId=69beec3021f6ab4226963c1d |

## Problem

A text analysis tool needs to report the most frequent words in a piece of text.

You are given a string `text` that contains English letters and spaces, where words are separated by spaces. Count every word in a **case-insensitive** way, then return the words that belong to the highest-frequency groups along with their frequency. You need to return an array that applies the rules below:

- Start with the group of words that appear most frequently and proceed to groups with lower frequencies.
- Within each frequency group, arrange the words in alphabetical order (in lowercase).
- Include up to a **maximum of 3** words in total. If adding the next entire group would exceed this limit, do not include any part of that group and stop.

Return the result as a 2D string array, where each entry is `[word, count]`, with `word` in lowercase and `count` represented as a string.

**Constraints:**
- 1 ≤ `text.length` ≤ `$$10^5$$`

**Example 1:**
> **Input:** text = "Hello world hello my dear friend hello all of you wherever you are How are you doing today"
> **Output:** [["hello", "3"], ["you", "3"], ["are", "2"]]
> **Explanation:** The frequency of each word is:
> ```
> hello: 3
> you: 3
> are: 2
> world: 1
> my: 1
> dear: 1
> friend: 1
> all: 1
> of: 1
> wherever: 1
> how: 1
> doing: 1
> today: 1
> ```
>
> The highest-frequency group is taken first, and the next group still fits within the 3-word limit.
>

**Example 2:**
> **Input:** text = "Fear leads to anger Anger leads to hatred Hatred leads to conflict Conflict leads to suffering"
> **Output:** [["leads", "4"], ["to", "4"]]
> **Explanation:** The frequency of each word is:
> ```
> leads: 5
> to: 5
> anger: 2
> hatred: 2
> conflict: 2
> fear: 1
> suffering: 1
> ```
> The words "leads" and "to" each appear 4 times and form the highest-frequency group, so both are included. The next group contains more words than the remaining limit allows, so it is skipped, and the process stops.

**Example 3:**
> **Input:** text = "Go go"
> **Output:** [["go", "2"]]

## 推荐算法

**按频次分组，从高到低整组取词**

三词上限不能拆散同频组。例如已选两个词，下一组有两个词，就应保留前两个直接结束，不能在新组中挑一个，也不能跳到更低频的组。先看整组是否放得下，再给能入选的词按字母排序。

设文本长 L、有 f 种不同频次。只有入选的至多三个词需要按字母排序，平均时间 O(L + f log(f+1))，空间 O(L)。

## 伪代码

```text
按空格切词，忽略空片段，统一转小写后统计每个词的出现次数
把不同单词按次数归组，频次从高到低排列
依次查看每个频次组
    若已选数量加上整组词数超过 3，立即结束选择
    否则把整组词按字母升序排列，依次加入 [小写单词，次数字符串]
    若已选满 3 个词就停止
返回已选各项，最高频组本身超过 3 个词时返回空列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> countWordsInText(String text) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : text.toLowerCase(Locale.ROOT).split(" +")) {
            if (!word.isEmpty()) {
                counts.merge(word, 1, Integer::sum);
            }
        }
        Map<Integer, List<String>> groups = new HashMap<>();
        counts.forEach((word, count) ->
                groups.computeIfAbsent(count, key -> new ArrayList<>()).add(word));
        List<Integer> frequencies = new ArrayList<>(groups.keySet());
        frequencies.sort(Comparator.reverseOrder());

        List<List<String>> result = new ArrayList<>();
        for (int frequency : frequencies) {
            List<String> words = groups.get(frequency);
            if (result.size() + words.size() > 3) {
                break;
            }
            Collections.sort(words);
            for (String word : words) {
                result.add(List.of(word, Integer.toString(frequency)));
            }
            if (result.size() == 3) {
                break;
            }
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> countWordsInText(String text)
```

## Test cases

**Case 1**

```
Input:    text = "Hello world hello my dear friend hello all of you wherever you are How are you doing today"
Expected: [["hello", "3"], ["you", "3"], ["are", "2"]]
```

**Case 2**

```
Input:    text = "Fear leads to anger Anger leads to hatred Hatred leads to conflict Conflict leads to suffering"
Expected: [["leads", "4"], ["to", "4"]]
```

**Case 3**

```
Input:    text = "Go go"
Expected: [["go", "2"]]
```

**Case 4**

```
Input:    text = "banana apple APPLE banana carrot CARROT"
Expected: [["apple", "2"], ["banana", "2"], ["carrot", "2"]]
```

**Case 5**

```
Input:    text = "z z z y y y x x x a"
Expected: [["x", "3"], ["y", "3"], ["z", "3"]]
```

**Case 6**

```
Input:    text = "Solo"
Expected: [["solo", "1"]]
```
