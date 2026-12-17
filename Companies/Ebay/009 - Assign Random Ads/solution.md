# Assign Random Ads

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a19fec7c81f779dc6a2370c/practice?questionId=6a19fed3c81f779dc6a2370d |

## Problem

You are building a simple ads platform that assigns ads to browser positions for a specific user.

You are given the following inputs:

* `browserPositions`: a list of browser position names. Positions must be considered in the given order.
* `candidateAds`: a list of ads that may be shown during this call.
* `userAdState`: a map from `adId` to the number of times the user has already seen that ad.

  * An `adId` missing from `userAdState` has a display count of `0`.
  * Entries in `userAdState` for ads not included in `candidateAds` do not affect the result.

You are also given a custom data structure `Ad`:

```java
class Ad {
    String adId;
    int maxDisplay;
}
```

* `adId` is the unique identifier of the ad.
* `maxDisplay` is the maximum number of times the ad may be shown to this user.

You must assign at most one ad to each browser position.

An ad may be assigned only when its current display count is **strictly less than** its `maxDisplay`. Each successful assignment immediately increases that ad's display count by `1`, and the updated count applies to all remaining positions in the same call.

The following selection rules apply:

* Ads that have not yet been selected during the current call are preferred.
* As long as at least one eligible ad has not been used in the current call, the selected ad must come from those unused eligible ads.
* Once every currently eligible ad has been used at least once, eligible ads may be selected again.
* Whenever multiple ads satisfy the applicable rule, choose one of them **uniformly at random**.
* An ad must never be assigned after reaching its `maxDisplay`.
* If no ad is eligible for a position, leave that position unfilled.

Return a list of successful assignments in the same order as their corresponding positions. Each assignment must use the following format:
`"<adId>:<position>"`. Unfilled positions are omitted from the result.

Because ad selection is random, the same input may produce different valid outputs. Any output is correct if it follows all eligibility, display-limit, unused-ad preference, randomness, and ordering rules.

**Constraints:**

* 1 ≤ `browserPositions.size()` ≤ 100
* 1 ≤ `candidateAds.size()` ≤ 1000
* Every `adId` in `candidateAds` is non-empty and distinct.
* 1 ≤ `maxDisplay` ≤ 1000 for every ad.
* All counts in `userAdState` are non-negative integers.

**Example:**

> **Input:** browserPositions = ["top", "bottom", "sidebar"], candidateAds = [Ad("ad-1", 5), Ad("ad-2", 5), Ad("ad-3", 5)], userAdState = {}
>
> **Output (one possible result):** ["ad-3:top", "ad-2:bottom", "ad-1:sidebar"]
>
> **Explanation:** All three ads are initially eligible. Since an unused eligible ad must be preferred for each position, the three positions receive three different ads. The order is random, so any permutation of the three ads is valid.

## 推荐算法

**按位置重建候选列表，优先从本轮没用过的合格广告中等概率抽取**

历史展示次数决定广告是否还有额度，本次调用的已用集合只决定优先级。每次选中就立刻更新这两种信息。没有未用的合格广告时才允许复用，达到展示上限的广告即使已用完其他选项也不能再选。

设位置 p 个，候选广告 a 个，输出串总长 L。按编号哈希与随机下标访问为常数计，平均时间 O(pa + L)，临时候选及已用集合空间 O(a)，输出空间 O(L)。

## 伪代码

```text
建立本次已用编号集合，按输入顺序逐一处理展示位置
    每个位置都重新准备合格列表和其中本次尚未用过的列表
    逐个查看候选，历史次数缺省为 0，小于展示上限才放入相应列表
    若没有合格广告，略过该位置，不输出占位项
    优先选未用列表，仅当它为空时选全部合格列表
    等概率抽一个下标，按 广告编号:位置 追加结果
    立即把用户表中该广告的次数加一，并将编号记作本次已用
返回成功分配的列表
```

## Solution

