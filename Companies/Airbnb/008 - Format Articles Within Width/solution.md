# Format Articles Within Width

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/69fe590e574d87bc4900686e/practice?questionId=69fe591f574d87bc4900686f |

## Problem

A content publishing platform displays articles in a fixed-width text view. You are given `articles`, an array of articles, and `maxWidth`, the maximum number of characters allowed per output line.

Format all articles into wrapped lines and return them as a single flat array. For each article, arrange its words into lines from left to right. Each line should contain as many words as possible without exceeding `maxWidth`, with exactly one space between adjacent words. A word is never split across lines.

If a word begins with one of the punctuation characters `'.'`, `'!'`, `'?'`, `';'`, or `':'`, it must stay on the same line as the word before it, even if this causes the line to exceed `maxWidth`.

After the initial wrapping, avoid single-word lines when possible. For each article, examine its lines from top to bottom exactly once. If the current line contains exactly one word and the immediately preceding line contains **at least three words**, move the last word of the preceding line to the beginning of the current line if both conditions hold:

- The current line still does not exceed `maxWidth` after the move.
- The moved word does not begin with a punctuation character.

Separate consecutive articles with exactly one `"----"` line. No separator should appear before the first article or after the last article.

**Constraints:**
- 1 ≤ `articles.length` ≤ 100
- 1 ≤ `articles[i].length` ≤ `$$10^4$$`
- 4 ≤ `maxWidth` ≤ 200
- Every word within `articles[i]` has length at most `maxWidth`.
- Words are separated by exactly one space; no leading or trailing spaces.
- The input guarantees no punctuation-starting word causes the current line to exceed `maxWidth`.

**Example 1:**
> **Input:** articles = ["The quick brown fox jumps over the lazy dog", "Pack my box"], maxWidth = 14
> **Output:** ["The quick", "brown fox", "jumps over the", "lazy dog", "----", "Pack my box"]
> **Explanation:** The first article is split across four lines, each containing as many consecutive words as fit within 14 characters: "The quick" takes 9 characters, adding "brown" would reach 15, so "brown" begins the next line. "jumps over the" fills all 14 characters exactly. "lazy dog" closes the article. The "----" separator appears between the two articles. The second article fits on a single line.

**Example 2:**
> **Input:** articles = ["Hello world"], maxWidth = 20
> **Output:** ["Hello world"]

**Example 3:**
> **Input:** articles = ["the show , it seems , will go on"], maxWidth = 12
> **Output:** ["the show ,", "it seems ,", "will go on"]

## 推荐算法

**先贪心换行，再修正孤立的单词**

先把能放下的词尽量装进同一行。标点开头的词不能独占下一行，因此是宽度规则的例外。初排结束后再向上一行借词，这样可以同时检查两行的词数与宽度。

设 C 为所有文章总字符数。按词分行再相邻调整，时间 O(C)，包含分词与文本行的空间 O(C)。

## 伪代码

```text
按文章顺序排版，在相邻文章之间插入分隔行 ----
每篇先用第一个词开行，依次考虑下一个词：
    若该词以指定标点开头，或加一个空格后仍不超宽，就追加到本行
    否则保存本行并用新词另起一行，最后记得保存末行
从第二行起检查只有一个词的行：
    若上一行有至少三个词，且末词不以标点开头，尝试把末词移下来
    仅当移入后不超宽才同时修改这两行
按顺序合并并返回所有行
```

## Solution

```java
import java.util.*;

class Solution {

    public List<String> formatArticles(List<String> articles, int maxWidth) {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < articles.size(); i++) {
            if (i > 0) {
                result.add("----");
            }
            wrapArticle(articles.get(i), maxWidth, result);
        }

        return result;
    }

    private void wrapArticle(String article, int maxWidth, List<String> lines) {
        List<String> articleLines = new ArrayList<>();
        String[] words = article.split(" ");
        StringBuilder current = new StringBuilder(words[0]);

        for (int i = 1; i < words.length; i++) {
            String word = words[i];
            int projectedLen = current.length() + 1 + word.length();

            if (startsWithPunctuation(word)) {
                // punctuation-starting word must not open a new line
                current.append(" ").append(word);
            } else if (projectedLen <= maxWidth) {
                current.append(" ").append(word);
            } else {
                articleLines.add(current.toString());
                current = new StringBuilder(word);
            }
        }

        articleLines.add(current.toString());
        rebalanceSingleWordLines(articleLines, maxWidth);
        lines.addAll(articleLines);
    }

    private void rebalanceSingleWordLines(List<String> articleLines, int maxWidth) {
        for (int i = 1; i < articleLines.size(); i++) {
            String current = articleLines.get(i);
            String previous = articleLines.get(i - 1);
            String[] currentWords = current.split(" ");
            String[] previousWords = previous.split(" ");

            if (currentWords.length != 1 || previousWords.length < 3) {
                continue;
            }

            String borrowedWord = previousWords[previousWords.length - 1];
            String candidateCurrent = borrowedWord + " " + current;

            if (!startsWithPunctuation(borrowedWord) && candidateCurrent.length() <= maxWidth) {
                articleLines.set(i - 1, previous.substring(0, previous.length() - borrowedWord.length() - 1));
                articleLines.set(i, candidateCurrent);
            }
        }
    }

    private boolean startsWithPunctuation(String word) {
        char first = word.charAt(0);
        return first == '.' || first == ',' || first == '!'
            || first == '?' || first == ';' || first == ':';
    }
}
```

## Signature

```java
public List<String> formatArticles(List<String> articles, int maxWidth)
```

## Test cases

**Case 1**

```
Input:    articles = ["The quick brown fox jumps over the lazy dog", "Pack my box"]
Input:    maxWidth = 14
Expected: ["The quick", "brown fox", "jumps over the", "lazy dog", "----", "Pack my box"]
```

**Case 2**

```
Input:    articles = ["Hello world"]
Input:    maxWidth = 20
Expected: ["Hello world"]
```

**Case 3**

```
Input:    articles = ["the show , it seems , will go on"]
Input:    maxWidth = 12
Expected: ["the show ,", "it seems ,", "will go on"]
```

**Case 4**

```
Input:    articles = ["one two three four five", "six seven eight"]
Input:    maxWidth = 9
Expected: ["one two", "three", "four five", "----", "six seven", "eight"]
```

**Case 5**

```
Input:    articles = ["first line", "second", "third item"]
Input:    maxWidth = 8
Expected: ["first", "line", "----", "second", "----", "third", "item"]
```

**Case 6**

```
Input:    articles = ["yes ! no , maybe"]
Input:    maxWidth = 6
Expected: ["yes !", "no ,", "maybe"]
```

**Case 7**

```
Input:    articles = ["hello"]
Input:    maxWidth = 5
Expected: ["hello"]
```

**Case 8**

```
Input:    articles = ["abcde fghij klmno"]
Input:    maxWidth = 5
Expected: ["abcde", "fghij", "klmno"]
```

**Case 9**

```
Input:    articles = ["aa bb cc dddd"]
Input:    maxWidth = 8
Expected: ["aa bb", "cc dddd"]
```
