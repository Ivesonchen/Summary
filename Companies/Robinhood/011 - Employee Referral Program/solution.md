# Employee Referral Program

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | GRAPH, DEPTH_FIRST_SEARCH, HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67da3d822857a70e1201339c/practice?questionId=67dcb3b799f4f89b276f186c |

## Problem

Implement a referral leaderboard generator for a referral program. In this program, when a user refers a new user, they automatically become responsible for all users in the subsequent referral chain. Given two arrays—`referrers` representing the referrers (in the order they referred) and `referrals` representing the corresponding new users, build a leaderboard that lists the **top three** referrers along with their cumulative referral counts. A user's referral count includes all direct and indirect referrals down their chain.

- **Referral Rules:**
  - A user can only be referred once.
  - Once a user joins the platform, they cannot be referred by someone else.

- **Leaderboard Rules:**
  - Only users with at least one referral appear.
  - Display at most three users.
  - The leaderboard is sorted by descending referral count; ties are broken alphabetically by username.

**Constraints**
- You can assume all referral records are valid and strictly follow the rules, and no cycle exists.

**Example 1:**
> **Input:** referrers = ["A", "A", "B", "C"], referrals = ["B", "C", "D", "E"]
> **Output:** ["A 4", "B 1", "C 1"]
> **Explanation:** The referral chain is: "A" refers "B" and "C", "B" refers "D", and "C" refers "E".
> - User "A": Directly referred "B" and "C", and indirectly referred "D" (through "B") and "E" (through "C"). Totally 4 referrals.
> - User "B": Directly referred "D", totaling 1 referral.
> - User "C": Directly referred "E", totaling 1 referral.
> - User "D" and "E": No successful referral, ignored.

**Example 2:**
> **Input:** referrers = ["A", "A", "B", "A", "C", "B", "D"], referrals = ["B", "C", "D", "E", "F", "G", "H"]
> **Output:** ["A 7", "B 3", "C 1"]
> **Explanation:** D is excluded because we only output the top 3 referrers sorted by the total referral counts and their names.

**Example 3:**
> **Input:** referrers = ["A", "D", "B", "C"], referrals = ["B", "E", "C", "D"]
> **Output:** ["A 4", "B 3", "C 2"]

## 推荐算法

**从没有下线的用户开始，向推荐人汇总整棵子树的人数**

每人至多由一个人推荐，所以不同直属下线带来的用户不会重复。等一个人的所有直属下线都算完，他就能把自己和所有后代一次性报给推荐人。按依赖关系而非输入次序汇总，哪怕像用例 3 那样记录乱序，也不会漏算。

设用户数为 n、推荐记录数为 m。按定长姓名计，汇总与维护前三名的平均总时间 O(n + m)，空间 O(n)。

## 伪代码

```text
记录每名新用户的唯一推荐人，并统计每个人尚未汇总的直属下线数
把没有直属下线的人放入队列，每人的累计推荐数从 0 开始
每次从队首取出已算完的用户
    若有推荐人，就把「该用户的累计数 + 1」加给推荐人
    推荐人尚待汇总的下线数减 1，降到 0 时把他入队
遍历累计数为正的用户，按人数降序、同人数按姓名升序插入榜单
    榜单一旦超过三人就去掉末名
按榜单顺序返回各项「姓名 空格 累计推荐数」
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> empRefProgram(List<String> referrers, List<String> referrals) {
        Map<String, String> parent = new HashMap<>();
        Map<String, Integer> remaining = new HashMap<>();
        Map<String, Integer> totals = new HashMap<>();
        Iterator<String> users = referrals.iterator();
        for (String referrer : referrers) {
            String user = users.next();
            parent.put(user, referrer);
            remaining.merge(referrer, 1, Integer::sum);
            remaining.putIfAbsent(user, 0);
        }

        Queue<String> ready = new ArrayDeque<>();
        for (String user : remaining.keySet()) {
            if (remaining.get(user) == 0) {
                ready.add(user);
            }
        }
        while (!ready.isEmpty()) {
            String user = ready.remove();
            String referrer = parent.get(user);
            if (referrer != null) {
                totals.merge(referrer, 1 + totals.getOrDefault(user, 0), Integer::sum);
                if (remaining.merge(referrer, -1, Integer::sum) == 0) {
                    ready.add(referrer);
                }
            }
        }

        Comparator<String> rank = Comparator.<String>comparingInt(totals::get)
                .reversed().thenComparing(Comparator.naturalOrder());
        List<String> leaders = new ArrayList<>();
        for (String user : totals.keySet()) {
            leaders.add(user);
            leaders.sort(rank);
            if (leaders.size() > 3) {
                leaders.remove(3);
            }
        }
        List<String> result = new ArrayList<>();
        for (String user : leaders) {
            result.add(user + " " + totals.get(user));
        }
        return result;
    }
}
```

## Signature

```java
public List<String> empRefProgram(List<String> referrers, List<String> referrals)
```

## Test cases

**Case 1**

```
Input:    referrers = ["A", "A", "B", "C"]
Input:    referrals = ["B", "C", "D", "E"]
Expected: ["A 4", "B 1", "C 1"]
```

**Case 2**

```
Input:    referrers = ["A", "A", "B", "A", "C", "B", "D"]
Input:    referrals = ["B", "C", "D", "E", "F", "G", "H"]
Expected: ["A 7", "B 3", "C 1"]
```

**Case 3**

```
Input:    referrers = ["A", "D", "B", "C"]
Input:    referrals = ["B", "E", "C", "D"]
Expected: ["A 4", "B 3", "C 2"]
```

**Case 4**

```
Input:    referrers = ["A", "B", "A", "C", "D", "C", "B", "E", "E"]
Input:    referrals = ["B", "C", "D", "E", "F", "G", "H", "I", "J"]
Expected: ["A 9", "B 6", "C 4"]
```
