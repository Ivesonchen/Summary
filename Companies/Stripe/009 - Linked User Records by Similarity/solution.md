# Linked User Records by Similarity

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/697c3da69731315964cfb08a/practice?questionId=697c3db29731315964cfb08b |

## Problem

A data-quality team is working to identify duplicate or highly similar user profiles within a large dataset. Each user profile is represented as a row in a 2D string array `records`, where the first row is a header specifying field names (such as `"id"`, `"name"`, `"email"`, `"company"`). All subsequent rows contain string values for each field.

You are also given an array `weights`, where each element is formatted as `"<field>:<weight>"`. Each `<field>` corresponds to a field in the header **other than** `"id"`, and `<weight>` is a decimal number between `[0, 1]`. The sum of all `<weight>` values is exactly `1.0`. A higher weight means that matching on that field is more important.

The **similarity score** between two user profiles is defined as the sum of the weights for all fields where their values are **equal**. Fields not listed in `weights` do not contribute to the similarity score.

Given a similarity threshold `threshold`, and a `targetUserId`, find all user profiles that are **directly linked** to the target profile. A profile is directly linked if its similarity score with the target profile is **greater than or equal to** `threshold`. The target profile itself should not be included in the result. Return the list of matching `id` values in any order. If the target profile itself does not exist in the records, return an empty list.

**Constraints:**

* 2 ≤ `records.length` ≤ 10<sup>4</sup>
* `records[0]` contains field names; one of them is always `id`
* All `id` values are unique strings that represent integers.
* 1 ≤ `weights.length` ≤ `records[0].length - 1`
* 0 < `threshold` ≤ 1.0

**Example 1:**

