# Design Banking System

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | OA, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/687c23f9aa2b26b0b64b39d4/practice?questionId=687c3a5eaa2b26b0b64b39e5 |

## Problem

Design a simple banking system that supports creating customer accounts, depositing money, and transferring funds between accounts. Each operation is timestamped with increasing integer times to simulate a real-time system.

Implement the `BankingSystem` class:

- `BankingSystem()` Initializes the banking system with no accounts.

- `boolean createAccount(int timestamp, String accountId)` Creates a new account identified by `accountId` with a zero balance.
  - Returns `true` if the account is created successfully.
  - Returns `false` if an account with the same `accountId` already exists.

- `int deposit(int timestamp, String accountId, int amount)` Adds `amount` to the balance of the existing account `accountId`.
  - Returns the new balance if the account exists.
  - Returns `-1` if `accountId` does not exist.

- `int transfer(int timestamp, String sourceAccountId, String targetAccountId, int amount)` Transfers `amount` from `sourceAccountId` to `targetAccountId`.
  - Returns the new balance of `sourceAccountId` if the transfer succeeds.
  - Returns `-1` if either account does not exist, the IDs are the same, or `sourceAccountId` has insufficient funds.

 **Example**
> **Input:**
> ["BankingSystem", "createAccount", "createAccount", "createAccount", "deposit", "deposit", "transfer", "transfer"]
>
> [[], [1, "account1"], [2, "account1"], [3, "account2"], [4, "non-existing", 2700], [5, "account1", 2700], [6, "account1", "account2", 2701], [7, "account1", "account2", 200]]
>
> **Output:**
> [null, true, false, true, -1, 2700, -1, 2500]
>
> **Explanation:**
>
> * `BankingSystem bs = new BankingSystem();`
> * `bs.createAccount(1, "account1");` // Returns true.
> * `bs.createAccount(2, "account1");` // Returns false. Account "account1" already exists.
> * `bs.createAccount(3, "account2");` // Returns true.
> * `bs.deposit(4, "non-existing", 2700);` // Returns -1. The account does not exist.
> * `bs.deposit(5, "account1", 2700);` // Returns 2700.
> * `bs.transfer(6, "account1", "account2", 2701);` // Returns -1. Insufficient funds in "account1".
> * `bs.transfer(7, "account1", "account2", 200);` // Returns 2500. It's the new balance of "account1" after transferring $200.

## 推荐算法

**哈希表维护余额，转账先验证再同时记账**

操作已按时间排序，题目不查历史余额，每个账户只需一个当前余额。转账前把所有失败条件查完，再做等额扣款和入账，这样失败不会只改动其中一方。这里假定金额非负且余额能用 int 表示。

账户数 n，按固定长度编号计。开户、存款和转账平均时间均为 O(1)，空间 O(n)。

## 伪代码

```text
开户时，若编号已存在就返回假，否则登记零余额并返回真
存款时，账户不存在就返回 −1，否则加上存款并返回新余额
转账时，任一账户不存在或两个编号相同，返回 −1
    若转出方余额小于转账额，同样返回 −1
    从转出方减去金额，给转入方增加相同金额
    返回转出方的剩余余额
```

## Solution

```java
import java.util.*;
import java.math.*;

class BankingSystem {
    private Map<String, Integer> accounts; // Map to store account balances

    public BankingSystem() {
        this.accounts = new HashMap<>();
    }

    public boolean createAccount(int timestamp, String accountId) {
        if (accounts.containsKey(accountId)) {
            return false;
        }

        accounts.put(accountId, 0);
        return true;
    }

    public int deposit(int timestamp, String accountId, int amount) {
        if (!accounts.containsKey(accountId)) {
            return -1;
        }

        int newBalance = accounts.get(accountId) + amount;
        accounts.put(accountId, newBalance);
        return newBalance;
    }

    public int transfer(int timestamp, String sourceAccountId, String targetAccountId, int amount) {
        // Check if both accounts exist and are not the same
        if (!accounts.containsKey(sourceAccountId) || !accounts.containsKey(targetAccountId)
                || sourceAccountId.equals(targetAccountId)) {
            return -1;
        }

        // Check if the source account has enough balance
        int sourceBalance = accounts.get(sourceAccountId);
        if (sourceBalance < amount) {
            return -1;
        }

        accounts.put(sourceAccountId, sourceBalance - amount);
        accounts.put(targetAccountId, accounts.get(targetAccountId) + amount);
        return accounts.get(sourceAccountId);
    }
}
```

