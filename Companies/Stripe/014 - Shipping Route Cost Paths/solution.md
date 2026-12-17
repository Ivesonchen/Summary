# Shipping Route Cost Paths

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/69767fdf5ed12b33b05f0efe/practice?questionId=6976850c5ed12b33b05f0f0f |

## Problem

A logistics company operates an international parcel delivery service, and you are tasked with developing a function to help customers discover all possible shipping paths between countries. The company's data is provided as a list of available shipping routes, where each route is a string in the format:

```
"<source>:<target>:<method>:<cost>"
```

* `source` and `target` are country codes consisting of uppercase letters.
* `method` is a string identifying the shipping carrier for that route.
* `cost` is a positive integer representing the price to ship along that carrier between the two countries.

Given a list of such routes as `routes`, and two countries `source` and `target`, return **all possible shipping paths** from `source` to `target` using **at most one transfer** (that is, via at most one intermediate country and any shipping methods).

Each valid path should be represented in one of the following formats:

* For direct routes:
  ```
  "A->B;M;C"
  ```
  where `A` is the source, `B` is the target, `M` is the carrier, and `C` is the cost.

* For one-transfer routes:
  ```
  "A->B->C;M1->M2;T"
  ```
  where `A` is the source, `B` is the intermediate country, `C` is the target, `M1` and `M2` are the carriers used, and `T` is the sum of both costs.

Your implementation should return all such valid formatted strings **in any order**. If there is no way to reach the `target` from the `source` with at most one transfer, return an empty list.

**Constraints:**

* 1 ≤ `routes.length` ≤ 10⁴
* All country and method names are non-empty uppercase strings.
* `source` and `target` are always different.
* No route connects a country to itself.

**Example 1:**

> **Input:** routes = ["US:UK:FEDEX:5", "US:CA:UPS:1", "CA:FR:DHL:3", "UK:FR:DHL:2"], source = "US", target = "FR"
> **Output:** ["US->CA->FR;UPS->DHL;4", "US->UK->FR;FEDEX->DHL;7"]
> **Explanation:** There is no direct route from the US to FR. Two transfer options exist: US->CA->FR (UPS, DHL, cost 4) and US->UK->FR (FEDEX, DHL, cost 7).

**Example 2:**

> **Input:** routes = ["US:UK:FEDEX:10"], source = "US", target = "UK"
> **Output:** ["US->UK;FEDEX;10"]

**Example 3:**

> **Input:** routes = ["US:CA:UPS:5", "CA:UK:DHL:3"], source = "US", target = "UK"
> **Output:** ["US->CA->UK;UPS->DHL;8"]

## 推荐算法

**建立出边表，枚举一段或两段运输路线**

最多只能中转一次，所以每条路线由起点的一条出边和可选的第二条出边确定。相同国家之间的不同承运方式都要保留，不能只记最低价。两笔合法费用之和可能超过 int，合计时用大整数。

有 m 条边，所有首段实际检查的次段共 b 条，输出 p 条。按名称长度和费用位数有界计，平均时间 O(m + b + p)，最坏 O(m²)，含结果空间 O(m + p)。

## 伪代码

```text
按始发国分组，逐条保存目的国、承运方式和整数费用
遍历从指定起点发出的每条首段
    若直达终点，加入「起点->终点;方式;费用」，继续下一首段
    否则以首段目的国为中转点，遍历它的全部出边
        只选择抵达终点的次段，算出两段总价
        加入「起点->中转点->终点;方式一->方式二;总价」
返回所有路线，找不到时返回空列表
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

record Edge(String to, String method, BigInteger cost) {}

public class Solution {
    public List<String> getShippingPaths(List<String> routes, String source, String target) {
        Map<String, List<Edge>> outgoing = new HashMap<>();
        for (String route : routes) {
            String[] fields = route.split(":");
            Edge edge = new Edge(fields[1], fields[2], new BigInteger(fields[3]));
            outgoing.computeIfAbsent(fields[0], k -> new ArrayList<>()).add(edge);
        }
        List<String> result = new ArrayList<>();
        for (Edge first : outgoing.getOrDefault(source, List.of())) {
            if (first.to().equals(target)) {
                result.add(source + "->" + target + ";" + first.method() + ";" + first.cost());
                continue;
            }
            for (Edge second : outgoing.getOrDefault(first.to(), List.of())) {
                if (second.to().equals(target)) {
                    BigInteger total = first.cost().add(second.cost());
                    result.add(source + "->" + first.to() + "->" + target + ";"
                               + first.method() + "->" + second.method() + ";" + total);
                }
            }
        }
        return result;
    }
}
```

