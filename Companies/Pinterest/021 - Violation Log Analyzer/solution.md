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

## 推荐算法

**按帖子、规则和日期建去重索引，日期范围用两次二分限定**

同一帖子可能在一天内多次触发规则。按帖子查要去重的是规则，按规则或日期查要去重的是帖子。日志本来按日期有序，区间查询先定位首尾，再对命中记录的帖子去重，避免跨日重复计入。

设日志有 n 条，区间命中 m 条、不重复帖子有 u 个，字段长度有界。初始化平均时间和空间 O(n)，三种计数查询平均时间 O(1)，范围查询平均时间 O(log(n+1)+m+1)，额外空间 O(u+1)。

## 伪代码

```text
按原日期顺序保存日志，同时建立三张索引
    帖子对应的集合加入规则，规则和日期对应的集合各自加入帖子编号
查询帖子涉及的规则数、某规则或某天涉及的帖子数时，返回对应集合大小，不存在则返回 0
范围查询先二分找第一条日期不早于开始日的记录
    再二分找第一条日期严格晚于结束日的记录
    遍历左边界到右边界之前的记录，把帖子编号加入同一个集合
返回由集合转成的列表，两端日期都包含，结果顺序不限
```

## Solution

```java
import java.util.*;
import java.math.*;

class ViolationEntry {
    String postId;
    String policy;
    String date;

    ViolationEntry(String postId, String policy, String date) {
        this.postId = postId;
        this.policy = policy;
        this.date = date;
    }
}
class ViolationLogAnalyzer {
    // Maps for fast lookups
    private List<ViolationEntry> logsList;
    private Map<String, Set<String>> postPolicyMap;
    private Map<String, Set<String>> policyPostMap;
    private Map<String, Set<String>> datePinsMap;

    public ViolationLogAnalyzer(String[][] logs) {
        logsList = new ArrayList<>();
        postPolicyMap = new HashMap<>();
        policyPostMap = new HashMap<>();
        datePinsMap = new HashMap<>();

        for (String[] log : logs) {
            String postId = log[0];
            String policy = log[1];
            String date = log[2];
            ViolationEntry entry = new ViolationEntry(postId, policy, date);
            logsList.add(entry);

            // Update mapping from postId to policies
            postPolicyMap.putIfAbsent(postId, new HashSet<>());
            postPolicyMap.get(postId).add(policy);

            // Update mapping from policy to postIds
            policyPostMap.putIfAbsent(policy, new HashSet<>());
            policyPostMap.get(policy).add(postId);

            // Update mapping from date to postIds
            datePinsMap.putIfAbsent(date, new HashSet<>());
            datePinsMap.get(date).add(postId);
        }
    }

    public int countViolationByPost(String postId) {
        Set<String> policies = postPolicyMap.get(postId);
        return policies == null ? 0 : policies.size();
    }

    public int countByPolicy(String policy) {
        Set<String> posts = policyPostMap.get(policy);
        return posts == null ? 0 : posts.size();
    }

    public int countByDate(String date) {
        Set<String> posts = datePinsMap.get(date);
        return posts == null ? 0 : posts.size();
    }

    public List<String> postsInDateRange(String startDate, String endDate) {
        int lb = lowerBound(startDate);
        int ub = upperBound(endDate);
        Set<String> uniquePosts = new HashSet<>();
        for (int i = lb; i < ub; i++) {
            uniquePosts.add(logsList.get(i).postId);
        }
        List<String> result = new ArrayList<>(uniquePosts);
        return result;
    }

    private int lowerBound(String target) {
        int left = 0, right = logsList.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (logsList.get(mid).date.compareTo(target) < 0) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int upperBound(String target) {
        int left = 0, right = logsList.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (logsList.get(mid).date.compareTo(target) <= 0) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

}
```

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