## Signature

```java
public boolean createAccount(int timestamp, String accountId)
public int deposit(int timestamp, String accountId, int amount)
public int transfer(int timestamp, String sourceAccountId, String targetAccountId, int amount)
```

## Test cases

**Case 1**

```
# BankingSystem
Expected: null
# createAccount
Input:    timestamp = 1
Input:    accountId = "account1"
Expected: true
# createAccount
Input:    timestamp = 2
Input:    accountId = "account1"
Expected: false
# createAccount
Input:    timestamp = 3
Input:    accountId = "account2"
Expected: true
# deposit
Input:    timestamp = 4
Input:    accountId = "non-existing"
Input:    amount = 2700
Expected: -1
# deposit
Input:    timestamp = 5
Input:    accountId = "account1"
Input:    amount = 2700
Expected: 2700
# transfer
Input:    timestamp = 6
Input:    sourceAccountId = "account1"
Input:    targetAccountId = "account2"
Input:    amount = 2701
Expected: -1
# transfer
Input:    timestamp = 7
Input:    sourceAccountId = "account1"
Input:    targetAccountId = "account2"
Input:    amount = 200
Expected: 2500
```

**Case 2**

```
# BankingSystem
Expected: null
# createAccount
Input:    timestamp = 1
Input:    accountId = "acc1"
Expected: true
# createAccount
Input:    timestamp = 2
Input:    accountId = "acc2"
Expected: true
# createAccount
Input:    timestamp = 3
Input:    accountId = "acc3"
Expected: true
# deposit
Input:    timestamp = 4
Input:    accountId = "acc1"
Input:    amount = 1000
Expected: 1000
# deposit
Input:    timestamp = 5
Input:    accountId = "acc2"
Input:    amount = 500
Expected: 500
# deposit
Input:    timestamp = 6
Input:    accountId = "acc3"
Input:    amount = 0
Expected: 0
# transfer
Input:    timestamp = 7
Input:    sourceAccountId = "acc1"
Input:    targetAccountId = "acc1"
Input:    amount = 100
Expected: -1
# transfer
Input:    timestamp = 8
Input:    sourceAccountId = "acc1"
Input:    targetAccountId = "acc2"
Input:    amount = 300
Expected: 700
# transfer
Input:    timestamp = 9
Input:    sourceAccountId = "acc2"
Input:    targetAccountId = "acc3"
Input:    amount = 800
Expected: 0
# transfer
Input:    timestamp = 10
Input:    sourceAccountId = "acc1"
Input:    targetAccountId = "acc3"
Input:    amount = 700
Expected: 0
```

**Case 3**

```
# BankingSystem
Expected: null
# createAccount
Input:    timestamp = 1
Input:    accountId = ""
Expected: true
# createAccount
Input:    timestamp = 2
Input:    accountId = ""
Expected: false
# createAccount
Input:    timestamp = 3
Input:    accountId = "user@123"
Expected: true
# createAccount
Input:    timestamp = 4
Input:    accountId = "user-account_1"
Expected: true
# deposit
Input:    timestamp = 5
Input:    accountId = ""
Input:    amount = 1000000
Expected: 1000000
# deposit
Input:    timestamp = 6
Input:    accountId = "user@123"
Input:    amount = 2500
Expected: 2500
# transfer
Input:    timestamp = 7
Input:    sourceAccountId = ""
Input:    targetAccountId = "nonexistent"
Input:    amount = 500
Expected: -1
# transfer
Input:    timestamp = 8
Input:    sourceAccountId = "nonexistent"
Input:    targetAccountId = "user@123"
Input:    amount = 100
Expected: -1
# transfer
Input:    timestamp = 9
Input:    sourceAccountId = ""
Input:    targetAccountId = "user@123"
Input:    amount = 250000
Expected: 750000
# transfer
Input:    timestamp = 10
Input:    sourceAccountId = ""
Input:    targetAccountId = "user-account_1"
Input:    amount = 750000
Expected: 0
# deposit
Input:    timestamp = 11
Input:    accountId = ""
Input:    amount = 50
Expected: 50
```
