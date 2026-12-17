# Find Redeemable Offers

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6a5e8723bd09995a83107ec2/practice?questionId=6a5e8727bd09995a83107ec3 |

## Problem

Each offer has an active time range and a maximum number of redemptions allowed per user. Given `offers`, `events`, and `processingTime`, return the offers that each user can still redeem at that time.

Each `offers[i]` is `[offerId, startAt, endAt, userMaxRedemptionCount]`. Each `events[i]` is `[userId, timestamp, action, offerId]`. All numeric values inside these lists are decimal strings, and `action` is either `"redeem"` or `"unredeem"`.

Events are processed strictly in their input order, even when their timestamps are not sorted. A user starts with a redemption count of `0` for every offer. An event affects that count only when its timestamp:
- Is not later than `processingTime`.
- Falls within the referenced offer's inclusive active range.

For every effective event:

- `"redeem"` increases the user's count for that offer by `1`.
- `"unredeem"` decreases the count by `1`, even when the current count is `0`. The count may therefore become negative.

The redemption limit does not cap the count or prevent an effective event from being applied. It is checked only after all effective events have been applied. For example, if an offer has a limit of `2`, three effective `"redeem"` events produce a count of `3`; the third event is still counted, but the offer is not redeemable because `3` is not less than `2`.

After applying all effective events, an offer is redeemable for a user only when:

- The offer is active at `processingTime`.
- The user's final redemption count is strictly less than `userMaxRedemptionCount`.

Include every distinct user appearing in `events`, even if none of that user's events is effective. Return each user as `[userId, offerId1, offerId2, ...]`. A user with no redeemable offers is represented by `[userId]`. Return users in first-appearance order in `events`, and offer IDs in their input order in `offers`.

**Constraints:**

- 1 ≤ `offers.size()` ≤ 10<sup>5</sup>, and 0 ≤ `events.size()` ≤ 10<sup>5</sup>.
- 0 ≤ `processingTime`, `startAt`, `endAt`, and `timestamp` ≤ 10<sup>9</sup>; `startAt` ≤ `endAt`.
- 1 ≤ `userMaxRedemptionCount` ≤ 10<sup>9</sup>.
- Offer IDs and user IDs are non-empty, offer IDs are unique, and every event refers to an offer in `offers`.
- You can assume that users will only unredeem an offer after a valid `"redeem"` event for that same offer.

**Example 1:**

