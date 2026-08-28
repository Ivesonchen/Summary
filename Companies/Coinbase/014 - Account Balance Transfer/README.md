# Account Balance Transfer

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/6793090c6828628f54397d9a/practice?questionId=67957d70010c9ed2f849b1f9 |

## Problem

Given a list of transactions, where each transaction moves a certain percentage of one account’s current balance (the `"from"` account) to another (the `"to"` account). A separate list of accounts contains each account’s name and its initial balance. 

Implement the `TransactionSystem` class:

- `transactionSystem(List<List<String>> transactions, List<List<String>> accounts)` Initializes the transaction system with a list of transactions and the initial account balances, then processes all transfers.
- `List<Double> getBalances()` Returns the final balance for each account, sorted alphabetically by account name.

**Constraints:**
- Each transaction percentage is between 0% and 100%.
- Account names are unique strings.
- Balances are non-negative.

**Example:**
> **Input:**
> ["TransactionSystem", "getBalances"]
> [[["Mary", "John", "10%"], ["John", "Smith", "15%"], ["Smith", "Mary", "20%"]], [["Mary", "100.0"], ["John", "50.0"], ["Smith", "20.0"]]], []]
> **Output:** 
>[null, [51.0, 95.8, 23.2]]
> **Explanation:** 
> - `TransactionSystem system = new TransactionSystem(transactions, accounts);`
> - `system.getBalances();` // Return  [51.0, 95.8, 23.2], which is the final balances for accounts John, Mary, Smith (sorted alphabetically) after all transfers.
>
> The transactions are: 
> 1. Mary transfers 10 % balance ($10.0) to John; (Balances =>  John:$60.0; Mary:$90.0; Smith:$20.0)
> 2. John transfers 15 %  balance ($9.0) to Smith; (Balances =>  John:$51.0; Mary:$90.0; Smith:$29.0)
> 3. Smith transfers 20 % balance ($5.8) to Mary; (Balances =>  John:$51.0; Mary:$95.8; Smith:$23.2)

## Signature

```java
public List<Double> getBalances()
```

## Test cases

**Case 1**

```
# TransactionSystem
Input:    arg0 = [["Mary", "John", "10%"], ["John", "Smith", "15%"], ["Smith", "Mary", "20%"]]
Input:    arg1 = [["Mary", "100.0"], ["John", "50.0"], ["Smith", "20.0"]]
Expected: null
# getBalances
Expected: [51, 95.8, 23.2]
```

**Case 2**

```
# TransactionSystem
Input:    arg0 = [["A", "B", "40%"], ["B", "C", "25%"], ["B", "C", "50%"], ["A", "D", "10%"]]
Input:    arg1 = [["A", "500.0"], ["B", "300.0"], ["C", "200.0"], ["D", "100.0"]]
Expected: null
# getBalances
Expected: [270, 187.5, 512.5, 130]
```

**Case 3**

```
# TransactionSystem
Input:    arg0 = [["E", "H", "10%"], ["H", "F", "25%"], ["E", "G", "100%"]]
Input:    arg1 = [["F", "1000.0"], ["E", "750.0"], ["H", "500.0"], ["G", "250.0"]]
Expected: null
# getBalances
Expected: [0, 1143.75, 925, 431.25]
```
