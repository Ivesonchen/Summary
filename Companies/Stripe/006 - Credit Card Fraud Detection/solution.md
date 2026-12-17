# Credit Card Fraud Detection

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/6a1a0a12c81f779dc6a23752/practice?questionId=6a1a0a50c81f779dc6a23753 |

## Problem

A payment platform processes payments on behalf of merchants. Each payment starts as an authorization request, representing an intent to transfer funds from an end user's credit card to a merchant.

You are given `requests`, a list of Authorization Requests. Each request is encoded as a CSV string in the following format: `"<timestamp_seconds>,<unique_id>,<amount>,<card_number>,<merchant>"`. All input records are pre-validated and guaranteed to be well-formed. For this part, the platform's policy is simple: Approve every request.

Write a function that returns a human-readable report containing all requests in **chronological order**. Requests should be sorted by `timestamp_seconds` in **numeric** order, not lexicographic order.

Each output line should use the following format: `"<timestamp> <unique_id> <amount> APPROVE"`, with single spaces separating fields in the output. The `amount` must be preserved exactly as it appears in the input string.

**Constraints:**
- 1 ≤ `requests.size()` ≤ `$$10^5$$`
- 1 ≤ `timestamp_seconds` ≤ `$$10^9$$`; all timestamps are distinct
- `amount` is a positive decimal value, such as `5.60` or `500.00`
- No field contains commas or surrounding whitespace
- Field values consist only of alphanumeric characters, underscores, and periods

**Example 1:**
> **Input:** requests = ["10,R2,200.00,card_b,shop_b", "2,R1,50.00,card_a,shop_a", "9,R3,90.00,card_c,shop_c"]
> **Output:** ["2 R1 50.00 APPROVE", "9 R3 90.00 APPROVE", "10 R2 200.00 APPROVE"]
> **Explanation:**
> - All requests are approved.
> - The requests are sorted by timestamp numerically: 2, then 9, then 10.
> - The output keeps each request's original amount string and appends "APPROVE".

**Example 2:**
> **Input:** requests = ["5,R1,5.60,4242424242424242,bobs_burgers", "10,R2,500.00,4242111111111111,a_corp"]
> **Output:** ["5 R1 5.60 APPROVE", "10 R2 500.00 APPROVE"]

**Example 3:**
> **Input:** requests = ["5,R1,500.00,card_a,shop_a", "3,R2,0.10,card_b,shop_b"]
> **Output:** ["3 R2 0.10 APPROVE", "5 R1 500.00 APPROVE"]

## 推荐算法

**按数值时间戳排序，保留原金额文本生成报告**

本阶段所有请求一律批准，不需要风险打分。把时间戳当数字比较，才能让第 2 秒排在第 10 秒前。金额不参与计算，直接保留原串就不会丢掉 5.60 的末尾零。

请求数 n，总字符数 L，时间戳位数有界。时间 O(L + n log n)，拆列、排序与报告共占空间 O(L)。

## 伪代码

```text
把每条记录按逗号拆成五个字段，保存各字段的原文
按第一列转成的整数从小到大排列记录
按排列顺序处理每条记录
    取时间戳、请求编号和金额原文，忽略其余两列
    在末尾加上 APPROVE，用单个空格拼成报告行
返回按时间递增排列的报告列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> generateReport(List<String> requests) {
        List<String[]> rows = new ArrayList<>();
        for (String req : requests) {
            rows.add(req.split(","));
        }

        rows.sort((a, b) -> Integer.compare(Integer.parseInt(a[0]), Integer.parseInt(b[0])));

        List<String> report = new ArrayList<>();
        for (String[] fields : rows) {
            report.add(fields[0] + " " + fields[1] + " " + fields[2] + " APPROVE");
        }

        return report;
    }
}
```

## Signature

```java
public List<String> generateReport(List<String> requests)
```

## Test cases

**Case 1**

```
Input:    requests = ["10,R1,100.00,1111111111111111,shop_a", "2,R2,20.00,2222222222222222,shop_b", "9,R3,90.00,3333333333333333,shop_c"]
Expected: ["2 R2 20.00 APPROVE", "9 R3 90.00 APPROVE", "10 R1 100.00 APPROVE"]
```

**Case 2**

```
Input:    requests = ["5,R1,5.60,4242424242424242,bobs_burgers", "10,R2,500.00,4242111111111111,a_corp"]
Expected: ["5 R1 5.60 APPROVE", "10 R2 500.00 APPROVE"]
```

**Case 3**

```
Input:    requests = ["1,A1,1.00,1111111111111111,merchant_a", "5,A2,5.00,2222222222222222,merchant_b", "20,A3,20.00,3333333333333333,merchant_c"]
Expected: ["1 A1 1.00 APPROVE", "5 A2 5.00 APPROVE", "20 A3 20.00 APPROVE"]
```

**Case 4**

```
Input:    requests = ["100,B1,10.00,1111111111111111,shop_x", "9,B2,90.00,2222222222222222,shop_y", "20,B3,20.00,3333333333333333,shop_z", "1,B4,1.00,4444444444444444,shop_w", "200,B5,200.00,5555555555555555,shop_v"]
Expected: ["1 B4 1.00 APPROVE", "9 B2 90.00 APPROVE", "20 B3 20.00 APPROVE", "100 B1 10.00 APPROVE", "200 B5 200.00 APPROVE"]
```

**Case 5**

```
Input:    requests = ["15,C2,100.10,2222222222222222,shop_b", "5,C1,500.00,1111111111111111,shop_a", "25,C3,0.30,3333333333333333,shop_c"]
Expected: ["5 C1 500.00 APPROVE", "15 C2 100.10 APPROVE", "25 C3 0.30 APPROVE"]
```

**Case 6**

```
Input:    requests = ["42,Z1,999.99,9999999999999999,only_shop"]
Expected: ["42 Z1 999.99 APPROVE"]
```
