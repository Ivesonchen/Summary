# Design File Search Tool

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | STRING, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d836e8ae12841706c1fc5c/practice?questionId=68d8465eae12841706c1fc6e |

## Problem

You are tasked with designing a command-line style search tool that finds a given word across multiple text files in a **case-insensitive** manner.

Given a list of file data `files`, where each file is represented by its name and a list of its lines, and a search `word`, your tool must process each file to find all occurrences of the `word`, ignoring case.

For each file that contains at least one match, you should return a list where the first element is the file's name, the second is the total count of matches (as a string), and the subsequent elements are the specific lines containing the matches.

The final output should be a list of these result lists, sorted first by the match count in **descending** order, and then by filename in **lexicographical** order for files with the same match count.

**Constraints:**

-   1 ≤ number of files ≤ `$$10^{3}$$`
-   1 ≤ number of lines per file ≤ `$$10^{4}$$`
-   1 ≤ length of each line ≤ `$$10^{3}$$`
-   The search `word` consists of lowercase English letters only.
-   File names are unique strings.

**Example 1:**

> **Input:** files = [["file1.txt", "hello world", "leetcode is great", "Hello again"], ["file2.txt", "no keyword here", "world of leetcode"], ["file3.txt", "hello hello Hello"]], word = "hello"
> **Output:** [["file3.txt", "3", "hello hello Hello"], ["file1.txt", "2", "hello world", "Hello again"]]
> **Explanation:** "file3.txt" has 3 case-insensitive matches for "hello", and "file1.txt" has 2 matches. "file2.txt" has no matches and is excluded. The results are sorted by count.

**Example 2:**

> **Input:** files = [["doc1.txt", "the Cat sat", "cat is sleeping"], ["doc2.txt", "no animal here"], ["doc3.txt", "cat cat CAT"]], word = "cat"
> **Output:** [["doc3.txt", "3", "cat cat CAT"], ["doc1.txt", "2", "the cat sat", "cat is sleeping"]]

**Example 3:**

> **Input:** files = [["empty.txt", "nothing to see here"], ["other.txt", "different words entirely"]], word = "missing"
> **Output:** []

## 推荐算法

**逐行忽略大小写匹配，按文件总次数排序**

按 Java 的匹配方式，查的是不重叠的子串，不要求单词边界。一次命中后从匹配末尾接着找。一行出现多次要把次数全加上，但原文只列一次，不能把命中行数当成总次数。

文本总长 N，关键词非空且长 m，命中文件数 f，最长行长 L，命中行数 h。按文件名比较为常数计，朴素查找的时间上界 O(Nm + f log(f + 1))，含返回引用的额外空间 O(L + h + f)。

## 伪代码

```text
依次读取每份内存文件的名字和文本行，把该文件总次数清零
    对每行取小写副本，从行首查找给定的小写关键词
        每找到一次就计数，下次从这次命中的末尾之后开始
            若本行有命中，把次数加到文件总数，并保留一份原始行
    总数非零时，加入 [文件名, 总次数字符串, 按原顺序排列的命中行…]
按数值次数降序排列文件，次数相同按文件名字典序升序
返回排好序的列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> searchFiles(List<List<String>> files, String word) {
        List<List<String>> results = new ArrayList<>();

        for (List<String> f : files) {
            String fileName = f.get(0);
            List<String> lines = f.subList(1, f.size());  // All elements after filename are lines

            int matchCount = 0;
            List<String> matchedLines = new ArrayList<>();

            for (String line : lines) {
                int lineMatches = countOccurrences(line.toLowerCase(), word);
                if (lineMatches > 0) {
                    matchCount += lineMatches;
                    matchedLines.add(line);
                }
            }

            if (matchCount > 0) {
                List<String> result = new ArrayList<>();
                result.add(fileName);
                result.add(String.valueOf(matchCount));
                result.addAll(matchedLines);
                results.add(result);
            }
        }

        results.sort((x, y) -> {
            int countComparison = Integer.compare(Integer.parseInt(y.get(1)), Integer.parseInt(x.get(1)));
            if (countComparison != 0) {
                return countComparison;
            }
            return x.get(0).compareTo(y.get(0));
        });

        return results;
    }

    private int countOccurrences(String text, String word) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(word, index)) != -1) {
            count++;
            index += word.length();
        }
        return count;
    }
}
```

## Signature

```java
public List<List<String>> searchFiles(List<List<String>> files, String word)
```

## Test cases

**Case 1**

```
Input:    files = [["file1.txt", "hello world", "leetcode is great", "hello again"], ["file2.txt", "no keyword here", "world of leetcode"], ["file3.txt", "hello hello hello"]]
Input:    word = "hello"
Expected: [["file3.txt", "3", "hello hello hello"], ["file1.txt", "2", "hello world", "hello again"]]
```

**Case 2**

```
Input:    files = [["doc1.txt", "the cat sat", "cat is sleeping"], ["doc2.txt", "no animal here"], ["doc3.txt", "cat cat cat"]]
Input:    word = "cat"
Expected: [["doc3.txt", "3", "cat cat cat"], ["doc1.txt", "2", "the cat sat", "cat is sleeping"]]
```

**Case 3**

```
Input:    files = [["empty.txt", "nothing to see here"], ["other.txt", "different words entirely"]]
Input:    word = "missing"
Expected: []
```

**Case 4**

```
Input:    files = [["zebra.txt", "test word test"], ["apple.txt", "word test word"], ["banana.txt", "no matches here"], ["cherry.txt", "test test"]]
Input:    word = "test"
Expected: [["cherry.txt", "2", "test test"], ["zebra.txt", "2", "test word test"], ["apple.txt", "1", "word test word"]]
```

**Case 5**

```
Input:    files = [["log1.txt", "error occurred", "info message", "error again", "error error"], ["log2.txt", "warning message", "error found"], ["log3.txt", "info only", "debug info"], ["log4.txt", "error error error error error"], ["log5.txt", "no issues here"]]
Input:    word = "error"
Expected: [["log4.txt", "5", "error error error error error"], ["log1.txt", "4", "error occurred", "error again", "error error"], ["log2.txt", "1", "error found"]]
```

**Case 6**

```
Input:    files = [["single.txt", "hello hello hello Hello"]]
Input:    word = "hello"
Expected: [["single.txt", "4", "hello hello hello Hello"]]
```

**Case 7**

```
Input:    files = [["empty.txt"], ["hasContent.txt", "find this word", "and this word too"]]
Input:    word = "word"
Expected: [["hasContent.txt", "2", "find this word", "and this word too"]]
```

**Case 8**

```
Input:    files = [["a.txt", "python is great", "python python"], ["b.txt", "java programming"], ["c.txt", "python"], ["d.txt", "python python python python"], ["e.txt", "no matches"]]
Input:    word = "python"
Expected: [["d.txt", "4", "python python python python"], ["a.txt", "3", "python is great", "python python"], ["c.txt", "1", "python"]]
```
