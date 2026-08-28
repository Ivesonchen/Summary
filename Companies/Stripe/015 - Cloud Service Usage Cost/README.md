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
