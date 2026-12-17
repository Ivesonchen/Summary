# Implement Dataset Join Operation

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/6a1a0cb8c81f779dc6a2376a/practice?questionId=6a1a0cc4c81f779dc6a2376b |

## Problem

In data pipelines, it is common to combine two tabular datasets by matching rows on a shared field. This operation is known as a join.

You are given two CSV-formatted datasets: `customerFile` and `processorFile`. Each is a list of strings where the first element is the header row (comma-separated column names) and each subsequent element is a data row. Both datasets contain a column named `fieldName`. Each row contains at least one column, and no value contains commas or quotes.

Implement `joinDataSet` to perform an **inner join** of the two datasets on `fieldName`. For each row in `customerFile`, find the matching row in `processorFile` where the `fieldName` value is equal. **Only rows that have a match in both datasets** are included in the output. Each output row contains all `customerFile` column values followed by all `processorFile` column values, comma-separated.

The output row order follows the **original order** of `customerFile`. Each `processorFile` data row has a **unique** `fieldName` value, so each customer row matches at most one processor row. The returned list has the merged header as its first element (all `customerFile` column names followed by all `processorFile` column names), and each subsequent element is a merged data row for a matched pair.

**Constraints:**
- `$$2$$` ≤ `customerFile.size()`, `processorFile.size()` ≤ `$$10^4$$`

**Example 1:**
> **Input:** fieldName = "customerId",
customerFile = ["customerId,name,city", "1,Alice,Seattle", "2,Bob,Austin", "3,Carol,Miami"],
processorFile = ["customerId,plan,cost", "2,premium,200", "1,basic,50"]
> **Output:** ["customerId,name,city,customerId,plan,cost", "1,Alice,Seattle,1,basic,50", "2,Bob,Austin,2,premium,200"]
> **Explanation:** The merged header combines all columns from both files.
> - Alice (customerId=1) matches a processor row and is included.
> - Bob (customerId=2) matches a processor row and is included.
> - Carol (customerId=3) has no match in processorFile and is excluded (inner join).
>
> Output follows `customerFile` order: Alice appears before Bob, regardless of the order rows appear in `processorFile`.
>

**Example 2:**
> **Input:** fieldName = "customerId",
customerFile = ["customerId,name", "10,Dan", "20,Eve", "30,Frank", "40,Grace", "50,Hank"],
processorFile = ["customerId,tier", "40,gold", "10,silver", "30,bronze"]
> **Output:** ["customerId,name,customerId,tier", "10,Dan,10,silver", "30,Frank,30,bronze", "40,Grace,40,gold"]

**Example 3:**
> **Input:** fieldName = "userId",
customerFile = ["name,email,userId", "Alice,alice@x.com,u1", "Bob,bob@x.com,u2", "Carol,carol@x.com,u3"],
processorFile = ["txnId,amount,userId", "t99,500,u2", "t01,150,u1"]
> **Output:** ["name,email,userId,txnId,amount,userId", "Alice,alice@x.com,u1,t01,150,u1", "Bob,bob@x.com,u2,t99,500,u2"]

## 推荐算法

**为处理方建哈希索引，按客户行顺序做内连接**

两张表的连接列位置可以不同。处理方的键唯一，索引只需存一整行。扫描客户表时直接查对应行，既保持客户次序和重复记录，也能原样保留两份键列及空字段。

输入和输出字符数分别为 L、R。按哈希查找均摊计，时间 O(L + R)，含索引、拆列和结果的空间上界 O(L + R)。

## 伪代码

