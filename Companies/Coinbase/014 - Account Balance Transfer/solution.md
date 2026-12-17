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

## 推荐算法

**按交易顺序更新余额表，查询时按户名排序**

转账比例作用于转出方当时的余额。若上一笔刚收到钱，这笔也要按新余额计算。先算出本次金额，再把同一金额从一方扣掉并加到另一方，最后才按名字决定输出顺序。

设账户数为 n、交易数为 m，户名和数字长度视为常数。初始化及转账平均时间 O(n + m)，一次查询时间 O(n log(n + 1))，空间 O(n)。

## 伪代码

```text
读入每个账户的初始金额，建立「户名 → 当前余额」的表
依次处理每笔转账
    去掉百分号，把数值除以 100 得到比例
    本次金额 ← 转出方当前余额 × 比例
    转出方扣除本次金额，再给转入方加上本次金额
查询时取出所有户名，按字典序升序排序
照这个顺序取余额，只返回金额列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class TransactionSystem {
    private Map<String, Double> balances;

    public TransactionSystem(List<List<String>> transactions, List<List<String>> accounts) {
        balances = new HashMap<>();
        for (List<String> account : accounts) {
            String name = account.get(0);
            double balance = Double.parseDouble(account.get(1));
            balances.put(name, balance);
        }

        // Process each transaction
        for (List<String> txn : transactions) {
            String from = txn.get(0);
            String to = txn.get(1);
            String percentStr = txn.get(2);

            double percentage = Double.parseDouble(percentStr.replace("%", "")) / 100;
            double transferAmount = balances.get(from) * percentage;

            balances.put(from, balances.get(from) - transferAmount);
            balances.put(to, balances.get(to) + transferAmount);
        }
    }

    public List<Double> getBalances() {
        List<String> sortedKeys = new ArrayList<>(balances.keySet());
        Collections.sort(sortedKeys);

        List<Double> res = new ArrayList<>();
        for (String key : sortedKeys) {
            res.add(balances.get(key));
        }
        return res;
    }
}
```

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
