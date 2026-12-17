# Design Article System

| Field | Value |
| --- | --- |
| Company | Rippling |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/rippling/coding-questions/693339bae8ebbb1c53caf2b3/practice?questionId=69334452e8ebbb1c53caf2c4 |

## Problem

A news platform tracks user opinions on articles. Each article can receive upvotes or downvotes, and a user may change their vote direction at any time. The system must maintain each article's score, identify the most recently flipped articles per user, and return the highest-ranked articles by score.

Implement the `ArticleSystem` class:

* `ArticleSystem()`
Initializes the empty article voting system.

* `int addArticle(String articleName)`
Adds a new article with name `articleName` and assigns it a **unique** positive integer ID and returns the assigned ID. The first article receives ID `1`, and subsequent articles receive IDs that increase by `1`.

* `void upvoteArticle(int articleId, int userId)`
Processes an upvote on article `articleId` from user `userId`.

    * If the user has already upvoted the article, the operation has no effect.
    * Otherwise, the user's vote on the article becomes an upvote, and the article's score is updated accordingly.
    * If this action changes the user's previous vote direction, the **flip** operation is recorded, which is defined as switching the vote direction between upvote and downvote.


* `void downvoteArticle(int articleId, int userId)`
Processes a downvote on article `articleId` from user `userId`.

    * If the user has already downvoted the article, the operation has no effect.
    * Otherwise, the user's vote on the article becomes a downvote and the article's score is updated accordingly.
    * If this action changes the user's previous vote direction, the flip is recorded.

* `List<Integer> getMostRecent3FlipArticle(int userId)`
Returns up to the **three most recent** article IDs on which the user has flipped their vote direction, ordered from most recent to least recent.
  * If the user has no recorded flips, return an empty list.

* `List<Integer> getTopK(int k)`
Returns the IDs of the top `k` articles ranked by score, ordered from highest to lowest ranking.
    * If two articles have the same score, the article with the **smaller** article ID ranks higher.

**Constraints:**

* The total number of articles is at most `$$10^5$$`.
* The total number of votes is at most `$$10^6$$`.
* Each `articleName` is a non-empty string with at most 1000 characters.
* `$$1$$` ≤ `k` ≤ total number of articles at the time of the query.

**Example:**
>
> **Input:**
> ["ArticleSystem", "addArticle", "addArticle", "addArticle", "upvoteArticle", "downvoteArticle", "getTopK", "downvoteArticle", "getMostRecent3FlipArticle", "getTopK", "upvoteArticle", "getMostRecent3FlipArticle", "upvoteArticle", "upvoteArticle", "getMostRecent3FlipArticle", "getTopK"]
> [[], ["Java Tutorial"], ["Python Guide"], ["C++ Basics"], [1, 101], [2, 101], [3], [1, 101], [101], [3], [2, 101], [101], [2, 101], [2, 101], [101], [3]]
>
> **Output:**
> [null, 1, 2, 3, null, null, [1, 3, 2], null, [1], [3, 1, 2], null, [2, 1], null, null, [2, 1], [2, 3, 1]]
>
> **Explanation:**
>
> * `ArticleSystem system = new ArticleSystem();`
> * `system.addArticle("Java Tutorial");` // Returns 1.
> * `system.addArticle("Python Guide");` // Returns 2.
> * `system.addArticle("C++ Basics");` // Returns 3.
> * `system.upvoteArticle(1, 101);` // User 101 upvotes article 1 (score: 1).
> * `system.downvoteArticle(2, 101);` // User 101 downvotes article 2 (score: -1).
> * `system.getTopK(3);` // Returns [1, 3, 2]. (Scores: {1:1, 3:0, 2:-1})
> * `system.downvoteArticle(1, 101);` // User 101 flips vote on article 1 (score: -1, flip recorded).
> * `system.getMostRecent3FlipArticle(101);` // Returns [1].
> * `system.getTopK(3);` // Returns [3, 1, 2].
> * `system.upvoteArticle(2, 101);` // User 101 flips vote on article 2 (score: 1, flip recorded).
> * `system.getMostRecent3FlipArticle(101);` // Returns [2, 1].
> * `system.upvoteArticle(2, 101);` // No effect (already upvoted).
> * `system.upvoteArticle(2, 101);`
> * `system.getMostRecent3FlipArticle(101);` // Returns [2, 1].
> * `system.getTopK(3);` // Returns [2, 3, 1].

## 推荐算法

**用有序分数组维护排名，用短队列记录每人的改票**

赞成、未投、反对分别贡献 1、0、−1。分数变化等于新贡献减旧贡献，所以首次投票只变 1 分，改投相反方向会变 2 分。每篇文章始终只在一个分数组内，移动这一篇就能保持排名，无需重排全部文章。

设有 n 篇文章、p 对已投票的用户和文章。新增和有效投票平均时间 O(log(n+1))，重复投票和查改票平均 O(1)，取前 k 名的时间上界 O((k+1) log(n+1))，状态空间 O(n + p)，排名结果占 O(k)。

## 伪代码

