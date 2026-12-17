# Query Log  Matching

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/695c6e4768e2c0dd046c494e/practice?questionId=695c6e4d68e2c0dd046c494f |

## Problem

You are given a list of text events `liveInputStream`, where each event is either a query or a log:

* A query is formatted as `"Q: <query_phrase>"`.
* A log is formatted as `"L: <log_message>"`.

Process the events in the given order.

For each query:

* Assign a unique integer ID (starting from `1`) based on its order of appearance.
* Output the acknowledgment message:
  `"ACK: <query_phrase>; QID=<id>"`.

For each log:

* Output a message in the format:
  `"M: <log_message>; Q=<matching_ids>"`,
  where `matching_ids` is a comma-separated list of matching query IDs in ascending order (e.g., `"Q=1,2"`).
* If no query matches, output `"Q="` with nothing after it.

A query matches a log if, after removing all punctuation and ignoring case:

* The log contains all words in the query.
* Each word appears at least as many times in the log as in the query.
* Word order does not matter.

Return the list of output strings in the same order as the input events.

**Constraints:**
* Matching is case-insensitive.
* 1 ≤ `liveInputStream.length` ≤ 1000
* Query phrases and log messages contain only ASCII characters and spaces.
* Each log can match zero or more previous queries.

**Example 1:**

> **Input:** liveInputStream = [
> &nbsp;         "Q: Database",
> &nbsp;         "L: loading database",
> &nbsp;         "Q: print log",
> &nbsp;         "L: print log is not working",
> &nbsp;         "L: database print log is broken",
> &nbsp;         "Q: Starbucks",
> &nbsp;         "L: starbucks database is down"
> &nbsp;       ]
> **Output:** [
> &nbsp;         "ACK: Database; QID=1",
> &nbsp;         "M: loading database; Q=1",
> &nbsp;         "ACK: print log; QID=2",
> &nbsp;         "M: print log is not working; Q=2",
> &nbsp;         "M: database print log is broken; Q=1,2",
> &nbsp;         "ACK: Starbucks; QID=3",
> &nbsp;         "M: starbucks database is down; Q=1,3"
> &nbsp;       ]
> **Explanation:** Queries are assigned IDs as they appear. Each log matches the queries whose words are all present in the log. For example, "database print log is broken" matches queries 1 and 2.

**Example 2:**

> **Input:** liveInputStream = [
> &nbsp;         "Q: a b",
> &nbsp;         "L: a",
> &nbsp;         "L: a b c"
> &nbsp;       ]
> **Output:** [
> &nbsp;         "ACK: a b; QID=1",
> &nbsp;         "M: a; Q=",
> &nbsp;         "M: a b c; Q=1"
> &nbsp;       ]

**Example 3:**

> **Input:** liveInputStream = [
> &nbsp;         "Q: hi hi",
> &nbsp;         "Q: hi",
> &nbsp;         "L: hi",
> &nbsp;         "L: hi hi!",
> &nbsp;         "L: hi hi hi"
> &nbsp;       ]
> **Output:** [
> &nbsp;         "ACK: hi hi; QID=1",
> &nbsp;         "ACK: hi; QID=2",
> &nbsp;         "M: hi; Q=2",
> &nbsp;         "M: hi hi!; Q=1,2",
> &nbsp;         "M: hi hi hi; Q=1,2"
> &nbsp;       ]

## 推荐算法

**用有重复的排序词序列标识查询，按词频核对日志**

按测试第七例，同一批词即使顺序不同也共用编号，编号按首次出现分配。标点分隔单词，匹配不计大小写。倒排表只找可能匹配的查询，仍要逐词核对次数，例如一个 hi 不能匹配 hi hi。

设单条输入长 L、含 w 个词，查日志命中的索引条目数为 p、候选共需核对 d 个词频、最终命中 r 个编号。按词比较为常数计，登记平均时间 O(L + w log(w + 1))，查日志平均时间 O(L + p + d + r log(r + 1))。空间 O(S + R)，S 和 R 分别为已读文本和输出的总长度。

## 伪代码

```text
按事件顺序处理，保留原文用于输出，另按非字母数字处分词并转小写
遇到查询，排序所有词并保留重复项，拼成查询键
    首次见到该键时分配从 1 递增的编号，保存词频，按每个不同单词登记编号
    已有键沿用原编号，输出 ACK: 原文; QID=编号
遇到日志，统计词频，把日志各词对应的查询编号取并集
    逐个检查候选，只有每个所需词的次数都足够才保留编号
    编号升序排列，用逗号连接，输出 M: 原文; Q=编号串，未命中时等号后留空
返回按事件顺序收集的所有输出
```

## Solution