> **Input:** offers = [["OFFER_A", "1", "100", "2"], ["OFFER_B", "20", "80", "1"], ["OFFER_C", "70", "120", "1"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;events = [["alice", "10", "redeem", "OFFER_A"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "30", "redeem", "OFFER_A"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "40", "unredeem", "OFFER_A"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "25", "redeem", "OFFER_B"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "65", "redeem", "OFFER_C"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "0", "redeem", "OFFER_A"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "50", "redeem", "OFFER_B"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "76", "redeem", "OFFER_C"]],
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;processingTime = 75
> **Output:** [["alice", "OFFER_A", "OFFER_C"], ["bob", "OFFER_A", "OFFER_C"]]
> **Explanation:** All three offers are active at time 75:
> - Alice has one effective redemption of "OFFER_A" after one unredeemed, so she remains below its limit. Her "OFFER_B" count has reached its limit, and her "OFFER_C" event occurs before that offer starts.
> - Bob's "OFFER_A" event is before its start time, his "OFFER_B" count has reached its limit, and his "OFFER_C" event is after the processing time.

**Example 2:**

> **Input:** offers = [["A", "0", "100", "2"], ["B", "0", "100", "1"], ["C", "0", "60", "1"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;events = [["alice", "35", "redeem", "B"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "20", "redeem", "A"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "30", "redeem", "C"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "40", "unredeem", "A"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "25", "redeem", "B"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "55", "redeem", "A"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "55", "unredeem", "A"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;processingTime = 50
> **Output:** [["alice", "A"], ["bob", "A", "B", "C"]]

**Example 3:**

> **Input:** offers = [["A", "0", "100", "1"], ["B", "10", "50", "1"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;events = [["alice", "100", "redeem", "A"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice", "40", "redeem", "B"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "8", "redeem", "A"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["carol", "20", "redeem", "B"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["dave", "35", "redeem", "A"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;processingTime = 30
> **Output:** [["alice", "A", "B"], ["bob", "B"], ["carol", "A"], ["dave", "A", "B"]]

## 推荐算法

**先结算每人每券的净用量，再判断当前能否使用**

一次使用可以被撤销，所以要记录净次数，不能只记是否用过。还要分清两个时间点：事件发生时优惠是否有效，查询时优惠是否仍然有效。用户的出现顺序与事件是否计数无关。

设有 m 个优惠、n 个事件、u 个用户、b 个计数桶。平均时间 O(m + n + um)，不含输出的空间 O(m + u + b)。

## 伪代码

```text
按输入顺序保存优惠，同时用编号索引有效期和每人上限
扫描事件，先记下用户第一次出现的顺序
    晚于查询时刻或发生在优惠有效期之外的事件不计数
    兑换时给这名用户的该券次数加一，撤销时减一
依次为每位用户建立以用户编号开头的结果行：
    按优惠原顺序，选出当前在有效期内且净次数低于上限的券
即使没有可用优惠也保留用户这一行，返回所有行
```

## Solution

```java
import java.util.*;

class Offer {
    public String offerId;
    public int startAt;
    public int endAt;
    public int userMaxRedemptionCount;

    Offer(String offerId, int startAt, int endAt, int userMaxRedemptionCount) {
        this.offerId = offerId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.userMaxRedemptionCount = userMaxRedemptionCount;
    }
}

class Solution {
    public List<List<String>> findRedeemableOffers(List<List<String>> offers, List<List<String>> events, int processingTime) {

        Map<String, Offer> offerById = new HashMap<>();
        List<Offer> offerOrder = new ArrayList<>();

        for (List<String> offerData : offers) {
            Offer offer = parseOffer(offerData);
            offerById.put(offer.offerId, offer);
            offerOrder.add(offer);
        }

        Map<String, Map<String, Integer>> countByUserAndOffer = new HashMap<>();
        Set<String> userOrder = new LinkedHashSet<>();

        for (List<String> event : events) {
            String userId = event.get(0);
            int timestamp = Integer.parseInt(event.get(1));
            String action = event.get(2);
            String offerId = event.get(3);

            userOrder.add(userId);

            if (timestamp > processingTime) {
                continue;
            }

            Offer offer = offerById.get(offerId);
            if (timestamp < offer.startAt || timestamp > offer.endAt) {
                continue;
            }

            Map<String, Integer> countsForUser = countByUserAndOffer.get(userId);
            if (countsForUser == null) {
                countsForUser = new HashMap<>();
                countByUserAndOffer.put(userId, countsForUser);
            }

            int count = countsForUser.getOrDefault(offerId, 0);
            if ("redeem".equals(action)) {
                countsForUser.put(offerId, count + 1);
            } else {
                countsForUser.put(offerId, count - 1);
            }
        }

        List<List<String>> result = new ArrayList<>();

        for (String userId : userOrder) {
            List<String> redeemableOffers = new ArrayList<>();
            redeemableOffers.add(userId);

            Map<String, Integer> countsForUser = countByUserAndOffer.get(userId);

            for (Offer offer : offerOrder) {
                int count = countsForUser == null ? 0 : countsForUser.getOrDefault(offer.offerId, 0);

                if (offer.startAt <= processingTime && processingTime <= offer.endAt
                        && count < offer.userMaxRedemptionCount) {
                    redeemableOffers.add(offer.offerId);
                }
            }

            result.add(redeemableOffers);
        }

        return result;
    }

    private Offer parseOffer(List<String> offerData) {
        return new Offer(offerData.get(0), Integer.parseInt(offerData.get(1)), Integer.parseInt(offerData.get(2)),
                Integer.parseInt(offerData.get(3)));
    }
}
```

## Signature

```java
public List<List<String>> findRedeemableOffers(List<List<String>> offers, List<List<String>> events, int processingTime)
```

## Test cases

**Case 1**

```
Input:    offers = [["OFFER_A", "1", "100", "2"], ["OFFER_B", "20", "80", "1"], ["OFFER_C", "70", "120", "1"]]
Input:    events = [["alice", "10", "redeem", "OFFER_A"], ["alice", "30", "redeem", "OFFER_A"], ["alice", "40", "unredeem", "OFFER_A"], ["alice", "25", "redeem", "OFFER_B"], ["alice", "65", "redeem", "OFFER_C"], ["bob", "0", "redeem", "OFFER_A"], ["bob", "50", "redeem", "OFFER_B"], ["bob", "76", "redeem", "OFFER_C"]]
Input:    processingTime = 75
Expected: [["alice", "OFFER_A", "OFFER_C"], ["bob", "OFFER_A", "OFFER_C"]]
```

**Case 2**

```
Input:    offers = [["A", "0", "100", "2"], ["B", "0", "100", "1"], ["C", "0", "60", "1"]]
Input:    events = [["alice", "35", "redeem", "B"], ["alice", "20", "redeem", "A"], ["alice", "30", "redeem", "C"], ["alice", "40", "unredeem", "A"], ["alice", "25", "redeem", "B"], ["bob", "55", "redeem", "A"], ["bob", "55", "unredeem", "A"]]
Input:    processingTime = 50
Expected: [["alice", "A"], ["bob", "A", "B", "C"]]
```

**Case 3**

```
Input:    offers = [["A", "0", "100", "1"], ["B", "10", "50", "1"]]
Input:    events = [["alice", "100", "redeem", "A"], ["alice", "40", "redeem", "B"], ["bob", "8", "redeem", "A"], ["carol", "20", "redeem", "B"], ["dave", "35", "redeem", "A"]]
Input:    processingTime = 30
Expected: [["alice", "A", "B"], ["bob", "B"], ["carol", "A"], ["dave", "A", "B"]]
```

**Case 4**

```
Input:    offers = [["A", "0", "100", "1"], ["B", "0", "100", "2"]]
Input:    events = [["alice", "10", "redeem", "A"], ["alice", "20", "redeem", "B"], ["alice", "30", "redeem", "B"]]
Input:    processingTime = 50
Expected: [["alice"]]
```

**Case 5**

```
Input:    offers = [["WELCOME", "100", "100", "1"]]
Input:    events = [["sam", "100", "redeem", "WELCOME"]]
Input:    processingTime = 100
Expected: [["sam"]]
```

**Case 6**

```
Input:    offers = [["A", "0", "100", "3"], ["B", "10", "80", "2"]]
Input:    events = [["ivy", "10", "redeem", "A"], ["ivy", "20", "redeem", "A"], ["ivy", "30", "redeem", "A"], ["ivy", "40", "unredeem", "A"]]
Input:    processingTime = 50
Expected: [["ivy", "A", "B"]]
```
