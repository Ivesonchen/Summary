# Subscription Billing Statement

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | ARRAY, SIMULATION |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c331e81f64f4312b0a3e2c/practice?questionId=68c331ec1f64f4312b0a3e2d |

## Problem

A digital subscription service provides three distinct monthly plans, each with its own price. Users can start, switch, or cancel a plan on any calendar day, with changes taking effect immediately.

Billing is calculated on a daily basis. For each day a user has an active plan, the daily charge `$$P$$` is determined by the formula:`$$ P = M / N $$`, where `$$M$$` is the plan's monthly price, `$$N$$`  is the number of days in the current month.

You are given the entire **chronological** event history for a single user **within one year**. Each event contains a `date`, an `eventType` (`"START"`, `"SWITCH"`, or `"END"`), and a `planName` (required for `"START"` and `"SWITCH"`, `null` for `"END"`). At most one event occurs per day, and all dates are within the same year.

Implement the `SubscriptionBilling` class:

* `SubscriptionBilling(List<List<String>> planPrices, List<List<String>> events)`
  Initializes the billing system with the price for each plan and the list of subscription events.

  * `planPrices` is a list of lists, where each inner list is `[planName, price]` (e.g., `[["A", "30"], ["B", "50"], ["C", "80"]]`). Each `price` is a string representing a positive integer.
  * `events` is a list of lists, where each inner list is `[date, eventType, planName]` (e.g., `["2024-01-15", "START", "A"]`). For `"END"` events, the `planName` field is considered as `null`.

* `int[] getMonthlyStatement()`
  Returns an array of 12 integers, where the `$$i^{\text{th}}$$` element is the total subscription fee charged for the `$$(i+1)^{\text{th}}$$` month. Charges are rounded half-up for each month.

* `int getAnnualTotal()`
  Returns the **total subscription fee** charged for all 12 months.

**Event semantics:**

* `"START"`: Billing for the specified plan begins on that date.
* `"SWITCH"`: Ends the current plan and starts the new one on the same day.
* `"END"`: Stops billing for any plan that ends on the current date (the date itself is not billed). If the user has **no active plan** on a given day, there is no charge.

**Constraints:**

* 1 ≤ `planPrices.size` ≤ 3
* All `events` are within the same year.
* At most one event occurs on any given day.

**Example:**
> **Input:**
> \["SubscriptionBilling", "getMonthlyStatement", "getAnnualTotal"]
> [[[["A", "30"], ["B", "50"], ["C", "80"]], [["2024-01-15", "START", "A"], ["2024-03-10", "SWITCH", "C"], ["2024-07-01", "END", ""]]], [], []]
>
> **Output:**
> \[null, \[16, 30, 65, 80, 80, 80, 0, 0, 0, 0, 0, 0], 351]
>
> **Explanation:**
>
> * `SubscriptionBilling billing = new SubscriptionBilling(planPrices, events);` // Initializes each plan with prices A:30, B:50, C:80 and the given events.
> * `billing.getMonthlyStatement();` // Returns \[16, 30, 65, 80, 80, 80, 0, 0, 0, 0, 0, 0]. Each value is the total rounded monthly fee for that month, according to plan changes and daily billing.
> * `billing.getAnnualTotal();` // Returns 351, the sum of all monthly charges.

## Signature

```java
public int[] getMonthlyStatement()
public int getAnnualTotal()
```

## Test cases

**Case 1**

```
# SubscriptionBilling
Input:    arg0 = [["A", "30"], ["B", "50"], ["C", "80"]]
Input:    arg1 = [["2024-01-15", "START", "A"], ["2024-03-10", "SWITCH", "C"], ["2024-07-01", "END", ""]]
Expected: null
# getMonthlyStatement
Expected: [16, 30, 65, 80, 80, 80, 0, 0, 0, 0, 0, 0]
# getAnnualTotal
Expected: 351
```

**Case 2**

```
# SubscriptionBilling
Input:    arg0 = [["Starter", "20"], ["Professional", "60"], ["Enterprise", "100"]]
Input:    arg1 = [["2024-01-01", "START", "Starter"], ["2024-02-15", "SWITCH", "Professional"], ["2024-03-10", "SWITCH", "Enterprise"], ["2024-04-05", "END", ""]]
Expected: null
# getMonthlyStatement
Expected: [20, 41, 88, 13, 0, 0, 0, 0, 0, 0, 0, 0]
# getAnnualTotal
Expected: 162
```

**Case 3**

```
# SubscriptionBilling
Input:    arg0 = [["Free", "0"], ["Standard", "35"], ["Deluxe", "75"]]
Input:    arg1 = []
Expected: null
# getMonthlyStatement
Expected: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
# getAnnualTotal
Expected: 0
```

**Case 4**

```
# SubscriptionBilling
Input:    arg0 = [["Micro", "12"], ["Small", "37"], ["Medium", "68"], ["Large", "95"], ["XLarge", "150"]]
Input:    arg1 = [["2024-01-15", "START", "Micro"], ["2024-02-05", "SWITCH", "Small"], ["2024-02-20", "SWITCH", "Medium"], ["2024-03-25", "SWITCH", "Large"], ["2024-05-10", "SWITCH", "XLarge"], ["2024-07-01", "SWITCH", "Small"], ["2024-09-15", "END", ""]]
Expected: null
# getMonthlyStatement
Expected: [7, 44, 74, 95, 134, 150, 37, 37, 17, 0, 0, 0]
# getAnnualTotal
Expected: 595
```

**Case 5**

```
# SubscriptionBilling
Input:    arg0 = [["Trial", "3"], ["Budget", "15"], ["Regular", "42"], ["Premium", "89"], ["Ultimate", "200"]]
Input:    arg1 = [["2024-02-29", "START", "Trial"], ["2024-03-05", "SWITCH", "Budget"], ["2024-03-15", "SWITCH", "Regular"], ["2024-04-02", "END", ""], ["2024-06-20", "START", "Premium"], ["2024-07-10", "SWITCH", "Ultimate"], ["2024-08-25", "SWITCH", "Budget"], ["2024-10-31", "SWITCH", "Premium"], ["2024-12-15", "END", ""]]
Expected: null
# getMonthlyStatement
Expected: [0, 0, 28, 1, 0, 33, 168, 158, 15, 17, 89, 40]
# getAnnualTotal
Expected: 549
```
