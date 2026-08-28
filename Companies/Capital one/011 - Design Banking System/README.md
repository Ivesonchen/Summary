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