```java
import java.util.*;
import java.math.*;

class LogsAndQueries {
    private int queryCounter;
    private Map<Integer, Map<String, Integer>> queryWordCounts; // qid -> Counter(tokens)
    private Map<String, Set<Integer>> invertedIndex; // token -> set(qid)
    private Map<String, Integer> queryMap; // normalizedKey -> qid
    private List<String> results;

    public LogsAndQueries() {
        this.queryCounter = 0;
        this.queryWordCounts = new HashMap<>();
        this.invertedIndex = new HashMap<>();
        this.queryMap = new HashMap<>();
        this.results = new ArrayList<>();
    }

    private List<String> tokenize(String text) {
        List<String> words = new ArrayList<>();
        StringBuilder buf = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                buf.append(Character.toLowerCase(ch));
            } else {
                if (buf.length() > 0) {
                    words.add(buf.toString());
                    buf.setLength(0);
                }
            }
        }
        if (buf.length() > 0) {
            words.add(buf.toString());
        }
        return words;
    }

    private Map<String, Integer> countWords(List<String> tokens) {
        Map<String, Integer> count = new HashMap<>();
        for (String token : tokens) {
            count.put(token, count.getOrDefault(token, 0) + 1);
        }
        return count;
    }

    private void processEntry(String entry) {
        if (entry.startsWith("Q: ")) {
            String queryRaw = entry.substring(3).strip();
            List<String> tokens = tokenize(queryRaw);

            List<String> sortedTokens = new ArrayList<>(tokens);
            Collections.sort(sortedTokens);
            String normalizedKey = String.join(" ", sortedTokens);

            int qid;
            if (queryMap.containsKey(normalizedKey)) {
                // Reuse existing QID
                qid = queryMap.get(normalizedKey);
            } else {
                // Register new QID
                queryCounter++;
                qid = queryCounter;
                queryMap.put(normalizedKey, qid);

                Map<String, Integer> wordCount = countWords(tokens);
                queryWordCounts.put(qid, wordCount);

                // Update inverted index
                for (String word : wordCount.keySet()) {
                    invertedIndex.computeIfAbsent(word, k -> new HashSet<>()).add(qid);
                }
            }

            results.add("ACK: " + queryRaw + "; QID=" + qid);

        } else if (entry.startsWith("L: ")) {
            String logRaw = entry.substring(3).strip();
            Map<String, Integer> logCount = countWords(tokenize(logRaw));

            Set<Integer> candidates = new HashSet<>();
            for (String word : logCount.keySet()) {
                if (invertedIndex.containsKey(word)) {
                    candidates.addAll(invertedIndex.get(word));
                }
            }

            List<Integer> matched = new ArrayList<>();
            for (int qid : candidates) {
                Map<String, Integer> qCount = queryWordCounts.get(qid);

                // Check if log contains all query words with sufficient frequency
                boolean isMatch = true;
                for (Map.Entry<String, Integer> wordEntry : qCount.entrySet()) {
                    String word = wordEntry.getKey();
                    int neededCount = wordEntry.getValue();
                    if (logCount.getOrDefault(word, 0) < neededCount) {
                        isMatch = false;
                        break;
                    }
                }

                if (isMatch) {
                    matched.add(qid);
                }
            }

            Collections.sort(matched);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < matched.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(matched.get(i));
            }
            String idsStr = sb.toString();
            results.add("M: " + logRaw + "; Q=" + idsStr);
        }
    }

    public List<String> processLogsAndQueries(List<String> logs_and_queries) {
        for (String entry : logs_and_queries) {
            processEntry(entry);
        }
        return results;
    }
}
```

## Signature

```java
public List<String> processLogsAndQueries(List<String> logs_and_queries)
```

## Test cases

**Case 1**

```
Input:    logs_and_queries = ["Q: Database", "L: loading database", "Q: print log", "L: print log is not working", "L: database print log is broken", "Q: Starbucks", "L: starbucks database is down"]
Expected: ["ACK: Database; QID=1", "M: loading database; Q=1", "ACK: print log; QID=2", "M: print log is not working; Q=2", "M: database print log is broken; Q=1,2", "ACK: Starbucks; QID=3", "M: starbucks database is down; Q=1,3"]
```

**Case 2**

```
Input:    logs_and_queries = ["Q: a b", "L: a", "L: a b c"]
Expected: ["ACK: a b; QID=1", "M: a; Q=", "M: a b c; Q=1"]
```

**Case 3**

```
Input:    logs_and_queries = ["Q: hi hi", "Q: hi", "L: hi", "L: hi hi!", "L: hi hi hi"]
Expected: ["ACK: hi hi; QID=1", "ACK: hi; QID=2", "M: hi; Q=2", "M: hi hi!; Q=1,2", "M: hi hi hi; Q=1,2"]
```

**Case 4**

```
Input:    logs_and_queries = ["Q: db-log", "Q: Cat", "L: DB, log is down.", "L: concatenate strings", "L: db;log cat?"]
Expected: ["ACK: db-log; QID=1", "ACK: Cat; QID=2", "M: DB, log is down.; Q=1", "M: concatenate strings; Q=", "M: db;log cat?; Q=1,2"]
```

**Case 5**

```
Input:    logs_and_queries = ["L: start here", "Q: start", "L: Start here now"]
Expected: ["M: start here; Q=", "ACK: start; QID=1", "M: Start here now; Q=1"]
```

**Case 6**

```
Input:    logs_and_queries = ["Q: alpha beta", "Q: beta", "Q: gamma delta", "L: beta alpha x", "L: gamma delta beta", "Q: beta beta", "L: beta beta alpha"]
Expected: ["ACK: alpha beta; QID=1", "ACK: beta; QID=2", "ACK: gamma delta; QID=3", "M: beta alpha x; Q=1,2", "M: gamma delta beta; Q=2,3", "ACK: beta beta; QID=4", "M: beta beta alpha; Q=1,2,4"]
```

**Case 7**

```
Input:    logs_and_queries = ["Q: hello world", "Q: world hello", "L: hello world"]
Expected: ["ACK: hello world; QID=1", "ACK: world hello; QID=1", "M: hello world; Q=1"]
```
