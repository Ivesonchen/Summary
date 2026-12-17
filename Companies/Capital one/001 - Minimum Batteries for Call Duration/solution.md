# Minimum Batteries for Call Duration

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a4d9fc6e73e4abccc9c43e/practice?questionId=69a4da066e73e4abccc9c43f |

## Problem

Your phone starts at `0` battery, and you must keep a call active for a required duration.

You are given two arrays over a circular battery sequence:

- `usageDuration[i]`: minutes battery `i` can power the phone after one full charge.
- `chargeTime[i]`: minutes battery `i` needs to become fully recharged after being drained.

Select a **contiguous** segment from this circular sequence, then use batteries in that segment from left to right repeatedly:

- Only one battery powers the call at any moment.
- Other drained batteries can recharge while one battery is in use.
- A battery can be reused only after it is **fully recharged**.
- If the next battery is not ready when needed, the call drops immediately.

Return the **minimum** number of batteries needed to sustain the call for at least `callDuration` minutes, or return `-1` if impossible.

**Constraints:**

- 1 ≤ `callDuration` ≤ `$$10^6$$`
- 1 ≤ `usageDuration.length` = `chargeTime.length` ≤ 2000
- 1 ≤ `usageDuration[i]` ≤ `$$10^4$$`
- 1 ≤ `chargeTime[i]` ≤ `$$10^4$$`

**Example 1:**

> **Input:** callDuration = 120, usageDuration = [30, 30, 30, 30, 30], chargeTime = [5, 5, 5, 5, 5]
> **Output:** 2
> **Explanation:** The battery usage process is as follows:
>
> - Using any two adjacent batteries is enough.
> - While one battery is used for 30 minutes, the other needs only 5 minutes to recharge, so the alternation can continue and reach 120 minutes.

**Example 2:**

> **Input:** callDuration = 200, usageDuration = [40, 50], chargeTime = [60, 70]
> **Output:** -1

**Example 3:**

> **Input:** callDuration = 60, usageDuration = [20, 25, 15], chargeTime = [30, 30, 30]
> **Output:** 3

## 推荐算法

**枚举环形起点，递增维护第二轮能用的前缀**

设选中电池用一轮共需 T 分钟。电池 i 放完电后，离下一次上场还有 T 减去自身使用时长这么久。若每块都来得及充满，就能一直循环。否则通话也能撑到第二轮第一块没准备好的电池之前，不必强求整轮都能重复。

电池数 n。固定起点后，段尾和可复用前缀的末尾都只向前移动，时间 O(n²)，辅助空间 O(1)。

## 伪代码

```text
先把最少块数设为 n+1，依次尝试每个起点
    第一轮总时长 T、可复用前缀长度和前缀续航都从 0 开始
    循环向右扩展一块，长度不超过 n 且必须比已知答案短
        把新增电池的使用时间加到 T
        从前缀后的第一块起，只要使用时间加充电时间不超过 T
            就把这块加入可复用前缀，累加前缀续航，不越过当前段尾
        若整个段都能复用，或 T 加前缀续航已够通话
            记下当前长度并结束这个起点的尝试
返回最少块数，若没有可行段就返回 −1
```

## Solution

```java
class Solution {
    public int minBatteries(int callDuration, int[] usageDuration, int[] chargeTime) {
        int n = usageDuration.length;
        int best = n + 1;
        for (int start = 0; start < n; start++) {
            int cycle = 0;
            int ready = 0, extra = 0;
            for (int length = 1; length <= n && length < best; length++) {
                cycle += usageDuration[(start + length - 1) % n];
                while (ready < length) {
                    int i = (start + ready) % n;
                    if (cycle < usageDuration[i] + chargeTime[i]) break;
                    extra += usageDuration[i];
                    ready++;
                }
                if (ready == length || cycle + extra >= callDuration) {
                    best = length;
                    break;
                }
            }
        }
        return best <= n ? best : -1;
    }
}
```

## Signature

```java
public int minBatteries(int callDuration, int[] usageDuration, int[] chargeTime)
```

## Test cases

**Case 1**

```
Input:    callDuration = 120
Input:    usageDuration = [30, 30, 30, 30, 30]
Input:    chargeTime = [5, 5, 5, 5, 5]
Expected: 2
```

**Case 2**

```
Input:    callDuration = 200
Input:    usageDuration = [40, 50]
Input:    chargeTime = [60, 70]
Expected: -1
```

**Case 3**

```
Input:    callDuration = 60
Input:    usageDuration = [20, 25, 15]
Input:    chargeTime = [30, 30, 30]
Expected: 3
```

**Case 4**

```
Input:    callDuration = 300
Input:    usageDuration = [40, 50, 60, 70]
Input:    chargeTime = [200, 200, 200, 200]
Expected: -1
```

**Case 5**

```
Input:    callDuration = 260
Input:    usageDuration = [30, 30, 100, 30]
Input:    chargeTime = [90, 90, 90, 90]
Expected: 4
```

**Case 6**

```
Input:    callDuration = 240
Input:    usageDuration = [80, 80, 80]
Input:    chargeTime = [160, 160, 160]
Expected: 3
```

**Case 7**

```
Input:    callDuration = 500
Input:    usageDuration = [5, 200, 5, 200, 5, 200]
Input:    chargeTime = [400, 10, 400, 10, 400, 10]
Expected: 3
```
