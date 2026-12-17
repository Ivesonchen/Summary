# Grep With Context Lines

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | STRING, SLIDING_WINDOW |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/69c2f1cc21f6ab422696534e/practice?questionId=69c2f1d121f6ab422696534f |

## Problem

Implement a simplified `grep` command that returns lines matching a search target, along with their surrounding context lines.

Given an array of lines, a target string, and an integer `linesAround`, return all lines that should be included when searching for the target, along with up to `linesAround` lines before and after each match.

The matching uses **case-sensitive** substring matching. The search target can appear anywhere within a line, including as part of a larger word. For example, `"Alex"` matches in `"Alexandra"` but does not match `"alex"` or `"ALEX"`.

Each line must appear **at most once** in the result, even if it falls within the context of multiple matches. The result must maintain the original document order.

**Constraints:**
- 1 ≤ `lines.length` ≤ 10<sup>4</sup>
- 1 ≤ `lines[i].length` ≤ 1000
- 1 ≤ `searchTarget.length` ≤ 100
- 0 ≤ `linesAround` ≤ `lines.length`

**Example 1:**
> **Input:** lines = ["good morning", "hello there", "my name is Alex", "my friend is albert", "it is nice to meet you Alex"], searchTarget = "Alex", linesAround = 1
> **Output:** ["hello there", "my name is Alex", "my friend is albert", "it is nice to meet you Alex"]
> **Explanation:** Two lines contain "Alex": line 2 ("my name is Alex") and line 4 ("it is nice to meet you Alex"). With linesAround = 1, the first match includes lines 1-3, and the second match includes lines 3-4. Line 3 ("my friend is albert") falls within both context windows but appears only once in the result. The output maintains the original document order.

**Example 2:**
> **Input:** lines = ["Alex"], searchTarget = "Alex", linesAround = 0
> **Output:** ["Alex"]

**Example 3:**
> **Input:** lines = ["hello", "world"], searchTarget = "Alex", linesAround = 1
> **Output:** []

## 推荐算法

**用差分数组合并所有匹配行的上下文**

一次命中选中一段连续的行。只记录这段从哪里开始、从哪里不再生效，扫描时就能数出每行被几段覆盖。覆盖次数为正就输出一次，既保留原顺序，又不会误删内容相同的不同行。

共 n 行、L 个字符，目标长 m。按行可常数时间随机访问计，子串匹配最坏时间 O(Lm + n)，差分和结果列表占 O(n) 空间。

## 伪代码

```text
输入为空就返回空列表，否则准备 n + 1 个差分位置
逐行做区分大小写的子串查找
    命中第 i 行时，向前后各取至多 linesAround 行，截在文档边界内
    在首行加一，在末行的下一行减一
从首行重新扫描，逐行把差分值加到覆盖次数上
    若覆盖次数大于零，就把这一行追加到结果
返回按文档顺序排列的结果
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> grep(List<String> lines, String searchTarget, int linesAround) {
        if (lines == null || lines.isEmpty()) {
            return new ArrayList<>();
        }

        int n = lines.size();
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lines.get(i).contains(searchTarget)) {
                int start = Math.max(0, i - linesAround);
                int end = Math.min(n - 1, i + linesAround);

                diff[start] = diff[start] + 1;
                diff[end + 1] = diff[end + 1] - 1;
            }
        }

        List<String> result = new ArrayList<>();
        int activeCoverage = 0;

        for (int i = 0; i < n; i++) {
            activeCoverage = activeCoverage + diff[i];

            if (activeCoverage > 0) {
                result.add(lines.get(i));
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<String> grep(List<String> lines, String searchTarget, int linesAround)
```

## Test cases

**Case 1**

```
Input:    lines = ["good morning", "hello there", "my name is Alex", "my friend is albert", "it is nice to meet you Alex"]
Input:    searchTarget = "Alex"
Input:    linesAround = 1
Expected: ["hello there", "my name is Alex", "my friend is albert", "it is nice to meet you Alex"]
```

**Case 2**

```
Input:    lines = ["Alex"]
Input:    searchTarget = "Alex"
Input:    linesAround = 0
Expected: ["Alex"]
```

**Case 3**

```
Input:    lines = ["hello", "world"]
Input:    searchTarget = "Alex"
Input:    linesAround = 1
Expected: []
```

**Case 4**

```
Input:    lines = ["Alex here", "next line", "far away"]
Input:    searchTarget = "Alex"
Input:    linesAround = 2
Expected: ["Alex here", "next line", "far away"]
```

**Case 5**

```
Input:    lines = ["Alex one", "middle", "tail", "Alex two", "after"]
Input:    searchTarget = "Alex"
Input:    linesAround = 0
Expected: ["Alex one", "Alex two"]
```

**Case 6**

```
Input:    lines = ["a", "Alex", "b", "c", "Alex", "d"]
Input:    searchTarget = "Alex"
Input:    linesAround = 2
Expected: ["a", "Alex", "b", "c", "Alex", "d"]
```

**Case 7**

```
Input:    lines = ["first", "second", "third", "Alex at end"]
Input:    searchTarget = "Alex"
Input:    linesAround = 1
Expected: ["third", "Alex at end"]
```