```text
分别在两个表头里找到 fieldName 的列号，切列时保留尾部空字段
逐行读取处理方数据，建立「该列的值 → 原始整行」索引
将客户表头、逗号和处理方表头拼成结果首行
从上到下读取客户数据行
    用客户表自己的列号取键，查处理方索引
    若命中，按「客户原行,处理方原行」追加，否则跳过
返回所有合并行，无匹配时只返回表头
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> joinDataSet(String fieldName, List<String> customerFile, List<String> processorFile) {
        String[] customerHeaders = customerFile.get(0).split(",", -1);
        String[] processorHeaders = processorFile.get(0).split(",", -1);

        int customerKeyIndex = -1;
        for (int i = 0; i < customerHeaders.length; i++) {
            if (customerHeaders[i].equals(fieldName)) {
                customerKeyIndex = i;
                break;
            }
        }

        int processorKeyIndex = -1;
        for (int i = 0; i < processorHeaders.length; i++) {
            if (processorHeaders[i].equals(fieldName)) {
                processorKeyIndex = i;
                break;
            }
        }

        Map<String, String> processorMap = new HashMap<>();
        for (int i = 1; i < processorFile.size(); i++) {
            String row = processorFile.get(i);
            String[] cols = row.split(",", -1);
            String keyValue = cols[processorKeyIndex];
            processorMap.put(keyValue, row);
        }

        List<String> result = new ArrayList<>();
        result.add(customerFile.get(0) + "," + processorFile.get(0));

        // Iterate customer rows in order, include only rows with a processor match
        for (int i = 1; i < customerFile.size(); i++) {
            String customerRow = customerFile.get(i);
            String[] customerCols = customerRow.split(",", -1);
            String keyValue = customerCols[customerKeyIndex];

            String processorRow = processorMap.get(keyValue);
            if (processorRow != null) {
                result.add(customerRow + "," + processorRow);
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<String> joinDataSet(String fieldName, List<String> customerFile, List<String> processorFile)
```

## Test cases

**Case 1**

```
Input:    fieldName = "customerId"
Input:    customerFile = ["customerId,name,city", "1,Alice,Seattle", "2,Bob,Austin", "3,Carol,Miami"]
Input:    processorFile = ["customerId,plan,cost", "2,premium,200", "1,basic,50"]
Expected: ["customerId,name,city,customerId,plan,cost", "1,Alice,Seattle,1,basic,50", "2,Bob,Austin,2,premium,200"]
```

**Case 2**

```
Input:    fieldName = "customerId"
Input:    customerFile = ["customerId,name", "10,Dan", "20,Eve", "30,Frank", "40,Grace", "50,Hank"]
Input:    processorFile = ["customerId,tier", "40,gold", "10,silver", "30,bronze"]
Expected: ["customerId,name,customerId,tier", "10,Dan,10,silver", "30,Frank,30,bronze", "40,Grace,40,gold"]
```

**Case 3**

```
Input:    fieldName = "userId"
Input:    customerFile = ["name,email,userId", "Alice,alice@x.com,u1", "Bob,bob@x.com,u2", "Carol,carol@x.com,u3"]
Input:    processorFile = ["txnId,amount,userId", "t99,500,u2", "t01,150,u1"]
Expected: ["name,email,userId,txnId,amount,userId", "Alice,alice@x.com,u1,t01,150,u1", "Bob,bob@x.com,u2,t99,500,u2"]
```

**Case 4**

```
Input:    fieldName = "id"
Input:    customerFile = ["id,val", "A,hello"]
Input:    processorFile = ["id,score", "A,99"]
Expected: ["id,val,id,score", "A,hello,A,99"]
```

**Case 5**

```
Input:    fieldName = "key"
Input:    customerFile = ["a,b,c,d,key", "a1,b1,c1,d1,K1", "a2,b2,c2,d2,K2", "a3,b3,c3,d3,K3", "a4,b4,c4,d4,K4"]
Input:    processorFile = ["x,y,z,key", "x2,y2,z2,K2", "x4,y4,z4,K4", "x1,y1,z1,K1"]
Expected: ["a,b,c,d,key,x,y,z,key", "a1,b1,c1,d1,K1,x1,y1,z1,K1", "a2,b2,c2,d2,K2,x2,y2,z2,K2", "a4,b4,c4,d4,K4,x4,y4,z4,K4"]
```

**Case 6**

```
Input:    fieldName = "customerId"
Input:    customerFile = ["customerId,name", "1,Alice", "1,AliceDup", "2,Bob"]
Input:    processorFile = ["customerId,plan", "1,basic", "2,premium"]
Expected: ["customerId,name,customerId,plan", "1,Alice,1,basic", "1,AliceDup,1,basic", "2,Bob,2,premium"]
```

**Case 7**

```
Input:    fieldName = "id"
Input:    customerFile = ["id,name", "Z1,Zara"]
Input:    processorFile = ["id,plan", "Z2,elite"]
Expected: ["id,name,id,plan"]
```