```text
新增文章时从 1 起顺次分配编号，加入零分组，返回编号
收到赞成或反对票时，查出这个用户对这篇文章的旧贡献，没投过记 0
    方向没变就结束，否则记下新贡献
    从原分数组移出文章，删掉空组，将文章放入「旧分 + 新贡献 − 旧贡献」对应的组
    若旧贡献非零，把文章编号追加到该用户的改票队列，超过三次就删去最早一次
查询最近改票时，从队尾向前返回至多三次的文章编号，同一文章可重复，没有则返回空列表
查询前 k 名时，按分数从高到低访问各组，组内按编号升序取出，凑满 k 篇就返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class ArticleSystem {
    private int nextArticleId;
    private Map<Integer, Integer> articleScore;
    private TreeMap<Integer, TreeSet<Integer>> scoreMap;
    private Map<Integer, Map<Integer, Integer>> votes;
    private Map<Integer, Deque<Integer>> userFlips;

    public ArticleSystem() {
        nextArticleId = 1;
        articleScore = new HashMap<>();
        scoreMap = new TreeMap<>(Collections.reverseOrder());
        votes = new HashMap<>();
        userFlips = new HashMap<>();
    }

    public int addArticle(String articleName) {
        int id = nextArticleId;
        nextArticleId = nextArticleId + 1;

        articleScore.put(id, 0);

        if (!scoreMap.containsKey(0)) {
            scoreMap.put(0, new TreeSet<>());
        }
        scoreMap.get(0).add(id);

        votes.put(id, new HashMap<>());

        return id;
    }

    public void upvoteArticle(int articleId, int userId) {
        Map<Integer, Integer> articleVotes = votes.get(articleId);
        Integer prevVote = articleVotes.get(userId);

        if (prevVote != null && prevVote == 1) {
            return;
        }

        if (prevVote == null) {
            articleVotes.put(userId, 1);
            updateScore(articleId, 1);
        } else {
            // Flip from downvote to upvote: +2 (remove -1, add +1)
            articleVotes.put(userId, 1);
            updateScore(articleId, 2);
            recordFlip(userId, articleId);
        }
    }

    public void downvoteArticle(int articleId, int userId) {
        Map<Integer, Integer> articleVotes = votes.get(articleId);
        Integer prevVote = articleVotes.get(userId);

        if (prevVote != null && prevVote == -1) {
            return;
        }

        if (prevVote == null) {
            articleVotes.put(userId, -1);
            updateScore(articleId, -1);
        } else {
            // Flip from upvote to downvote: -2 (remove +1, add -1)
            articleVotes.put(userId, -1);
            updateScore(articleId, -2);
            recordFlip(userId, articleId);
        }
    }

    private void updateScore(int articleId, int delta) {
        int oldScore = articleScore.get(articleId);
        int newScore = oldScore + delta;

        TreeSet<Integer> oldSet = scoreMap.get(oldScore);
        oldSet.remove(articleId);
        if (oldSet.isEmpty()) {
            scoreMap.remove(oldScore);
        }

        if (!scoreMap.containsKey(newScore)) {
            scoreMap.put(newScore, new TreeSet<>());
        }
        scoreMap.get(newScore).add(articleId);

        articleScore.put(articleId, newScore);
    }

    private void recordFlip(int userId, int articleId) {
        if (!userFlips.containsKey(userId)) {
            userFlips.put(userId, new ArrayDeque<>());
        }

        Deque<Integer> flips = userFlips.get(userId);
        flips.addLast(articleId);

        // Keep only the last 3 flips
        if (flips.size() > 3) {
            flips.pollFirst();
        }
    }

    public List<Integer> getMostRecent3FlipArticle(int userId) {
        if (!userFlips.containsKey(userId)) {
            return new ArrayList<>();
        }

        // Return in reverse order (most recent first)
        List<Integer> result = new ArrayList<>(userFlips.get(userId));
        Collections.reverse(result);
        return result;
    }

    public List<Integer> getTopK(int k) {
        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, TreeSet<Integer>> entry : scoreMap.entrySet()) {
            for (int articleId : entry.getValue()) {
                result.add(articleId);
                if (result.size() == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
```

## Signature

```java
public int addArticle(String articleName)
public void upvoteArticle(int articleId, int userId)
public void downvoteArticle(int articleId, int userId)
public List<Integer> getMostRecent3FlipArticle(int userId)
public List<Integer> getTopK(int k)
```

## Test cases

**Case 1**

```
# ArticleSystem
Expected: null
# addArticle
Input:    articleName = "Java Tutorial"
Expected: 1
# addArticle
Input:    articleName = "Python Guide"
Expected: 2
# addArticle
Input:    articleName = "C++ Basics"
Expected: 3
# upvoteArticle
Input:    articleId = 1
Input:    userId = 101
Expected: null
# downvoteArticle
Input:    articleId = 2
Input:    userId = 101
Expected: null
# getTopK
Input:    k = 3
Expected: [1, 3, 2]
# downvoteArticle
Input:    articleId = 1
Input:    userId = 101
Expected: null
# getMostRecent3FlipArticle
Input:    userId = 101
Expected: [1]
# getTopK
Input:    k = 3
Expected: [3, 1, 2]
# upvoteArticle
Input:    articleId = 2
Input:    userId = 101
Expected: null
# getMostRecent3FlipArticle
Input:    userId = 101
Expected: [2, 1]
# upvoteArticle
Input:    articleId = 2
Input:    userId = 101
Expected: null
# upvoteArticle
Input:    articleId = 2
Input:    userId = 101
Expected: null
# getMostRecent3FlipArticle
Input:    userId = 101
Expected: [2, 1]
# getTopK
Input:    k = 3
Expected: [2, 3, 1]
```