```java
import java.util.*;

class Ad {
    String adId;
    int maxDisplay;

    public Ad(String adId, int maxDisplay) {
        this.adId = adId;
        this.maxDisplay = maxDisplay;
    }

    @Override
    public String toString() {
        return "Ad{" + "adId='" + adId + '\'' + ", maxDisplay=" + maxDisplay + '}';
    }
}

public class Solution {
    private final Random random = new Random();

    public List<String> assignAds(List<String> browserPositions, List<Ad> candidateAds,
            Map<String, Integer> userAdState) {
        List<String> result = new ArrayList<>();
        Set<String> used = new HashSet<>();

        for (String position : browserPositions) {
            List<Ad> unused = new ArrayList<>();
            List<Ad> eligibleAds = new ArrayList<>();

            for (Ad ad : candidateAds) {
                int currentCount = userAdState.getOrDefault(ad.adId, 0);

                if (currentCount < ad.maxDisplay) {
                    eligibleAds.add(ad);

                    if (!used.contains(ad.adId)) {
                        unused.add(ad);
                    }
                }
            }

            if (eligibleAds.isEmpty()) {
                continue;
            }

            // Prefer unused ads first.
            List<Ad> pool = !unused.isEmpty() ? unused : eligibleAds;
            Ad selected = pool.get(random.nextInt(pool.size()));
            result.add(selected.adId + ":" + position);

            userAdState.put(selected.adId, userAdState.getOrDefault(selected.adId, 0) + 1);
            used.add(selected.adId);
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println(" ========= Test 1 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 5), new Ad("ad-2", 5), new Ad("ad-3", 5));
        Map<String, Integer> userAdState = new HashMap<>();
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test2() {
        System.out.println(" ========= Test 2 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar", "footer");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 3), new Ad("ad-2", 3));
        Map<String, Integer> userAdState = new HashMap<>();
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test3() {
        System.out.println(" ========= Test 3 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 2), new Ad("ad-2", 3), new Ad("ad-3", 1));
        Map<String, Integer> userAdState = new HashMap<>();
        userAdState.put("ad-1", 1);
        userAdState.put("ad-2", 2);
        userAdState.put("ad-3", 0);
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test4() {
        System.out.println(" ========= Test 4 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 1), new Ad("ad-2", 2), new Ad("ad-3", 2));

        Map<String, Integer> userAdState = new HashMap<>();
        userAdState.put("ad-1", 1);
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test5() {
        System.out.println(" ========= Test 5 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 1), new Ad("ad-2", 2));
        Map<String, Integer> userAdState = new HashMap<>();
        userAdState.put("ad-1", 1);
        userAdState.put("ad-2", 2);
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    /**
     * Helper function to validate the result and print the result.
     */
    private static void validateAnswerAndPrintResult(List<String> result, List<String> positions, List<Ad> candidateAds,
            Map<String, Integer> initialUserAdState, Map<String, Integer> finalUserAdState) {
        for (String assignment : result) {
            System.out.println(assignment);
        }

        System.out.println("Updated userAdState:");
        System.out.println(finalUserAdState);

        Set<String> validPositions = new HashSet<>(positions);
        Set<String> usedPositions = new HashSet<>();

        Map<String, Integer> maxDisplaysByAdId = new HashMap<>();
        int initiallyEligibleAdCount = 0;

        for (Ad ad : candidateAds) {
            maxDisplaysByAdId.put(ad.adId, ad.maxDisplay);

            if (initialUserAdState.getOrDefault(ad.adId, 0) < ad.maxDisplay) {
                initiallyEligibleAdCount++;
            }
        }

        Map<String, Integer> expectedFinalState = new HashMap<>(initialUserAdState);
        Set<String> usedAds = new HashSet<>();
        int resultIndex = 0;
        boolean isValid = true;

        for (String expectedPosition : positions) {
            Set<String> eligibleAdIds = new HashSet<>();

            for (Ad ad : candidateAds) {
                if (expectedFinalState.getOrDefault(ad.adId, 0) < ad.maxDisplay) {
                    eligibleAdIds.add(ad.adId);
                }
            }

            if (resultIndex >= result.size()) {
                isValid = eligibleAdIds.isEmpty() && expectedFinalState.equals(finalUserAdState);
                break;
            }

            String assignment = result.get(resultIndex);
            String[] parts = assignment.split(":", -1);

            if (parts.length != 2) {
                isValid = false;
                break;
            }

            String adId = parts[0];
            String position = parts[1];

            if (!validPositions.contains(position)) {
                isValid = false;
                break;
            }

            if (!position.equals(expectedPosition)) {
                if (!eligibleAdIds.isEmpty()) {
                    isValid = false;
                    break;
                }

                continue;
            }

            if (!usedPositions.add(position)) {
                isValid = false;
                break;
            }

            if (!eligibleAdIds.contains(adId)) {
                isValid = false;
                break;
            }

            int nextDisplayCount = expectedFinalState.getOrDefault(adId, 0) + 1;

            if (nextDisplayCount > maxDisplaysByAdId.get(adId)) {
                isValid = false;
                break;
            }

            expectedFinalState.put(adId, nextDisplayCount);

            if (initiallyEligibleAdCount >= positions.size() && !usedAds.add(adId)) {
                isValid = false;
                break;
            }

            resultIndex++;
        }

        if (isValid && resultIndex == positions.size()) {
            isValid = resultIndex == result.size() && expectedFinalState.equals(finalUserAdState);
        }

        System.out.println("Valid assignment: " + isValid);
        System.out.println();
    }
}
```

