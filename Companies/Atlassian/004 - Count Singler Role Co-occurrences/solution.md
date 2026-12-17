# Count Singler Role Co-occurrences

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/6a21d6f7d5c5b3e5f9c345f0/practice?questionId=6a21d6fcd5c5b3e5f9c345f1 |

## Problem

A music analyst is studying the performance history of singers to discover which roles are frequently performed by the same artist within a short span of years.

You are given a list of `performances`, where each entry is a three-element list `[<singerName>, <roleName>, <yearString>]`, and an integer `period`.

Two different roles A and B **co-occur** if the same singer performed both roles and the absolute difference in their performance years is **at most** `period` (inclusive). Each co-occurring pair contributes one count to A's relationship with B and one count to B's relationship with A. If multiple singers independently perform the same pair of roles within the period, each singer's contribution is counted separately.

Return a list of rows representing all co-occurrence relationships. Each row is a three-element list `[<roleName>, <cooccurringRoleName>, <countString>]`, where `countString` is the co-occurrence count as a decimal string.

- Every role that appears in `performances` must have **at least one** row in the result. If a role has no co-occurrences, represent it as `[<roleName>, "None", "0"]`.
- The result must be sorted first by `roleName` **lexicographically ascending**, then by `cooccurringRoleName` **lexicographically ascending.**

**Constraints:**
- 1 ≤ `performances.size()` ≤ 10<sup>4</sup>
- 0 ≤ `period` ≤ 10<sup>9</sup>
- Singer names and role names are non-empty strings.
- For the same singer, the same role appears at most once.
- The string `"None"` does not appear as an actual role name in `performances`.
- `yearString` is a valid string representation of a non-negative integer year that fits in a signed 64-bit integer.

**Example 1:**
> **Input:** performances = [["Daphne", "Role_D", "2013"], ["Alice", "Role_A", "2010"], ["Alice", "Role_B", "2013"], ["Alice", "Role_C", "2016"]], period = 3
> **Output:** [["Role_A", "Role_B", "1"], ["Role_B", "Role_A", "1"], ["Role_B", "Role_C", "1"], ["Role_C", "Role_B", "1"], ["Role_D", "None", "0"]]
> **Explanation:** The co-occurrence counts for this input are determined as follows:
> - **Alice** (Role_A: 2010, Role_B: 2013, Role_C: 2016):
>   - |2010 − 2013| = 3 ≤ 3 → Role_A and Role_B co-occur; each gains 1 count for the other.
>   - |2013 − 2016| = 3 ≤ 3 → Role_B and Role_C co-occur; each gains 1 count for the other.
>   - |2010 − 2016| = 6 > 3 → Role_A and Role_C do not co-occur.
> - **Daphne** performed only Role_D, so it has no co-occurrences and appears as ["Role_D", "None", "0"].
>
> Rows are sorted lexicographically by role name. Role_B has two co-occurring roles, so it contributes two rows.

**Example 2:**
> **Input:** performances = [["Alice", "Role_X", "2010"], ["Alice", "Role_Y", "2012"], ["Bob", "Role_X", "2015"], ["Bob", "Role_Y", "2017"]], period = 3
> **Output:** [["Role_X", "Role_Y", "2"], ["Role_Y", "Role_X", "2"]]

**Example 3:**
> **Input:** performances = [["Alice", "Role_A", "2010"], ["Alice", "Role_B", "2011"], ["Alice", "Role_C", "2015"], ["Alice", "Role_D", "2016"]], period = 2
> **Output:** [["Role_A", "Role_B", "1"], ["Role_B", "Role_A", "1"], ["Role_C", "Role_D", "1"], ["Role_D", "Role_C", "1"]]

## 推荐算法

**按歌手枚举演出对，双向累计角色共现**

同一歌手不会重复扮演同一角色，所以每组中只比较下标先后的两项，就能让每对角色在这位歌手名下恰好贡献一次。共现是双向的，两个角色的统计都要增加。单独保留全部角色，才不会漏掉没有搭档的角色。

记录数 n，角色数 r，歌手 i 有 mᵢ 场，角色 j 有 dⱼ 个不同搭档，共 e 个有向关系。平均时间 O(n log(r + 1) + Σmᵢ² + Σdⱼ log(dⱼ + 1))，空间 O(n + e)。

## 伪代码

