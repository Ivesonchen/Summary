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