## Signature

```java
public List<List<Integer>> assignAds(List<String> positions, List<String> candidateAds, List<Integer> limits, List<Integer> counts)
```

## Test cases

**Case 1**

```
Input:    positions = ["top", "bottom", "middle"]
Input:    candidateAds = ["A", "B", "C"]
Input:    limits = [2, 1, 3]
Input:    counts = [1, 1, 0]
Expected: [[0, 2, -1], [2, 1, 1]]
```

**Case 2**

```
Input:    positions = ["p1", "p2", "p3", "p4"]
Input:    candidateAds = ["X", "Y", "Z", "W"]
Input:    limits = [1, 2, 1, 3]
Input:    counts = [1, 0, 1, 2]
Expected: [[1, 3, -1, -1], [1, 1, 1, 3]]
```

**Case 3**

```
Input:    positions = ["x", "y", "z"]
Input:    candidateAds = ["A", "B", "C", "D", "E"]
Input:    limits = [1, 1, 1, 2, 5]
Input:    counts = [1, 1, 1, 1, 4]
Expected: [[3, 4, -1], [1, 1, 1, 2, 5]]
```

**Case 4**

```
Input:    positions = ["p1", "p2", "p3"]
Input:    candidateAds = ["A", "B", "C"]
Input:    limits = [1, 2, 3]
Input:    counts = [1, 2, 3]
Expected: [[-1, -1, -1], [1, 2, 3]]
```

**Case 5**

```
Input:    positions = ["a", "b", "c", "d"]
Input:    candidateAds = ["P", "Q"]
Input:    limits = [10, 10]
Input:    counts = [3, 7]
Expected: [[0, 1, -1, -1], [4, 8]]
```

**Case 6**

```
Input:    positions = ["only"]
Input:    candidateAds = ["X"]
Input:    limits = [1]
Input:    counts = [0]
Expected: [[0], [1]]
```

**Case 7**

```
Input:    positions = ["s1", "s2", "s3"]
Input:    candidateAds = ["A", "B", "C", "D", "E"]
Input:    limits = [1, 1, 3, 2, 1]
Input:    counts = [0, 1, 2, 2, 0]
Expected: [[0, 2, 4], [1, 1, 3, 2, 1]]
```

**Case 8**

```
Input:    positions = ["top", "bottom"]
Input:    candidateAds = ["A", "B", "C", "D"]
Input:    limits = [5, 5, 5, 5]
Input:    counts = [0, 1, 2, 3]
Expected: [[0, 1], [1, 2, 2, 3]]
```
