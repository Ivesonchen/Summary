# Valid Time Combinations

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING, DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6796b99ab10bc587828f27af/practice?questionId=6796ba03b10bc587828f27b0 |

## Problem

Given four integers A, B, C, and D representing digits, determine the number of valid times that can be displayed on a 24-hour digital clock using each digit exactly once, where the valid time range spans from "00:00" to "23:59".

**Constraints:**
- A, B, C, and D are integers within the range [0, 9].

**Example 1:**
> **Input:** A = 1, B = 8, C = 3, D = 2
**Output:** 6
**Explanation:** The valid times are "12:38", "13:28", "18:23", "18:32", "21:38", and "23:18".

**Example 2:**
> **Input:** A = 2, B = 3, C = 3, D = 2
**Output:** 3
**Explanation:** The valid times are "22:33", "23:23", and "23:32".

**Example 3:**
> **Input:** A = 6, B = 2, C = 4, D = 7
**Output:** 0

## 推荐算法

**回溯排列四个数位，用集合去重合法时刻**

同一个数位只能用一次，所以按输入位置做选择。两个位置可能给出相同数字，交换它们不会改变钟面读数。把合法的时分写成统一格式存入集合，就能只计一次。

固定 4 位，至多检查 4! 种排列，时间 O(1)，空间 O(1)。

## 伪代码

```text
清空本次的合法时刻集合，从空排列开始
若已选满四位，用前两位组成小时，后两位组成分钟
    若小时不超过 23 且分钟不超过 59，按 HH:mm 补零后加入集合
    返回上一层
否则依次挑选尚未使用的位置
    记为已用，把数字接到末尾，继续填下一位
    回来后移除末位并释放这个位置
枚举完毕后返回集合大小
```

## Solution

```java
import java.util.*;

class Solution {
    private final List<Integer> track = new ArrayList<>();
    private final boolean[] used = new boolean[4];
    private final Set<String> valid = new HashSet<>();

    public int validTime(int a, int b, int c, int d) {
        valid.clear();
        dfs(new int[]{a, b, c, d});
        return valid.size();
    }

    public void dfs(int[] nums) {
        if (track.size() == 4) {
            int hours = track.get(0) * 10 + track.get(1);
            int minutes = track.get(2) * 10 + track.get(3);
            if (hours <= 23 && minutes <= 59) {
                valid.add(String.format("%02d:%02d", hours, minutes));
            }
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            track.add(nums[i]);
            used[i] = true;
            dfs(nums);
            used[i] = false;
            track.remove(track.size() - 1);
        }
    }
}
```

## Signature

```java
public int validTime(int a, int b, int c, int d)
```

## Test cases

**Case 1**

```
Input:    a = 1
Input:    b = 8
Input:    c = 3
Input:    d = 2
Expected: 6
```

**Case 2**

```
Input:    a = 2
Input:    b = 3
Input:    c = 3
Input:    d = 2
Expected: 3
```

**Case 3**

```
Input:    a = 6
Input:    b = 2
Input:    c = 7
Input:    d = 7
Expected: 0
```

**Case 4**

```
Input:    a = 1
Input:    b = 1
Input:    c = 1
Input:    d = 2
Expected: 4
```

**Case 5**

```
Input:    a = 2
Input:    b = 3
Input:    c = 5
Input:    d = 9
Expected: 1
```
