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
