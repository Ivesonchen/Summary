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

## 推荐算法

**先应用当天事件，再按月汇总日费的分子**

同月每一天的日费都除以同一个月天数。把生效计划的月价逐日累加，到月底才除一次，就不会因逐日取整而损失精度。用实际日历处理闰年，年费是十二个已取整月费之和。

有 p 个计划、e 个事件、D 个日历日。建表平均时间 O(p + e)，首次查询用时 O(D + 12)，后续查询 O(12)，空间 O(p + e + 12)。假定最终费用能用 int 表示。

## 伪代码

```text
按计划名存月价，按日期存事件，算出该年各月的天数
首次查询时，从年初的无订阅状态开始逐日扫描
    先看当天事件，START 或 SWITCH 立即换成指定计划，END 立即停计
    若仍有生效计划，就把它的月价加到当月分子中
保存各月分子，重复查询不再累加；没有事件时各月都是 0
查月账单时，每月用「分子 + 月天数整除 2」整除月天数，得到四舍五入的费用
返回 12 项月费，查年费则把这 12 项相加后返回
```

## Solution

```java
import java.util.*;
import java.time.*;

class Event {
    LocalDate date;
    String type; // "START", "SWITCH", "END"
    String plan; // null for END

    Event(LocalDate date, String type, String plan) {
        this.date = date;
        this.type = type;
        this.plan = plan;
    }
}

public class SubscriptionBilling {

    private final Map<String, Integer> priceByPlan;
    private final Map<LocalDate, Event> eventByDate;
    private final int year;
    private final int[] daysInMonth;
    private final long[] monthlySum; // sum of monthly prices over active days per month
    private boolean prepared;

    public SubscriptionBilling(List<List<String>> planPrices, List<List<String>> events) {
        this.priceByPlan = parsePlanPrices(planPrices);
        this.eventByDate = parseEvents(events);
        this.year = extractYear(events);
        this.daysInMonth = computeDaysInMonth(this.year);
        this.monthlySum = new long[12];
        this.prepared = false;
    }

    private Map<String, Integer> parsePlanPrices(List<List<String>> planPrices) {
        Map<String, Integer> prices = new HashMap<>();
        for (List<String> planData : planPrices) {
            String planName = planData.get(0);
            int price = Integer.parseInt(planData.get(1));
            prices.put(planName, price);
        }

        return prices;
    }

    private Map<LocalDate, Event> parseEvents(List<List<String>> events) {
        Map<LocalDate, Event> eventMap = new HashMap<>();
        for (List<String> eventData : events) {
            LocalDate date = LocalDate.parse(eventData.get(0)); // "yyyy-MM-dd"
            String type = eventData.get(1);
            String plan = null;

            if (eventData.size() >= 3) {
                String rawPlan = eventData.get(2);
                if (rawPlan == null || rawPlan.isEmpty()) {
                    plan = null;
                } else {
                    plan = rawPlan;
                }
            }

            eventMap.put(date, new Event(date, type, plan));
        }

        return eventMap;
    }

    private int extractYear(List<List<String>> events) {
        if (events.isEmpty()) {
            return 2024; // default year
        }

        LocalDate firstDate = LocalDate.parse(events.get(0).get(0));
        return firstDate.getYear();
    }

    private int[] computeDaysInMonth(int year) {
        int[] days = new int[12];
        for (int month = 1; month <= 12; month++) {
            days[month - 1] = YearMonth.of(year, month).lengthOfMonth();
        }

        return days;
    }

    // Build per-day contributions into monthlySum exactly once
    private void prepareIfNeeded() {
        if (prepared) {
            return;
        }

        String activePlan = null;

        LocalDate currentDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);

        while (!currentDate.isAfter(endDate)) {
            // Apply event before billing
            Event event = eventByDate.get(currentDate);
            if (event != null) {
                if ("END".equals(event.type)) {
                    activePlan = null; // not billed today
                } else if ("START".equals(event.type) || "SWITCH".equals(event.type)) {
                    activePlan = event.plan; // billed today with new plan
                }
            }

            if (activePlan != null) {
                Integer monthlyPrice = priceByPlan.get(activePlan);
                if (monthlyPrice != null) {
                    // Add the monthly price to that month's sum for today's active day
                    int monthIndex = currentDate.getMonthValue() - 1;
                    monthlySum[monthIndex] += monthlyPrice;
                }
            }

            currentDate = currentDate.plusDays(1);
        }

        prepared = true;
    }

    public int[] getMonthlyStatement() {
        prepareIfNeeded();
        int[] result = new int[12];
        for (int monthIndex = 0; monthIndex < 12; monthIndex++) {
            int daysInMonth = this.daysInMonth[monthIndex];
            long priceSum = monthlySum[monthIndex]; // sum of monthly prices across active days

            // Round half-up
            int rounded = (int) ((priceSum + daysInMonth / 2L) / daysInMonth);
            result[monthIndex] = rounded;
        }

        return result;
    }

    public int getAnnualTotal() {
        int[] monthlyCharges = getMonthlyStatement();
        int total = 0;
        for (int monthlyCharge : monthlyCharges) {
            total += monthlyCharge;
        }

        return total;
    }
}
```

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