**Case 2**

```
# ArticleSystem
Expected: null
# addArticle
Input:    articleName = "Algorithm Design"
Expected: 1
# addArticle
Input:    articleName = "Data Structures"
Expected: 2
# upvoteArticle
Input:    articleId = 1
Input:    userId = 201
Expected: null
# upvoteArticle
Input:    articleId = 1
Input:    userId = 202
Expected: null
# upvoteArticle
Input:    articleId = 1
Input:    userId = 203
Expected: null
# upvoteArticle
Input:    articleId = 2
Input:    userId = 201
Expected: null
# downvoteArticle
Input:    articleId = 2
Input:    userId = 202
Expected: null
# getTopK
Input:    k = 2
Expected: [1, 2]
# downvoteArticle
Input:    articleId = 1
Input:    userId = 201
Expected: null
# getTopK
Input:    k = 2
Expected: [1, 2]
# getMostRecent3FlipArticle
Input:    userId = 201
Expected: [1]
```

**Case 3**

```
# ArticleSystem
Expected: null
# addArticle
Input:    articleName = "Article A"
Expected: 1
# addArticle
Input:    articleName = "Article B"
Expected: 2
# addArticle
Input:    articleName = "Article C"
Expected: 3
# addArticle
Input:    articleName = "Article D"
Expected: 4
# addArticle
Input:    articleName = "Article E"
Expected: 5
# upvoteArticle
Input:    articleId = 1
Input:    userId = 301
Expected: null
# upvoteArticle
Input:    articleId = 1
Input:    userId = 302
Expected: null
# upvoteArticle
Input:    articleId = 1
Input:    userId = 303
Expected: null
# upvoteArticle
Input:    articleId = 2
Input:    userId = 301
Expected: null
# downvoteArticle
Input:    articleId = 2
Input:    userId = 301
Expected: null
# upvoteArticle
Input:    articleId = 2
Input:    userId = 302
Expected: null
# upvoteArticle
Input:    articleId = 3
Input:    userId = 301
Expected: null
# downvoteArticle
Input:    articleId = 3
Input:    userId = 301
Expected: null
# upvoteArticle
Input:    articleId = 3
Input:    userId = 301
Expected: null
# downvoteArticle
Input:    articleId = 3
Input:    userId = 301
Expected: null
# downvoteArticle
Input:    articleId = 4
Input:    userId = 301
Expected: null
# downvoteArticle
Input:    articleId = 4
Input:    userId = 302
Expected: null
# upvoteArticle
Input:    articleId = 5
Input:    userId = 301
Expected: null
# downvoteArticle
Input:    articleId = 5
Input:    userId = 301
Expected: null
# getTopK
Input:    k = 5
Expected: [1, 2, 3, 5, 4]
# getMostRecent3FlipArticle
Input:    userId = 301
Expected: [5, 3, 3]
```

**Case 4**

```
# ArticleSystem
Expected: null
# addArticle
Input:    articleName = "First"
Expected: 1
# addArticle
Input:    articleName = "Second"
Expected: 2
# addArticle
Input:    articleName = "Third"
Expected: 3
# addArticle
Input:    articleName = "Fourth"
Expected: 4
# upvoteArticle
Input:    articleId = 2
Input:    userId = 401
Expected: null
# downvoteArticle
Input:    articleId = 2
Input:    userId = 402
Expected: null
# upvoteArticle
Input:    articleId = 3
Input:    userId = 401
Expected: null
# downvoteArticle
Input:    articleId = 3
Input:    userId = 402
Expected: null
# upvoteArticle
Input:    articleId = 4
Input:    userId = 401
Expected: null
# downvoteArticle
Input:    articleId = 4
Input:    userId = 402
Expected: null
# getTopK
Input:    k = 4
Expected: [1, 2, 3, 4]
# getTopK
Input:    k = 2
Expected: [1, 2]
```

**Case 5**

```
# ArticleSystem
Expected: null
# addArticle
Input:    articleName = "Only Article"
Expected: 1
# upvoteArticle
Input:    articleId = 1
Input:    userId = 501
Expected: null
# upvoteArticle
Input:    articleId = 1
Input:    userId = 501
Expected: null
# upvoteArticle
Input:    articleId = 1
Input:    userId = 501
Expected: null
# getTopK
Input:    k = 1
Expected: [1]
# getMostRecent3FlipArticle
Input:    userId = 501
Expected: []
# getMostRecent3FlipArticle
Input:    userId = 999
Expected: []
# downvoteArticle
Input:    articleId = 1
Input:    userId = 501
Expected: null
# getMostRecent3FlipArticle
Input:    userId = 501
Expected: [1]
```
