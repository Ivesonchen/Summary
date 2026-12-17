# IPO Share Allocation

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/6987b22efedd959e9aa44513/practice?questionId=6987b235fedd959e9aa44515 |

## Problem

You are conducting an IPO auction to allocate a fixed number of shares to potential investors.

An initial public offering (IPO) refers to the process of offering shares of a private corporation to the public in a new stock issuance. Public share issuance allows a company to raise capital from public investors. IPO process can go through a typical auction, and the IPO price is not set before the auction. Potential buyers are able to bid for the shares they want and the price they are willing to pay. The bidders who were willing to pay the highest price are then allocated the shares available.

Before the auction ends, potential buyers can submit bids containing: user ID, number of shares, bidding price, and timestamp.

Once all the bids are submitted, the allotted placement is assigned to the bidders from the highest bids down, until all of the allotted shares are assigned. The auction assigns shares in multiple rounds until all shares are allocated or no more bids. In each round, it finds the bids with highest prices, assigns the shares, and removes the assigned bids:

1. If the bid (with the highest price) has only **1 bidders**, the bidder gets shares he/she bids for (or gets whatever is left if the unallocated shares are less than the bid shares);

2. If the bids (with the highest price) have **multiple bidders**, the bidders are assigned shares as follows:
   Shares are distributed **round robin** style (i.e. one share per bidder in sequence until shares are all allocated) to bidders in the same price group, with the bidders sorted by timestamp. Once a bidder gets the number of shares they bid for, they will be removed from the above iterative process, and the process will then continue until all bidders are removed or the shares get exhausted, whichever comes first.

You are given:
- `totalShares`: an integer representing the total number of shares available.
- `bids`: a list of bids, where each bid is represented as `[userId, sharesRequested, bidPrice, timestamp]`.

Return the list of bidders with **no share allocation**, sorted in the **ascending** order of `userId`.

**Constraints:**
- 0 < `totalShares` ≤ `$$10^3$$`
- 0 < `bids.length`  ≤ `$$10^5$$`
- `sharesRequested`, `bidPrice` > 0
- `timestamp` is unique within the input

**Example 1:**
> **Input:** bids = [[1, 1, 101, 0], [1, 2, 100, 1], [2, 4, 100, 2], [3, 1, 99, 3], [4, 2, 100, 4]], totalShares = 3
> **Output:** [3, 4]
> **Explanation:**
> 1. **Price 101**: User 1 (t=0) is allocated 1 share. Remaining: 2.
> 2. **Price 100**: Users 1 (t=1), 2 (t=2), and 4 (t=4) are in this group. Sorted by time: User 1, User 2, User 4.
>    - Round 1: User 1 gets 1 share, User 2 gets 1 share. Remaining: 0.
>    - User 4 gets 0 shares.
> 3. **Price 99**: User 3 (t=3) gets 0 shares because shares are exhausted.
>
> Therefore, User 1 has 2 shares, User 2 has 1 share, User 3 and User 4 have 0 shares.

**Example 2:**
> **Input:** bids = [[1, 10, 100, 5], [2, 10, 90, 1]], totalShares = 5
> **Output:** [2]

**Example 3:**
> **Input:** bids = [[1, 2, 100, 1], [2, 2, 100, 2]], totalShares = 3
> **Output:** []

## 推荐算法

**按报价分组，把轮流配股中能走完的整轮合并**

同价订单按时间排队。在最小剩余需求归零前，队伍不变，每过一轮每单恰好多一股。可以一次发完这些整轮，只有最后不够一轮时才要看谁排在前面。配股按订单轮转，判断有没有中签则按用户合计。

设有 n 笔订单、S 股。每批整轮扫描的订单数不超过这批发出的股数，残轮至多一次。平均时间 O(n log n + S)，空间 O(n)。

## 伪代码

