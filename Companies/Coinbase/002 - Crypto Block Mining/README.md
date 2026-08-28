# Crypto Block Mining

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | HARD |
| Topics | GREEDY, DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/69a8a9f34b133b6a8f3a5ef1/practice?questionId=69a8a9fe4b133b6a8f3a5ef3 |

## Problem

You are building a transaction selection system for a cryptocurrency miner. The miner selects transactions from a pending pool known as the **mempool** and packs them into a candidate block.

Each block has a fixed capacity `blockSize`. Since the miner collects the fee from every included transaction, the objective is to **maximize** the total fees while ensuring the block's size limit is not exceeded.

You are given three parallel arrays `transactionIds`, `fees`, and `sizes`, each of length `N`. Implement the `mineBlock` function to return the IDs of the transactions chosen for the block.

Transactions are prioritized based on their **fee-to-size ratio**. For the `$$i^{\text{th}}$$` transaction, the ratio is computed as `fees[i] / sizes[i]`. A higher ratio indicates a higher priority for inclusion.

If two transactions have the **same ratio**, apply the following tie-breaking rules in order:

1. Prefer the transaction with the **higher fee**.
2. If still tied, prefer the transaction with the **smaller size**.
3. If a tie remains, prefer the transaction with the **lexicographically smaller ID**.

Return the selected transaction IDs in any order.

**Constraints:**
- 1 ≤ `N` ≤ 10<sup>5</sup>
- 1 ≤ `sizes[i]` ≤ `blockSize` ≤ 10<sup>9</sup>
- 0 ≤ `fees[i]` ≤ 10<sup>6</sup>

**Example 1:**
> **Input:** transactionIds = ["tx1", "tx2", "tx3", "tx4"], fees = [50, 60, 30, 40], sizes = [50, 30, 20, 40], blockSize = 100
> **Output:** ["tx2", "tx3", "tx1"]
> **Explanation:** "tx2" has fee-to-size ratio 2.0, "tx3" has 1.5, and both "tx1" and "tx4" have 1.0. Selecting "tx2" (size 30), "tx3" (size 20), and "tx1" (size 50) fills exactly 100 units and collects total fees of 140. Since "tx1" and "tx4" share the same ratio, "tx1" is preferred because it has a higher fee.

**Example 2:**
> **Input:** transactionIds = ["tx1", "tx2"], fees = [10, 6], sizes = [5, 2], blockSize = 7
> **Output:** ["tx2", "tx1"]

**Example 3:**
> **Input:** transactionIds = ["tx1", "tx2", "tx3"], fees = [100, 40, 40], sizes = [100, 50, 50], blockSize = 100
> **Output:** ["tx1"]

## Signature

```java
public List<String> mineBlock(String[] transactionIds, int[] fees, int[] sizes, int blockSize)
```

## Test cases

**Case 1**

```
Input:    transactionIds = ["tx1", "tx2", "tx3", "tx4"]
Input:    fees = [50, 60, 30, 40]
Input:    sizes = [50, 30, 20, 40]
Input:    blockSize = 100
Expected: ["tx2", "tx3", "tx1"]
```

**Case 2**

```
Input:    transactionIds = ["tx1", "tx2"]
Input:    fees = [10, 6]
Input:    sizes = [5, 2]
Input:    blockSize = 7
Expected: ["tx2", "tx1"]
```

**Case 3**

```
Input:    transactionIds = ["tx1", "tx2", "tx3"]
Input:    fees = [100, 40, 40]
Input:    sizes = [100, 50, 50]
Input:    blockSize = 100
Expected: ["tx1"]
```

**Case 4**

```
Input:    transactionIds = ["txA", "txB", "txC"]
Input:    fees = [20, 20, 20]
Input:    sizes = [10, 10, 10]
Input:    blockSize = 25
Expected: ["txA", "txB"]
```

**Case 5**

```
Input:    transactionIds = ["tx1", "tx2", "tx3"]
Input:    fees = [50, 30, 20]
Input:    sizes = [50, 30, 20]
Input:    blockSize = 100
Expected: ["tx1", "tx2", "tx3"]
```

**Case 6**

```
Input:    transactionIds = ["tx1", "tx2", "tx3"]
Input:    fees = [0, 0, 10]
Input:    sizes = [10, 10, 5]
Input:    blockSize = 20
Expected: ["tx3", "tx1"]
```

**Case 7**

```
Input:    transactionIds = ["tx1", "tx2", "tx3", "tx4", "tx5", "tx6", "tx7", "tx8"]
Input:    fees = [100, 80, 60, 40, 30, 20, 10, 50]
Input:    sizes = [20, 40, 60, 80, 15, 10, 20, 25]
Input:    blockSize = 100
Expected: ["tx1", "tx2", "tx8", "tx5"]
```
