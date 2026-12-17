# Related Communities Finder

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/69557d994a0202df9569e981/practice?questionId=69557daa4a0202df9569e982 |

## Problem

You are given two lists describing the following relationships on a social platform:

* `communityToFollowers`: A 2D list where the `$$i^{\text{th}}$$` element (0-indexed) represents a list of follower IDs (e.g., `"F0"`, `"F1"`, `"F2"`) that follow community `$$C_i$$`.
* `followerToCommunities`: A 2D list where `$$j^{\text{th}}$$` element represents a list of community IDs (as strings, e.g., `"C0"`, `"C1"`, `"C2"`) that are followed by the follower `$$F_j$$`.

Given a community index `communityIdx`, return a list of all **distinct** community IDs that share **at least one follower** with the community at `communityIdx`, excluding `communityIdx` itself.

Note that only direct shared-follower relationships are considered. Do not include communities that are connected only through chains of relationships.

If `communityIdx` is out of bounds or the community at that index has no followers, return an empty list.

**Constraints:**
* 0 ≤ `communityIdx` < 10⁴
* 0 ≤ `communityToFollowers.size()` ≤ 10⁴
* 0 ≤ the number of followers per community ≤ 10⁴
* Each follower may follow up to 10³ communities.

**Example 1:**

> **Input:** communityToFollowers = [["F0", "F2"], ["F0", "F1"], ["F1"], ["F2"]], followerToCommunities = [["C0", "C1"], ["C1", "C2"], ["C0", "C3"]], communityIdx = 3
> **Output:** ["C0"]
> **Explanation:** Community at index 3 ("C3") is followed by "F2". "F2" also follows "C0", so "C0" shares a follower with "C3".

**Example 2:**

> **Input:** communityToFollowers = [["F0", "F2"], ["F0", "F1"], ["F1"], ["F2"]], followerToCommunities = [["C0", "C1"], ["C1", "C2"], ["C0", "C3"]], communityIdx = 1
> **Output:** ["C0", "C2"]

**Example 3:**

> **Input:** communityToFollowers = [["F0"], []], followerToCommunities = [["C0"]], communityIdx = 1
> **Output:** []

## 推荐算法

**沿「社区到关注者再到社区」走两步，用集合去重**

两个社区直接相关，等价于存在一个同时关注它们的人。只遍历目标社区的关注者，再查这些人的关注列表就能找全。若继续从新发现的社区向外走，就会混入只有间接关系的社区。

设目标有 f 位关注者，他们的列表共含 e 项，结果含 k 个社区。按定长编号计，平均时间 O(1 + f + e)，空间 O(k)。

## 伪代码

```text
若目标下标越界或目标没有关注者，返回空列表
在字母 C 后拼上目标下标作为社区编号，准备空的相关社区集合
逐个读取目标社区的关注者
    从 F 后面的数字得到关注者下标，跳过越界或没有关注列表的人
    遍历这个人的关注列表，把不等于目标编号的社区加入集合
把集合转成列表返回，结果不要求排序
```

## Solution

```java
import java.util.*;
import java.math.*;

public class Solution {
    public List<String> getRelatedCommunities(List<List<String>> communityToFollowers,
            List<List<String>> followerToCommunities, int communityIdx) {
        if (communityIdx < 0 || communityIdx >= communityToFollowers.size()) {
            return new ArrayList<>();
        }

        List<String> followers = communityToFollowers.get(communityIdx);
        if (followers == null || followers.isEmpty()) {
            return new ArrayList<>();
        }

        Set<String> relatedSet = new HashSet<>();
        String communityId = "C" + communityIdx;

        // For each follower, find all communities they follow
        for (String follower : followers) {
            int followerIdx = followerIdToIndex(follower);
            if (followerIdx >= 0 && followerIdx < followerToCommunities.size()) {
                List<String> communities = followerToCommunities.get(followerIdx);
                if (communities != null) {
                    for (String community : communities) {
                        if (!community.equals(communityId)) {
                            relatedSet.add(community);
                        }
                    }
                }
            }
        }

        return new ArrayList<>(relatedSet);
    }

    private int followerIdToIndex(String followerId) {
        return Integer.parseInt(followerId.substring(1));
    }
}
```

## Signature

```java
public List<String> getRelatedCommunities(List<List<String>> communityToFollowers, List<List<String>> followerToCommunities, int communityIdx)
```

## Test cases

**Case 1**

```
Input:    communityToFollowers = [["F0", "F2"], ["F0", "F1"], ["F1"], ["F2"]]
Input:    followerToCommunities = [["C0", "C1"], ["C1", "C2"], ["C0", "C3"]]
Input:    communityIdx = 3
Expected: ["C0"]
```

**Case 2**

```
Input:    communityToFollowers = [["F0", "F2"], ["F0", "F1"], ["F1"], ["F2"]]
Input:    followerToCommunities = [["C0", "C1"], ["C1", "C2"], ["C0", "C3"]]
Input:    communityIdx = 1
Expected: ["C0", "C2"]
```

**Case 3**

```
Input:    communityToFollowers = [["F0"], []]
Input:    followerToCommunities = [["C0"]]
Input:    communityIdx = 1
Expected: []
```

**Case 4**

```
Input:    communityToFollowers = [["F0"]]
Input:    followerToCommunities = [["C0"]]
Input:    communityIdx = 4
Expected: []
```

**Case 5**

```
Input:    communityToFollowers = [["F0", "F1", "F2"], ["F1", "F3"], ["F2", "F4"], ["F3", "F5"], ["F4", "F5"], ["F0"]]
Input:    followerToCommunities = [["C0", "C5"], ["C0", "C1"], ["C0", "C2"], ["C1", "C3"], ["C2", "C4"], ["C3", "C4"]]
Input:    communityIdx = 0
Expected: ["C1", "C2", "C5"]
```

**Case 6**

```
Input:    communityToFollowers = [["F0", "F1", "F2"], ["F1", "F3"], ["F2", "F4"], ["F3", "F5"], ["F4", "F5"], ["F0"]]
Input:    followerToCommunities = [["C0", "C5"], ["C0", "C1"], ["C0", "C2"], ["C1", "C3"], ["C2", "C4"], ["C3", "C4"]]
Input:    communityIdx = 1
Expected: ["C0", "C3"]
```

**Case 7**

```
Input:    communityToFollowers = [["F0"], ["F1"]]
Input:    followerToCommunities = [["C0"], ["C1"]]
Input:    communityIdx = 0
Expected: []
```

**Case 8**

```
Input:    communityToFollowers = [["F0", "F1", "F2", "F3", "F4"], ["F0"], ["F1"], ["F2"], ["F3"], ["F4"]]
Input:    followerToCommunities = [["C0", "C1"], ["C0", "C2"], ["C0", "C3"], ["C0", "C4"], ["C0", "C5"]]
Input:    communityIdx = 0
Expected: ["C1", "C2", "C3", "C4", "C5"]
```
