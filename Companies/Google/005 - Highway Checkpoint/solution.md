# Highway Checkpoint

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, STRING |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/677f36a9edc5bbd98ac0ea59/practice?questionId=677f3733edc5bbd98ac0ea5a |

## Problem

A highway has multiple toll checkpoints. As vehicles pass each checkpoint, their license plates and the names of the checkpoints are recorded. The toll fee for traveling between two checkpoints is calculated by taking the absolute difference between their positions and multiplying it by 10 (excluding any characters). For example, the toll fee for a vehicle passing through checkpoints "A1" and "A5" is calculated as `|1 - 5| * 10 = 40`.

At the end of the day, determine the total bill for each vehicle. For each vehicle, the total fee is the sum of the fee for every consecutive checkpoint transition in that chronological order. Note that vehicles may move in either direction and may revisit the same checkpoints multiple times.

 Assume all test cases are valid and that every vehicle passes through at least two checkpoints. You should return a list of entries formatted as `["License: <license>, Fee: <total_fee>"]` in any order.

**Constraints:**
- Each log entry is formatted as `["license", "letter + position", "timestamp"]`.
- The checkpoint name contains alphanumeric characters, and its numeric part represents the checkpoint's position.

**Example 1:**
> **Input:** logs = ["CAR123,A1,1000", "CAR123,A5,2000"]
**Output:** ["License: CAR123, Fee: 40"]
**Explanation:** The car traveled from checkpoint A1 (position 1) to A5 (position 5). Fee = |5 - 1| * 10 = 40.

**Example 2:**
> **Input:** logs = ["CAR111,C2,1100", "CAR111,C4,1300", "CAR222,C1,1000", "CAR222,C3,1500", "CAR222,C7,2000"]
**Output:** ["License: CAR111, Fee: 20", "License: CAR222, Fee: 60"]
**Explanation:**
For CAR111: Fee = |4 - 2| * 10 = 20.
For CAR222: Fee = |3 - 1| * 10 + |7 - 3| * 10 = 20 + 40 = 60.

**Example 3:**
> **Input:** logs = ["CAR999,D10,3000", "CAR999,D1,1000", "CAR999,D5,2000"]
**Output:** ["License: CAR999, Fee: 90"]
**Explanation:** After sorting logs by timestamp: CAR999 travels from D1 (1) → D5 (5) → D10 (10).
Fee = |5 - 1| * 10 + |10 - 5| * 10 = 40 + 50 = 90.

## 推荐算法

**按车牌分组，按时间累加相邻站之间的路程**

往返同一段路也要收费，首尾位置相同不代表费用为零。先还原每辆车的行程，再对相邻位置之差逐段取绝对值。站名按字母前缀加数字后缀解析，路程和费用用大整数累计，避免乘十时溢出。

有 n 条记录，第 i 辆车有 nᵢ 条。按字段和数值位数有界计，平均时间 O(n + Σ nᵢ log nᵢ)，空间 O(n)。

## 伪代码

```text
把每条记录拆成车牌、站名和时间戳，去掉字段两侧的空格
按车牌收集记录，对每辆车分别结算
    按时间戳升序排好行程，同一时刻保留输入顺序
    从首站的数字后缀读出上次位置，路程置零
    每到下一站，把两位置之差的绝对值计入路程，再更新上次位置
    将路程乘以 10，按「License: 车牌, Fee: 费用」生成一条账单
返回所有账单，不要求车牌顺序
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class LogEntry {
    final String license;
    final String checkpoint;
    final long timestamp;

    public LogEntry(String license, String checkpoint, long timestamp) {
        this.license = license;
        this.checkpoint = checkpoint;
        this.timestamp = timestamp;
    }

    BigInteger position() {
        int i = 0;
        while (!Character.isDigit(checkpoint.charAt(i))) i++;
        return new BigInteger(checkpoint.substring(i));
    }
}

class Solution {
    public List<String> calculateFees(List<String> logEntries) {
        Map<String, List<LogEntry>> byCar = new HashMap<>();
        for (String line : logEntries) {
            String[] parts = line.split(",");
            LogEntry entry = new LogEntry(parts[0].trim(), parts[1].trim(),
                    Long.parseLong(parts[2].trim()));
            byCar.computeIfAbsent(entry.license, key -> new ArrayList<>()).add(entry);
        }

        List<String> bills = new ArrayList<>();
        for (var car : byCar.entrySet()) {
            List<LogEntry> route = car.getValue();
            route.sort(Comparator.comparingLong(e -> e.timestamp));
            BigInteger previous = route.get(0).position();
            BigInteger distance = BigInteger.ZERO;
            for (int i = 1; i < route.size(); i++) {
                BigInteger current = route.get(i).position();
                distance = distance.add(current.subtract(previous).abs());
                previous = current;
            }
            bills.add("License: " + car.getKey() + ", Fee: " + distance.multiply(BigInteger.TEN));
        }
        return bills;
    }
}
```

## Signature

```java
public List<String> calculateFees(List<String> logEntries)
```

## Test cases

**Case 1**

```
Input:    logEntries = ["CAR123,A1,1000", "CAR123,A5,2000"]
Expected: ["License: CAR123, Fee: 40"]
```

**Case 2**

```
Input:    logEntries = ["CAR111,C2,1100", "CAR111,C4,1300", "CAR222,C1,1000", "CAR222,C3,1500", "CAR222,C7,2000"]
Expected: ["License: CAR111, Fee: 20", "License: CAR222, Fee: 60"]
```

**Case 3**

```
Input:    logEntries = ["CAR999,D10,3000", "CAR999,D1,1000", "CAR999,D5,2000"]
Expected: ["License: CAR999, Fee: 90"]
```

**Case 4**

```
Input:    logEntries = ["CAR001, Ckpt10, 1000", "CAR002, Ckpt20, 1005", "CAR001, Ckpt15, 1010", "CAR002, Ckpt25, 1020", "CAR001, Ckpt30, 1030", "CAR003, Ckpt5, 1040", "CAR003, Ckpt15, 1050"]
Expected: ["License: CAR001, Fee: 200", "License: CAR002, Fee: 50", "License: CAR003, Fee: 100"]
```

**Case 5**

```
Input:    logEntries = ["BUS789, Ckpt50, 3000", "BUS789, Ckpt60, 3010", "BUS789, Ckpt50, 3020", "BUS789, Ckpt60, 3030", "TRUCK321, Ckpt100, 3040", "TRUCK321, Ckpt150, 3050"]
Expected: ["License: BUS789, Fee: 300", "License: TRUCK321, Fee: 500"]
```