## Signature

```java
public List<String> getShippingPaths(List<String> routes, String source, String target)
```

## Test cases

**Case 1**

```
Input:    routes = ["US:UK:FEDEX:5", "US:CA:UPS:1", "CA:FR:DHL:3", "UK:FR:DHL:2"]
Input:    source = "US"
Input:    target = "FR"
Expected: ["US->CA->FR;UPS->DHL;4", "US->UK->FR;FEDEX->DHL;7"]
```

**Case 2**

```
Input:    routes = ["US:UK:FEDEX:10"]
Input:    source = "US"
Input:    target = "UK"
Expected: ["US->UK;FEDEX;10"]
```

**Case 3**

```
Input:    routes = ["US:CA:UPS:5", "CA:UK:DHL:3"]
Input:    source = "US"
Input:    target = "UK"
Expected: ["US->CA->UK;UPS->DHL;8"]
```

**Case 4**

```
Input:    routes = ["US:FR:FEDEX:15", "US:UK:UPS:5", "US:CA:DHL:2", "US:DE:FEDEX:8", "UK:FR:DHL:3", "CA:FR:UPS:6", "DE:FR:FEDEX:4"]
Input:    source = "US"
Input:    target = "FR"
Expected: ["US->CA->FR;DHL->UPS;8", "US->DE->FR;FEDEX->FEDEX;12", "US->FR;FEDEX;15", "US->UK->FR;UPS->DHL;8"]
```

**Case 5**

```
Input:    routes = ["US:UK:FEDEX:10", "CA:FR:DHL:5"]
Input:    source = "US"
Input:    target = "JP"
Expected: []
```

**Case 6**

```
Input:    routes = ["A:B:M1:2", "A:B:M2:5", "B:D:M3:7", "B:D:M4:1", "A:C:M5:3", "C:D:M6:4", "A:D:M7:10", "A:D:M8:2"]
Input:    source = "A"
Input:    target = "D"
Expected: ["A->B->D;M1->M3;9", "A->B->D;M1->M4;3", "A->B->D;M2->M3;12", "A->B->D;M2->M4;6", "A->C->D;M5->M6;7", "A->D;M7;10", "A->D;M8;2"]
```

**Case 7**

```
Input:    routes = ["A:B:R:3", "A:B:U:4", "B:D:S:10", "B:D:V:8", "A:C:P:5", "C:D:Q:2", "C:D:W:9", "B:C:Y:1", "A:D:T:20", "C:E:Z:1", "E:D:K:1"]
Input:    source = "A"
Input:    target = "D"
Expected: ["A->B->D;R->S;13", "A->B->D;R->V;11", "A->B->D;U->S;14", "A->B->D;U->V;12", "A->C->D;P->Q;7", "A->C->D;P->W;14", "A->D;T;20"]
```

**Case 8**

```
Input:    routes = ["US:CA:UPS:4", "US:CA:FEDEX:6", "US:MX:DHL:5", "US:UK:DHL:7", "US:DE:UPS:3", "US:IN:UPS:25", "CA:IN:BLUEDART:10", "CA:IN:DHL:12", "MX:IN:FEDEX:8", "UK:IN:UPS:9", "UK:IN:DHL:11", "DE:IN:DHL:20", "CA:MX:UPS:1"]
Input:    source = "US"
Input:    target = "IN"
Expected: ["US->CA->IN;FEDEX->BLUEDART;16", "US->CA->IN;FEDEX->DHL;18", "US->CA->IN;UPS->BLUEDART;14", "US->CA->IN;UPS->DHL;16", "US->DE->IN;UPS->DHL;23", "US->IN;UPS;25", "US->MX->IN;DHL->FEDEX;13", "US->UK->IN;DHL->DHL;18", "US->UK->IN;DHL->UPS;16"]
```