```text
把演出按歌手分组，同时将所有角色加入按字典序排列的集合
为每个角色准备一张空的搭档计数表
对同一歌手的每一对演出，只检查一次
    若两个年份之差的绝对值不超过 period
        给两个角色各自表中对方的计数加 1
按角色名字典序输出结果
    没有搭档就输出 [角色, "None", "0"]
    否则按搭档名字典序逐行输出 [角色, 搭档, 次数字符串]
返回行列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> countRoleCooccurrences(List<List<String>> performances, int period) {
        Map<String, List<String[]>> bySinger = new HashMap<>();
        Set<String> allRoles = new TreeSet<>();

        for (List<String> p : performances) {
            String singer = p.get(0);
            String role = p.get(1);
            allRoles.add(role);
            if (!bySinger.containsKey(singer)) {
                bySinger.put(singer, new ArrayList<>());
            }
            bySinger.get(singer).add(new String[]{role, p.get(2)});
        }

        Map<String, Map<String, Integer>> coCount = new HashMap<>();
        for (String role : allRoles) {
            coCount.put(role, new HashMap<>());
        }

        // For each singer, count co-occurrences across all pairs of their roles.
        for (List<String[]> roleYears : bySinger.values()) {
            int n = roleYears.size();
            for (int i = 0; i < n; i = i + 1) {
                for (int j = i + 1; j < n; j = j + 1) {
                    String roleA = roleYears.get(i)[0];
                    String roleB = roleYears.get(j)[0];
                    long yearA = Long.parseLong(roleYears.get(i)[1]);
                    long yearB = Long.parseLong(roleYears.get(j)[1]);
                    if (Math.abs(yearA - yearB) <= period) {
                        Map<String, Integer> mapA = coCount.get(roleA);
                        Map<String, Integer> mapB = coCount.get(roleB);
                        mapA.put(roleB, mapA.getOrDefault(roleB, 0) + 1);
                        mapB.put(roleA, mapB.getOrDefault(roleA, 0) + 1);
                    }
                }
            }
        }

        // Build output rows sorted by role name, then by co-occurring role name.
        List<List<String>> result = new ArrayList<>();
        for (String role : allRoles) {
            Map<String, Integer> coMap = coCount.get(role);
            if (coMap.isEmpty()) {
                result.add(Arrays.asList(role, "None", "0"));
            } else {
                List<String> coRoles = new ArrayList<>(coMap.keySet());
                Collections.sort(coRoles);
                for (String coRole : coRoles) {
                    result.add(Arrays.asList(role, coRole, String.valueOf(coMap.get(coRole))));
                }
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<List<String>> countRoleCooccurrences(List<List<String>> performances, int period)
```

## Test cases

**Case 1**

```
Input:    performances = [["Daphne", "Role_D", "2013"], ["Alice", "Role_A", "2010"], ["Alice", "Role_B", "2013"], ["Alice", "Role_C", "2016"]]
Input:    period = 3
Expected: [["Role_A", "Role_B", "1"], ["Role_B", "Role_A", "1"], ["Role_B", "Role_C", "1"], ["Role_C", "Role_B", "1"], ["Role_D", "None", "0"]]
```

**Case 2**

```
Input:    performances = [["Alice", "Role_X", "2010"], ["Alice", "Role_Y", "2012"], ["Bob", "Role_X", "2015"], ["Bob", "Role_Y", "2017"]]
Input:    period = 3
Expected: [["Role_X", "Role_Y", "2"], ["Role_Y", "Role_X", "2"]]
```

**Case 3**

```
Input:    performances = [["Alice", "Role_A", "2010"], ["Alice", "Role_B", "2011"], ["Alice", "Role_C", "2015"], ["Alice", "Role_D", "2016"]]
Input:    period = 2
Expected: [["Role_A", "Role_B", "1"], ["Role_B", "Role_A", "1"], ["Role_C", "Role_D", "1"], ["Role_D", "Role_C", "1"]]
```

**Case 4**

```
Input:    performances = [["Alice", "Role_A", "2010"], ["Alice", "Role_B", "2010"], ["Alice", "Role_C", "2011"]]
Input:    period = 0
Expected: [["Role_A", "Role_B", "1"], ["Role_B", "Role_A", "1"], ["Role_C", "None", "0"]]
```

**Case 5**

```
Input:    performances = [["Alice", "Role_E", "2015"], ["Bob", "Role_F", "2015"], ["Charles", "Role_G", "2015"], ["Daphne", "Role_D", "2010"], ["Alice", "Role_H", "2016"], ["Bob", "Role_I", "2016"], ["Charles", "Role_J", "2017"], ["Eric", "Role_F", "2019"], ["Eric", "Role_I", "2017"]]
Input:    period = 3
Expected: [["Role_D", "None", "0"], ["Role_E", "Role_H", "1"], ["Role_F", "Role_I", "2"], ["Role_G", "Role_J", "1"], ["Role_H", "Role_E", "1"], ["Role_I", "Role_F", "2"], ["Role_J", "Role_G", "1"]]
```

**Case 6**

```
Input:    performances = [["Alice", "Role_A", "2010"]]
Input:    period = 100
Expected: [["Role_A", "None", "0"]]
```

**Case 7**

```
Input:    performances = [["Alice", "Role_A", "2010"], ["Bob", "Role_B", "2010"], ["Charlie", "Role_C", "2010"]]
Input:    period = 0
Expected: [["Role_A", "None", "0"], ["Role_B", "None", "0"], ["Role_C", "None", "0"]]
```
