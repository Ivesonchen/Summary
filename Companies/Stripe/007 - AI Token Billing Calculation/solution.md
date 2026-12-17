# AI Token Billing Calculation

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/6a1a06b0c81f779dc6a23733/practice?questionId=6a1a06bfc81f779dc6a23737 |

## Problem

You are building a billing component for a chat-based AI platform that charges users based on token usage. Each chat session produces one record containing `user_id`, `input_tokens`, `output_tokens`, and `plan`.

Given `sessions`, a list of chat session records for a single month, calculate each user's total monthly spend. A user may appear multiple times in `sessions`, where each record represents one chat session during the month. Each session record is a comma-separated string with exactly 4 fields: `"<user_id>,<input_tokens>,<output_tokens>,<plan>"`

In this problem, all sessions use the pay-as-you-go plan `"payg"`. Input tokens are billed at `$0.03` per `100` tokens, and output tokens are billed at `$0.04` per `100` tokens. Billing is calculated **per session** in full blocks of 100 tokens. Any partial block is **not** charged:

- `0 - 99` tokens → `0` blocks billed
- `100 - 199` tokens → `1` block billed
- `200 - 299` tokens → `2` blocks billed

Return each user's total monthly spend as a formatted string: `"<userId>: <total_spend>"`. The result should be sorted **alphabetically** by `user_id`. Every user appearing in `sessions` must appear in the output, even if their total spend is `$0.00`. Each user's total spend is the sum of all per-session charges across the month, formatted with **exactly 2 decimal places**.

**Constraints:**
- 1 ≤ `sessions.length` ≤ `$$10^4$$`
- 1 ≤ `user_id.length` ≤ 50; `user_id` consists of alphanumeric characters only
- 0 ≤ `input_tokens`, `output_tokens` ≤ `$$10^6$$` per session

**Example 1:**
> **Input:** sessions = ["alice,250,300,payg", "bob,50,80,payg", "alice,199,201,payg"]
> **Output:** ["alice: $0.29", "bob: $0.00"]
> **Explanation:** The per-session charges are calculated as follows:
> - **alice** has 2 sessions.
>   - Session 1: Input = 250 → 2 blocks → $0.06. Output = 300 → 3 blocks → $0.12. Total = $0.18.
>   - Session 2: Input = 199 → 1 block → $0.03. Output = 201 → 2 blocks → $0.08. Total = $0.11.
>   - Combined total = $0.18 + $0.11 = $0.29.
> - **bob** has 1 session: Input = 50 → 0 blocks, Output = 80 → 0 blocks, so the total is $0.00.

**Example 2:**
> **Input:** sessions = ["userA,100,120,payg", "userB,150,100,payg", "userB,100,130,payg"]
> **Output:** ["userA: $0.07", "userB: $0.14"]

**Example 3:**
> **Input:** sessions = ["user1,300,400,payg", "user1,300,400,payg", "user1,300,400,payg", "user1,300,400,payg", "user1,300,400,payg"]
> **Output:** ["user1: $1.25"]

## 推荐算法

**按会话分别取整计费，再用有序表按用户累加美分**

每次会话的输入和输出各自舍弃不足一百的余量。先汇总词元会把不同会话的零头凑成收费块。先算整数美分，再按用户合计，既不会积累小数误差，也能保留零消费用户。

会话数 n，用户数 u，编号长度有界。时间 O(n log(u + 1) + u)，空间 O(u)。

## 伪代码

```text
准备按用户编号字典序排列的月费表
逐条拆出用户编号、输入量和输出量，所有记录均用 payg
    输入量整除 100 得输入块数，输出量单独整除 100 得输出块数
    本次美分数为 3 × 输入块数 + 4 × 输出块数
    累加到该用户的长整数余额，即使是 0 也建条目
顺序取出每位用户的美分数，除以 100 转成美元
以「用户编号: $金额」保留两位小数，返回列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> calculateMonthlyBilling(List<String> sessions) {
        Map<String, Long> charges = new TreeMap<>();

        for (String session : sessions) {
            String[] parts = session.split(",");
            String userId = parts[0];
            int inputTokens = Integer.parseInt(parts[1]);
            int outputTokens = Integer.parseInt(parts[2]);

            long cost = (inputTokens / 100) * 3L + (outputTokens / 100) * 4L;
            charges.put(userId, charges.getOrDefault(userId, 0L) + cost);
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Long> entry : charges.entrySet()) {
            result.add(String.format("%s: $%.2f", entry.getKey(), entry.getValue() / 100.0));
        }

        return result;
    }
}
```

## Signature

```java
public List<String> calculateMonthlyBilling(List<String> sessions)
```

## Test cases

**Case 1**

```
Input:    sessions = ["alice,250,300,payg", "bob,50,80,payg", "alice,199,201,payg"]
Expected: ["alice: $0.29", "bob: $0.00"]
```

**Case 2**

```
Input:    sessions = ["userA,100,120,payg", "userB,150,100,payg", "userB,100,130,payg"]
Expected: ["userA: $0.07", "userB: $0.14"]
```

**Case 3**

```
Input:    sessions = ["user1,300,400,payg", "user1,300,400,payg", "user1,300,400,payg", "user1,300,400,payg", "user1,300,400,payg"]
Expected: ["user1: $1.25"]
```

**Case 4**

```
Input:    sessions = ["charlie,100,0,payg", "alice,0,100,payg", "bob,100,100,payg", "bob,99,99,payg"]
Expected: ["alice: $0.04", "bob: $0.07", "charlie: $0.03"]
```

**Case 5**

```
Input:    sessions = ["user1,500,1000,payg"]
Expected: ["user1: $0.55"]
```

**Case 6**

```
Input:    sessions = ["userA,0,0,payg", "userB,99,99,payg"]
Expected: ["userA: $0.00", "userB: $0.00"]
```
