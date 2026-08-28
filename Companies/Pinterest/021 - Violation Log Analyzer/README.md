# Violation Log Analyzer

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6809475131dc778b35c5d170/practice?questionId=68094bed31dc778b35c5d171 |

## Problem

A company uses machine learning to detect whether user posts violate any rules.
Design a violation log analyzer that is initialized with a list of logs **sorted** by date. The analyzer should support queries that return **unique** violation counts by post ID, policy, and date. Each log contains:

- `postId`: A unique identifier for the post (e.g., `"0"`, `"p123"`).  
- `policy`: The type of violation (e.g., `"spam"`, `"privacy"`, `"child"`).  
- `date`: The date when the violation occurred, in `"YYYY-MM-DD"` format.  

Implement the `ViolationLogAnalyzer` class:
- `ViolationLogAnalyzer(String[][] logs)` Initializes the analyzer with the provided logs, which are guaranteed to be sorted by date.
- `int countViolationByPost(String postId)` Returns the number of **unique** violation policies committed by the given `postId`.  
- `int countByPolicy(String policy)` Returns the count of **unique** post IDs that have violated the specified `policy`.  
- `int countByDate(String date)` Counts the distinct post IDs among all log entries whose date exactly matches the provided date.
- `List<String> postsInDateRange(String startDate, String endDate)` Returns a list of post IDs whose dates fall between `startDate` and `endDate` (inclusive).

**Example**  
> **Input:** 
> ["ViolationLogAnalyzer", "countViolationByPost", "countByPolicy", "countByDate", "postsInDateRange"] 
> [[["0","spam","2022-01-03"], ["1","spam","2022-01-03"], ["0","privacy","2022-01-03"], ["2","child","2022-02-06"], ["3","spam","2022-02-06"]], ["0"], ["spam"], ["2022-01-03"], ["2022-01-03","2022-02-06"]] 
>
> **Output:** 
> [null, 2, 3, 2, ["0","1","2","3"]]  
>
> **Explanation:** 
> - `ViolationLogAnalyzer analyzer = new ViolationLogAnalyzer(logs);` // Initialize with provided logs sorted by date. 
> - `analyzer.countViolationByPost("0");` // Returns 2. Post "0" has violations "spam" and "privacy".  
> - `analyzer.countByPolicy("spam");` // Returns 3. Unique posts with "spam" are "0","1","3".  
> - `analyzer.countByDate("2022-01-03");` // Returns 2. Unique posts on that date: "0","1".  
> - `analyzer.postsInDateRange("2022-01-03","2022-02-06");` // Returns ["0","1","2","3"].

## Signature

```java
public int countViolationByPost(String postId)
public int countByPolicy(String policy)
public int countByDate(String date)
public List<String> postsInDateRange(String startDate, String endDate)
```

## Test cases

**Case 1**

```
# ViolationLogAnalyzer
Input:    arg0 = [["0", "spam", "2022-01-03"], ["1", "spam", "2022-01-03"], ["0", "privacy", "2022-01-03"], ["2", "child", "2022-02-06"], ["3", "spam", "2022-02-06"]]
Expected: null
# countViolationByPost
Input:    postId = "0"
Expected: 2
# countByPolicy
Input:    policy = "spam"
Expected: 3
# countByDate
Input:    date = "2022-01-03"
Expected: 2
# postsInDateRange
Input:    startDate = "2022-01-03"
Input:    endDate = "2022-02-06"
Expected: ["0", "1", "2", "3"]
```

**Case 2**

```
# ViolationLogAnalyzer
Input:    arg0 = [["p1", "spam", "2022-03-01"], ["p1", "spam", "2022-03-01"], ["p1", "child", "2022-03-02"], ["p2", "spam", "2022-03-02"], ["p2", "privacy", "2022-03-01"], ["p2", "child", "2022-03-03"]]
Expected: null
# countViolationByPost
Input:    postId = "p1"
Expected: 2
# countByPolicy
Input:    policy = "spam"
Expected: 2
# countByDate
Input:    date = "2022-03-01"
Expected: 2
# postsInDateRange
Input:    startDate = "2022-03-01"
Input:    endDate = "2022-03-02"
Expected: ["p1", "p2"]
```

**Case 3**

```
# ViolationLogAnalyzer
Input:    arg0 = [["unique", "privacy", "2022-05-05"]]
Expected: null
# countViolationByPost
Input:    postId = "unique"
Expected: 1
# countByPolicy
Input:    policy = "privacy"
Expected: 1
# countByDate
Input:    date = "2022-05-05"
Expected: 1
# postsInDateRange
Input:    startDate = "2022-05-05"
Input:    endDate = "2022-05-05"
Expected: ["unique"]
```

**Case 4**

```
# ViolationLogAnalyzer
Input:    arg0 = [["a", "spam", "2022-01-01"], ["b", "child", "2022-01-03"], ["c", "privacy", "2022-01-05"], ["a", "privacy", "2022-01-05"], ["d", "spam", "2022-01-07"], ["b", "spam", "2022-01-07"], ["e", "child", "2022-01-10"]]
Expected: null
# countViolationByPost
Input:    postId = "a"
Expected: 2
# countByPolicy
Input:    policy = "spam"
Expected: 3
# countByDate
Input:    date = "2022-01-05"
Expected: 2
# postsInDateRange
Input:    startDate = "2022-01-03"
Input:    endDate = "2022-01-07"
Expected: ["a", "b", "c", "d"]
```

**Case 5**

```
# ViolationLogAnalyzer
Input:    arg0 = [["x1", "spam", "2022-06-01"], ["x2", "child", "2022-06-10"], ["x3", "privacy", "2022-06-20"]]
Expected: null
# countViolationByPost
Input:    postId = "nonexistent"
Expected: 0
# countByPolicy
Input:    policy = "fake_policy"
Expected: 0
# countByDate
Input:    date = "2022-06-05"
Expected: 0
# postsInDateRange
Input:    startDate = "2022-05-01"
Input:    endDate = "2022-05-31"
Expected: []
# postsInDateRange
Input:    startDate = "2022-06-01"
Input:    endDate = "2022-06-20"
Expected: ["x1", "x2", "x3"]
# postsInDateRange
Input:    startDate = "2022-06-01"
Input:    endDate = "2022-06-01"
Expected: ["x1"]
# postsInDateRange
Input:    startDate = "2022-06-21"
Input:    endDate = "2022-12-31"
Expected: []
```