```text
登记所有用户，初始获股数均为 0
按报价从高到低处理各组，余股为 0 就停止
    组内按时间从早到晚排好，单笔订单直接分到需求和余股中的较小值
    多笔订单则在还有余股和未满足订单时重复配股
        完整轮数取「余股整除在队订单数」与「队内最小剩余需求」的较小值
        能发整轮就给每单这么多股，否则从队首起每单给一股，发完即止
        把配股记到对应用户，扣减余股与各单需求，保持原顺序移走已满足的订单
筛出总获股数为 0 的用户，按用户编号升序返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> getResults(List<List<Integer>> bids, int totalShares) {
        Map<Integer, Integer> userAllocations = new HashMap<>();
        Set<Integer> allUsers = new HashSet<>();

        for (List<Integer> bid : bids) {
            int userId = bid.get(0);
            allUsers.add(userId);
            if (!userAllocations.containsKey(userId)) {
                userAllocations.put(userId, 0);
            }
        }

        // Process by highest price first; within same price, round-robin by timestamp.
        bids.sort((a, b) -> Integer.compare(b.get(2), a.get(2)));

        int i = 0;
        int n = bids.size();
        int remainingShares = totalShares;

        while (i < n && remainingShares > 0) {
            int currentPrice = bids.get(i).get(2);
            List<List<Integer>> group = new ArrayList<>();
            while (i < n && bids.get(i).get(2) == currentPrice) {
                group.add(new ArrayList<>(bids.get(i)));
                i++;
            }

            group.sort((a, b) -> Integer.compare(a.get(3), b.get(3)));

            if (group.size() == 1) {
                List<Integer> bid = group.get(0);
                int userId = bid.get(0);
                int requested = bid.get(1);
                int allocate = Math.min(remainingShares, requested);
                userAllocations.put(userId, userAllocations.get(userId) + allocate);
                remainingShares -= allocate;
            } else {
                // Round-robin: bulk cycles then partial pass when shares < bidders.
                while (remainingShares > 0 && group.size() > 0) {
                    int minReq = group.get(0).get(1);
                    for (List<Integer> b : group) {
                        if (b.get(1) < minReq) {
                            minReq = b.get(1);
                        }
                    }

                    int count = group.size();
                    int cycles = remainingShares / count;
                    int runCycles = Math.min(cycles, minReq);

                    if (runCycles > 0) {
                        for (List<Integer> b : group) {
                            b.set(1, b.get(1) - runCycles);
                            userAllocations.put(b.get(0), userAllocations.get(b.get(0)) + runCycles);
                        }
                        remainingShares -= runCycles * count;
                    }

                    if (runCycles == 0) {
                        for (int j = 0; j < group.size(); j++) {
                            if (remainingShares == 0) {
                                break;
                            }
                            List<Integer> bid = group.get(j);
                            if (bid.get(1) > 0) {
                                bid.set(1, bid.get(1) - 1);
                                userAllocations.put(bid.get(0), userAllocations.get(bid.get(0)) + 1);
                                remainingShares -= 1;
                            }
                        }
                    }

                    List<List<Integer>> activeGroup = new ArrayList<>();
                    for (List<Integer> b : group) {
                        if (b.get(1) > 0) {
                            activeGroup.add(b);
                        }
                    }
                    group = activeGroup;
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int userId : allUsers) {
            if (userAllocations.get(userId) == 0) {
                result.add(userId);
            }
        }

        Collections.sort(result);
        return result;
    }
}
```

## Signature

```java
public List<Integer> getResults(List<List<Integer>> bids, int totalShares)
```

## Test cases

**Case 1**

```
Input:    bids = [[1, 1, 101, 0], [1, 2, 100, 1], [2, 4, 100, 2], [3, 1, 99, 3], [4, 2, 100, 4]]
Input:    totalShares = 3
Expected: [3, 4]
```

**Case 2**

```
Input:    bids = [[1, 10, 100, 5], [2, 10, 90, 1]]
Input:    totalShares = 5
Expected: [2]
```

**Case 3**

```
Input:    bids = [[1, 2, 100, 1], [2, 2, 100, 2]]
Input:    totalShares = 3
Expected: []
```

**Case 4**

```
Input:    bids = [[1, 5, 100, 1], [1, 5, 90, 2], [2, 5, 95, 3]]
Input:    totalShares = 2
Expected: [2]
```

**Case 5**

```
Input:    bids = [[1, 2, 100, 1], [2, 2, 100, 2]]
Input:    totalShares = 3
Expected: []
```

**Case 6**

```
Input:    bids = [[1, 1000, 10, 1], [2, 2000, 10, 2]]
Input:    totalShares = 2000
Expected: []
```

**Case 7**

```
Input:    bids = [[1, 100, 10, 1], [2, 100, 10, 2]]
Input:    totalShares = 150
Expected: []
```

**Case 8**

```
Input:    bids = []
Input:    totalShares = 100
Expected: []
```

**Case 9**

```
Input:    bids = [[1, 2, 5, 0], [2, 1, 4, 2], [3, 5, 4, 6]]
Input:    totalShares = 3
Expected: [3]
```
