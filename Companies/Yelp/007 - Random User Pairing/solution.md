# Random User Pairing

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | HARD |
| Topics | GREEDY, HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fa952bba41b3368f4e5850/practice?questionId=67fa9534ba41b3368f4e5851 |

## Problem

Given an array of users, implement a function that generates **random** pairings such that each possible pairing configuration is equally likely. The pairing should follow these rules:

- Each pair is formed by randomly selecting two distinct users until fewer than two users remain.
- The pairing process must be uniformly random, ensuring that every valid set of pairings has an equal probability of being chosen.
- If the total number of users is odd, one user will remain unmatched.

**Example 1:**
> **Input:** ["Mike", "Sarah", "David", "Emma", "Alex"]
> **Output:** [["Sarah", "Emma"], ["Mike", "Alex"]]
**Explanation:** One possible result is [["Sarah", "Emma"], ["Mike", "Alex"]], where "David" remains unpaired due to the odd number of users.

**Example 2:**
> **Input:** ["Jason", "Sophia", "Ryan", "Olivia", "Chris", "Megan"]
> **Output:** [["Jason", "Megan"], ["Ryan", "Chris"], ["Sophia", "Olivia"]]

## 推荐算法

**从剩余用户中均匀抽取并移除两人组成一对**

不放回地逐个均匀抽人等价于产生一个均匀随机排列。设有 g 对，每种无序配对都有 g! 种组间顺序和 2^g 种组内顺序，对应的排列数相同。人数为奇数时，最后留下的用户也等概率。

用户数 n。数组列表按随机下标删除要搬移后续元素，期望时间 O(n²)，列表副本和配对结果空间 O(n)。

## 伪代码

```text
把用户复制到可删除的列表，准备空的配对结果
只要剩余用户至少有两人
    从当前全部下标中等概率抽一个，取出并删除第一人
    按缩短后的列表大小重新抽取下标，取出并删除第二人
    将两人组成一对，加入结果
若只剩一人就让其轮空，返回已生成的所有配对
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<String>> randomPairing(String[] users) {
        List<List<String>> result = new ArrayList<>();
        List<String> userList = new ArrayList<>(Arrays.asList(users));
        Random rand = new Random();

        // Keep removing and pairing two random users
        while (userList.size() >= 2) {
            // Pick two distinct random indices
            int i = rand.nextInt(userList.size());
            String first = userList.remove(i);

            int j = rand.nextInt(userList.size());
            String second = userList.remove(j);

            result.add(Arrays.asList(first, second));
        }

        return result;
    }

    // Test cases
    public static void main(String[] args) {
        System.out.println("Test case 1:");
        String[] users1 = {"Mike", "Sarah", "David", "Emma", "Alex"};
        System.out.println((new Solution()).randomPairing(users1));
        System.out.println((new Solution()).randomPairing(users1));
        System.out.println((new Solution()).randomPairing(users1));

        System.out.println("\nTest case 2:");
        String[] users2 = {"Jason", "Sophia", "Ryan", "Olivia", "Chris", "Megan"};
        System.out.println((new Solution()).randomPairing(users2));
        System.out.println((new Solution()).randomPairing(users2));
        System.out.println((new Solution()).randomPairing(users2));
    }
}
```
