# Max Consecutive ON Servers

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/678005e76fee41e51af73dd7/practice?questionId=67800c576fee41e51af73dd8 |

## Problem

A company has a cluster of `$$n$$` servers. Some are in the "OFF" state while others are "ON". The developers responsible for maintaining the servers have access to a special operation to change the states. In each operation, they can choose a contiguous sequence of servers and flip their states, i.e., "ON" to "OFF" and vice versa. Due to operational constraints, this operation can be performed on the cluster a maximum of `k` times.

Given a binary string `serverStates` of length `$$n$$`, where '1' represents "ON", '0' represents "OFF", and an integer `k`. Return the **maximum** possible number of consecutive "ON" servers after **at most** `k` operations.

**Constraints:**
- 0 ≤ `k` ≤ 100
- 1 ≤ `serverStates.length` ≤ `$$10^5$$`

**Example 1:**

> **Input:** serverStates = "00010", k = 1
> **Output:** 4
> **Explanation:** It is optimal to apply the special operations on consecutive indices (0-based indexing) as follows:
    - Flip indices from 0 to 2 giving states = "11110".
    - After 1 operation, there are a maximum of 4 consecutive "ON" servers.

**Example 2:**

> **Input:** serverStates = "1001", k = 2
> **Output:** 4
> **Explanation:** It is optimal to apply the special operations on consecutive indices (0-based indexing) as follows:
    - Flip indices from 1 to 2, giving states = "1111".
    - After 1 operation, there are a maximum of 4 consecutive "ON" servers.

**Example 3:**

> **Input:** serverStates = "11101010110011", k = 2
> **Output:** 8
> **Explanation:** It is optimal to apply the special operations on consecutive indices (0-based indexing) as follows:
    - Flip indices from 7 to 9 given states = "1110101**100**0011"
    - Flip indices from 8 to 11 given states = "11101011**1111**11"
    - After 2 operations, a maximum of 8 consecutive "ON" servers can be obtained.

## 推荐算法

**滑动窗口限制连续零段的数量**

一次翻转能把整段连续的 0 变成 1。两个零段中间的 1 必须保持不变，合并翻转后还需再改回来。因此要全变成 1 的窗口最多含 k 段零。缩窗时要等最左侧那一整段零退出才减少段数。

窗口两端各移动至多 n 次。时间 O(n)，额外空间 O(1)。

## 伪代码

```text
窗口从左端开始，零段数和最长长度都置零
向右扩展，每遇到一个新零段的第一个 0，段数加一
当零段数超过 k 时不断收缩左端：
    若移走的是一个零段在当前窗口里的最后一个 0，段数减一
    左端前进一步
用合法窗口长度更新最长值，最终返回最长值
```

## Solution

```java
class Solution {
    public int maxConsecutiveOnServers(String serverStates, int k) {
        int left = 0, groups = 0, longest = 0;
        for (int right = 0; right < serverStates.length(); right++) {
            if (serverStates.charAt(right) == '0' &&
                    (right == left || serverStates.charAt(right - 1) == '1')) {
                groups++;
            }
            while (groups > k) {
                if (serverStates.charAt(left) == '0' &&
                        (left == right || serverStates.charAt(left + 1) == '1')) {
                    groups--;
                }
                left++;
            }
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }
}
```

## Signature

```java
public int maxConsecutiveOnServers(String serverStates, int k)
```

## Test cases

**Case 1**

```
Input:    serverStates = "00010"
Input:    k = 1
Expected: 4
```

**Case 2**

```
Input:    serverStates = "1001"
Input:    k = 2
Expected: 4
```

**Case 3**

```
Input:    serverStates = "11101010110011"
Input:    k = 2
Expected: 8
```

**Case 4**

```
Input:    serverStates = "111111"
Input:    k = 1
Expected: 6
```

**Case 5**

```
Input:    serverStates = "000000"
Input:    k = 2
Expected: 6
```

**Case 6**

```
Input:    serverStates = "110100110"
Input:    k = 0
Expected: 2
```

**Case 7**

```
Input:    serverStates = "1010101"
Input:    k = 3
Expected: 7
```

**Case 8**

```
Input:    serverStates = "0"
Input:    k = 1
Expected: 1
```

**Case 9**

```
Input:    serverStates = "1"
Input:    k = 0
Expected: 1
```

**Case 10**

```
Input:    serverStates = "101010101"
Input:    k = 2
Expected: 5
```

**Case 11**

```
Input:    serverStates = "0000"
Input:    k = 0
Expected: 0
```
