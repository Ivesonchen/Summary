# Cloud Service Usage Cost

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/6973cad1a0697bac5fdca793/practice?questionId=6973d4f9a0697bac5fdca7ad |

## Problem

You are developing a billing module for a cloud computing platform. Given a JSON `usage_report` specifying the target region and a JSON object `pricing_table` containing hourly rates for services in each region, determine the total cost for the usage.

Example data:

```json
// Usage Report
{
    "region": "us-east-1",
    "services": [
        {"service": "db.t3.micro", "hours": 20},
          ...
    ]
    ...
}
```

```json
// Pricing Table
{
    "us-east-1": [
        {"service": "db.t3.micro", "rate": 550},
          ...
    ],
    ...
}
```

The total cost for a single service is determined by multiplying its usage hours by the hourly rate for that service in the given region. If the report's `region` does not exist in the `pricing_table`, or if any service in the report is missing for that region, return `-1`.

**Constraints:**

* 0 ≤ `services.length` ≤ 1000
* 0 ≤ `hours` ≤ 1000
* All rates are non-negative integers
* Service names and region codes are case-sensitive

**Example:**

> **Input:**
usage_report = {
&nbsp;&nbsp;"region": "us-east-1",
&nbsp;&nbsp;"services": [
&nbsp;&nbsp;&nbsp;&nbsp;{"service": "db.t3.micro", "hours": 20},
&nbsp;&nbsp;&nbsp;&nbsp;{"service": "ec2.m5.large", "hours": 5}
&nbsp;&nbsp;]
}
pricing_table = {
&nbsp;&nbsp;"us-east-1": [
&nbsp;&nbsp;&nbsp;&nbsp;{"service": "db.t3.micro", "rate": 550},
&nbsp;&nbsp;&nbsp;&nbsp;{"service": "ec2.m5.large", "rate": 1000}
&nbsp;&nbsp;],
&nbsp;&nbsp;"ca-central-1": [
&nbsp;&nbsp;&nbsp;&nbsp;{"service": "db.t3.micro", "rate": 750},
&nbsp;&nbsp;&nbsp;&nbsp;{"service": "ec2.m5.large", "rate": 1100}
&nbsp;&nbsp;]
}
> **Output:** 16000
> **Explanation:** The usage is in us-east-1:
> * "db.t3.micro" cost: 20 x 550 = 11000
> * "ec2.m5.large" cost: 5 x 1000 = 5000
> * Total = 11000 + 5000 = 16000.
>

## 推荐算法

**先锁定区域，再按服务名查单价累加费用**

同一服务在不同区域可能价格不同。只用报告指定区域的费率建表，逐项核对服务名。单价为零也是有效报价，必须通过键是否存在来判断缺价，不能用价格是否为零判断。

目标区域有 r 项费率，报告有 n 条用量。名称长度有界、总价在 int 范围内时，平均时间 O(r + n)，额外空间 O(r)。

## 伪代码

```text
从报告读取区域和用量列表，区域在价目表中不存在就返回 -1
取出该区域的费率，以区分大小写的服务名建立时价表
从总价 0 开始逐项查看报告
    即使时数是 0，也先检查服务名，查不到就返回 -1
    把使用小时数乘以对应时价，计入总价
返回总价，区域有效且用量为空时返回 0
```

## Solution

```java
import java.util.*;

public class Solution {
    public int calculateUsageCost(Map<String, Object> usageReport, Map<String, Object> pricingTable) {
        String region = (String) usageReport.get("region");
        List<Map<String, Object>> services = (List<Map<String, Object>>) usageReport.get("services");

        if (!pricingTable.containsKey(region)) {
            return -1;
        }

        List<Map<String, Object>> regionRates = (List<Map<String, Object>>) pricingTable.get(region);
        Map<String, Integer> serviceRates = new HashMap<>();

        for (Map<String, Object> entry : regionRates) {
            serviceRates.put((String) entry.get("service"), (Integer) entry.get("rate"));
        }

        int totalCost = 0;
        for (Map<String, Object> item : services) {
            String serviceName = (String) item.get("service");
            int hours = (Integer) item.get("hours");

            if (!serviceRates.containsKey(serviceName)) {
                return -1;
            }

            totalCost += hours * serviceRates.get(serviceName);
        }

        return totalCost;
    }

    public static void test1() {
        Solution solution = new Solution();
        Map<String, Object> usage1 = Map.of(
            "region", "us-east-1",
            "services", List.of(
                Map.of("service", "db.t3.micro", "hours", 20),
                Map.of("service", "ec2.m5.large", "hours", 5)
            )
        );

        Map<String, Object> pricing1 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "db.t3.micro", "rate", 550),
                Map.of("service", "ec2.m5.large", "rate", 1000)
            ),
            "ca-central-1", List.of(
                Map.of("service", "db.t3.micro", "rate", 750),
                Map.of("service", "ec2.m5.large", "rate", 1100)
            )
        );

        int res1 = solution.calculateUsageCost(usage1, pricing1);
        System.out.println(res1); // Expected: 16000
    }

    public static void test2() {
        Solution solution = new Solution();
        Map<String, Object> usage2 = Map.of(
            "region", "ca-central-1",
            "services", List.of(
                Map.of("service", "ec2.m5.large", "hours", 3)
            )
        );

        Map<String, Object> pricing2 = Map.of(
            "ca-central-1", List.of(
                Map.of("service", "ec2.m5.large", "rate", 1100)
            )
        );

        int res2 = solution.calculateUsageCost(usage2, pricing2);
        System.out.println(res2); // Expected: 3300
    }

    public static void test3() {
        Solution solution = new Solution();
        Map<String, Object> usage3 = Map.of(
            "region", "us-east-1",
            "services", List.of(
                Map.of("service", "s3.standard", "hours", 10),
                Map.of("service", "rds.gp2", "hours", 8),
                Map.of("service", "lambda.invocations", "hours", 50)
            )
        );

        Map<String, Object> pricing3 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "s3.standard", "rate", 800),
                Map.of("service", "rds.gp2", "rate", 2000),
                Map.of("service", "lambda.invocations", "rate", 100)
            )
        );

        int res3 = solution.calculateUsageCost(usage3, pricing3);
        System.out.println(res3); // Expected: 29000
    }

    public static void test4() {
        Solution solution = new Solution();
        Map<String, Object> usage4 = Map.of(
            "region", "us-east-1",
            "services", List.of(
                Map.of("service", "db.t3.micro", "hours", 0),
                Map.of("service", "ec2.m5.large", "hours", 5)
            )
        );

        Map<String, Object> pricing4 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "db.t3.micro", "rate", 550),
                Map.of("service", "ec2.m5.large", "rate", 1000)
            )
        );

        int res4 = solution.calculateUsageCost(usage4, pricing4);
        System.out.println(res4); // Expected: 5000
    }

    public static void test5() {
        Solution solution = new Solution();
        Map<String, Object> usage5 = Map.of(
            "region", "eu-central-1",
            "services", List.of(
                Map.of("service", "ec2.m5.large", "hours", 2)
            )
        );

        Map<String, Object> pricing5 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "ec2.m5.large", "rate", 1000)
            )
        );

        int res5 = solution.calculateUsageCost(usage5, pricing5);
        System.out.println(res5); // Expected: -1
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }
}
```