> **Input:** records = [["id", "name", "email", "company"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "Alice", "[alice@gmail.com](mailto:alice@gmail.com)", "Stripe"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "Alicia", "[alice@gmail.com](mailto:alice@gmail.com)", "Stripe"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "Alice", "[alice@yahoo.com](mailto:alice@yahoo.com)", "Google"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "Bob", "[bob@gmail.com](mailto:bob@gmail.com)", "Stripe"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;weights = ["name:0.2", "email:0.5", "company:0.3"], threshold = 0.5, targetUserId = 1
> **Output:** [2]
> **Explanation:** Profile 2 shares both "email" and "company" with the target (ID = 1), resulting in a similarity score of 0.5 + 0.3 = 0.8, which meets the threshold. Profiles 3 and 4 do not reach the threshold.

**Example 2:**

> **Input:** records = [["id", "city", "age"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "NYC", "25"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "NYC", "25"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "NYC", "30"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "LA", "25"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;weights = ["city:0.6", "age:0.4"], threshold = 0.6, targetUserId = 1
> **Output:** [2, 3]

**Example 3:**

> **Input:** records = [["id", "name", "email"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["1", "Alice", "[alice@a.com](mailto:alice@a.com)"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "Bob", "[bob@b.com](mailto:bob@b.com)"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "Charlie", "[charlie@c.com](mailto:charlie@c.com)"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;weights = ["name:0.5", "email:0.5"], threshold = 0.5, targetUserId = 1
> **Output:** []

## 推荐算法

**定位目标记录，按相等字段累加十进制权重**

只求与目标直接相似的用户，不需要求所有用户对，更不能经第三人传递相似性。只比较有权重的列，用十进制数相加能让 0.7 与 0.1 的和准确达到 0.8 的门槛。

有 n 条记录、c 列、w 个参与评分的字段。字段长度与小数精度有界时，平均时间 O(c + nw)，含结果空间 O(c + n)。

## 伪代码

```text
从表头建立列名到列号的索引，单独记下 id 列
将每个权重按原始十进制文本解析，关联到对应列号
在数据行中查找目标编号，若不存在就返回空列表
逐条检查目标以外的记录，初始得分为 0
    遍历有权重的列，当前值与目标值完全相同时加上该列权重
    得分大于或等于十进制阈值时，将该记录的整数编号加入结果
返回入选的编号列表
```

## Solution

```java
import java.math.BigDecimal;
import java.util.*;

public class Solution {
    public List<Integer> findLinkedUsers(String[][] records, String[] weights,
                                         double threshold, int targetUserId) {
        Map<String, Integer> columns = new HashMap<>();
        for (int i = 0; i < records[0].length; i++) {
            columns.put(records[0][i], i);
        }
        int id = columns.get("id");
        Map<Integer, BigDecimal> byColumn = new HashMap<>();
        for (String item : weights) {
            String[] parts = item.split(":");
            byColumn.put(columns.get(parts[0]), new BigDecimal(parts[1]));
        }
        String[] target = null;
        for (int i = 1; i < records.length; i++) {
            if (Integer.parseInt(records[i][id]) == targetUserId) {
                target = records[i];
                break;
            }
        }
        List<Integer> result = new ArrayList<>();
        if (target == null) return result;
        BigDecimal minimum = BigDecimal.valueOf(threshold);
        for (int i = 1; i < records.length; i++) {
            String[] row = records[i];
            if (row == target) continue;
            BigDecimal score = BigDecimal.ZERO;
            for (var entry : byColumn.entrySet()) {
                int col = entry.getKey();
                if (row[col].equals(target[col])) score = score.add(entry.getValue());
            }
            if (score.compareTo(minimum) >= 0) result.add(Integer.parseInt(row[id]));
        }
        return result;
    }
}
```

## Signature

```java
public List<Integer> findLinkedUsers(String[][] records, String[] weights, double threshold, int targetUserId)
```

## Test cases

**Case 1**

```
Input:    records = [["id", "name", "email", "company"], ["1", "Alice", "alice@gmail.com", "Stripe"], ["2", "Alicia", "alice@gmail.com", "Stripe"], ["3", "Alice", "alice@yahoo.com", "Google"], ["4", "Bob", "bob@gmail.com", "Stripe"]]
Input:    weights = ["name:0.2", "email:0.5", "company:0.3"]
Input:    threshold = 0.5
Input:    targetUserId = 1
Expected: [2]
```

**Case 2**

```
Input:    records = [["id", "city", "age"], ["1", "NYC", "25"], ["2", "NYC", "25"], ["3", "NYC", "30"], ["4", "LA", "25"]]
Input:    weights = ["city:0.6", "age:0.4"]
Input:    threshold = 0.6
Input:    targetUserId = 1
Expected: [2, 3]
```

**Case 3**

```
Input:    records = [["id", "name", "email"], ["1", "Alice", "alice@a.com"], ["2", "Bob", "bob@b.com"], ["3", "Charlie", "charlie@c.com"]]
Input:    weights = ["name:0.5", "email:0.5"]
Input:    threshold = 0.5
Input:    targetUserId = 1
Expected: []
```

**Case 4**

```
Input:    records = [["id", "dept", "level", "location", "skill"], ["10", "Eng", "Senior", "SF", "Java"], ["20", "Eng", "Senior", "SF", "Python"], ["30", "Eng", "Junior", "SF", "Java"], ["40", "Sales", "Senior", "NY", "Java"], ["50", "Eng", "Senior", "SF", "Java"], ["60", "Eng", "Mid", "LA", "C++"]]
Input:    weights = ["dept:0.3", "level:0.25", "location:0.25", "skill:0.2"]
Input:    threshold = 0.75
Input:    targetUserId = 10
Expected: [20, 30, 50]
```

**Case 5**

```
Input:    records = [["id", "color", "size"], ["1", "red", "M"], ["2", "red", "M"], ["3", "red", "L"], ["4", "blue", "M"]]
Input:    weights = ["color:0.5", "size:0.5"]
Input:    threshold = 1
Input:    targetUserId = 1
Expected: [2]
```
