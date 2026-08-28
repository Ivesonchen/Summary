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
