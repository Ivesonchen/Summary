# Expense System

| Field | Value |
| --- | --- |
| Company | Rippling |
| Difficulty | HARD |
| Topics | SIMULATION, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/rippling/coding-questions/691f8b969abeeebe6fae3eb4/practice?questionId=691f8b9d9abeeebe6fae3eb5 |

## Problem

We plan to offer a corporate credit card to companies, allowing employees to use this card for business expenses. Managers can set policies to ensure employees do not misuse the card or exceed spending limits.

Your task is to design a function that evaluates `expenses` against a list of `rules` and identifies any violations.

The input consists of two 2D string lists:
1.  **`rules`**: Each inner list represents a rule and contains the following fields at specific indices: `[<ruleType>, <id>, <field>, <operator>, <value>, <conditionalField>, <conditionalValue>]`.
    * `ruleType`: Always `"expense"` for this problem.
    * `id`: The unique identifier for the rule (e.g., `"R1"`).
    * `field`: The field in the expense to check (e.g., `"amount"`).
    * `operator`: One of `"EQ"`, `"GT"`, `"LT"`, `"NOT_ALLOWED"`.
    * `value`: The threshold or restricted value.
    * `conditionalField`: Optional. If present, the rule only applies if the expense matches the field. If not presented, this field is an **empty string**.
    * `conditionalValue`: Optional. The value `conditionalField` must match. If not presented, this field is an **empty string**.

> For instance,
>  - The rule "Rule 1: No expense at a restaurant can exceed 75" would be expressed as:
>   `Rule{ruleType="expense", id="1", field="amount", operator="GT", value="75", conditionalField="vendorType", conditionalValue="restaurant"}`
>
> - The rule "Rule 2: No airfare expenses" would be expressed as:
>   `Rule{ruleType="expense", id="2", field="expenseType", operator="NOT_ALLOWED", value="airfare"}`

2.  **`expenses`**: Each inner list represents an expense and contains: `[<id>, <tripId>, <amount>, <expenseType>, <vendorType>, <vendorName>]`.

Implement a function `evaluate` that returns a list of strings, where each string details **an expense that violates one or more rules**, be formatted as: `"<expenseId>: <ruleId1>; <ruleId2>; ..."`. You may return the result in **any order**.

**Constraints:**
* `amount` in `expenses` and numeric values in `rules` are valid floating numbers, but provided as strings.
* 1 ≤ `rules.length`, `expenses.length` ≤ 100

**Example:**

> **Input:** rules = [["expense", "R1", "amount", "GT", "75", "vendorType", "restaurant"],
> &nbsp;               ["expense", "R2", "expenseType", "NOT_ALLOWED", "airfare", "", ""],
> &nbsp;               ["expense", "R3", "expenseType", "NOT_ALLOWED", "entertainment", "", ""],
> &nbsp;               ["expense", "R4", "amount", "GT", "250", "", ""]],
> expenses = [["E1", "T1", "49.99", "supplies", "restaurant", "Outback Roadhouse"],
> &nbsp;           ["E2", "T1", "125.00", "supplies", "retailer", "Staples"],
> &nbsp;           ["E3", "T2", "153.00", "meals", "restaurant", "Olive Yurt"],
> &nbsp;           ["E4", "T2", "1996.00", "airfare", "transportation", "Southeast Airlines"],
> &nbsp;           ["E5", "T2", "34.68", "meals", "restaurant", "The Great Grill"],
> &nbsp;           ["E6", "T2", "22.40", "meals", "restaurant", "The Great Grill"],
> &nbsp;           ["E7", "T3", "59.50", "entertainment", "theater", "Silver Screen"]]
> **Output:** ["E3: R1", "E4: R2; R4", "E7: R3"]
> **Explanation:** All expenses and rules are as follows:
> | ruleType   | id    | field        | operator     | value          | conditionalField   | conditionalValue   |
> |------------|-------|--------------|--------------|----------------|--------------------|--------------------|
> | "expense"  | "R1"  | "amount"     | "GT"         | "75"           | "vendorType"       | "restaurant"       |
> | "expense"  | "R2"  | "expenseType"| "NOT_ALLOWED"| "airfare"      | ""                 | ""                 |
> | "expense"  | "R3"  | "expenseType"| "NOT_ALLOWED"| "entertainment"| ""                 | ""                 |
> | "expense"  | "R4"  | "amount"     | "GT"         | "250"          | ""                 | ""                 |
>
> | id | tripId | amount | expenseType  | vendorType   | vendorName          |
> |------------|---------|------------|---------------|--------------|----------------------|
> | "E1"       | "T1"    | "49.99"    | "supplies"    | "restaurant" | "Outback Roadhouse"  |
> | "E2"       | "T1"    | "125.00"   | "supplies"    | "retailer"   | "Staples"            |
> | "E3"       | "T2"    | "153.00"   | "meals"       | "restaurant" | "Olive Yurt"         |
> | "E4"       | "T2"    | "1996.00"  | "airfare"     | "transportation" | "Southeast Airlines" |
> | "E5"       | "T2"    | "34.68"    | "meals"       | "restaurant" | "The Great Grill"    |
> | "E6"       | "T2"    | "22.40"    | "meals"       | "restaurant" | "The Great Grill"    |
> | "E7"       | "T3"    | "59.50"    | "entertainment"| "theater"   | "Silver Screen"      |
> - Expense "E3" is at a restaurant with an amount of $153.00, which is greater than $75, so it violates rule "R1".
> - Expense "E4" is of type airfare and the amount is greater than $250, so it violates "R2" and "R4".
> - Expense "E7" is an entertainment expense, so it violates "R3".

## 推荐算法

**先筛规则的适用条件，再逐笔收集全部违规编号**

条件字段只决定是否需要检查，真正的违规判断看规则指定的主字段。比如餐馆限额不会约束酒店，而一笔餐费可以同时违反两条规则。金额按十进制数比较，75 与 75.00 相等，商户名等文本则必须完全一致。

设费用有 n 笔、规则有 r 条、输出长 L，按定长字段计，时间 O(nr + L)，辅助空间 O(r)，结果空间 O(L)。

## 伪代码

```text
将规则行拆成编号、主字段、运算符、比较值以及可选的适用条件
逐笔读取费用，清空本笔违规编号列表
    按输入顺序核对每条规则
        若指定了条件字段且费用的对应值不匹配，就跳过这条规则
        取主字段值，EQ 和 NOT_ALLOWED 在值相等时命中
        GT 和 LT 分别在数值严格大于、严格小于阈值时命中
        命中就登记规则编号，继续核对后续规则
    本笔有违规时，输出「费用编号: 规则编号」，多个编号用分号和空格连接
返回所有违规费用行
```

## Solution

```java
import java.math.BigDecimal;
import java.util.*;

class Solution {
    private record Rule(String id, String field, String op, String value,
                        String condition, String required) {}

    public List<String> evaluate(List<List<String>> rulesData, List<List<String>> expensesData) {
        List<Rule> rules = new ArrayList<>();
        for (List<String> row : rulesData) {
            rules.add(new Rule(row.get(1), row.get(2), row.get(3), row.get(4),
                    row.get(5), row.get(6)));
        }
        List<String> result = new ArrayList<>();
        for (List<String> row : expensesData) {
            Map<String, String> expense = Map.of(
                    "id", row.get(0), "tripId", row.get(1), "amount", row.get(2),
                    "expenseType", row.get(3), "vendorType", row.get(4), "vendorName", row.get(5));
            List<String> hits = new ArrayList<>();
            for (Rule rule : rules) {
                if (!rule.condition.isEmpty()
                        && !matches(expense, rule.condition, "EQ", rule.required)) {
                    continue;
                }
                if (matches(expense, rule.field, rule.op, rule.value)) {
                    hits.add(rule.id);
                }
            }
            if (!hits.isEmpty()) {
                result.add(expense.get("id") + ": " + String.join("; ", hits));
            }
        }
        return result;
    }

    private boolean matches(Map<String, String> expense, String field, String op, String value) {
        String actual = expense.get(field);
        if (actual == null) {
            return false;
        }
        if (!field.equals("amount") && (op.equals("EQ") || op.equals("NOT_ALLOWED"))) {
            return actual.equals(value);
        }
        int cmp = new BigDecimal(actual).compareTo(new BigDecimal(value));
        return switch (op) {
            case "EQ", "NOT_ALLOWED" -> cmp == 0;
            case "GT" -> cmp > 0;
            case "LT" -> cmp < 0;
            default -> false;
        };
    }
}
```

## Signature

```java
public List<String> evaluate(List<List<String>> rulesData, List<List<String>> expensesData)
```

## Test cases

**Case 1**

```
Input:    rulesData = [["expense", "R1", "amount", "GT", "75", "vendorType", "restaurant"], ["expense", "R2", "expenseType", "NOT_ALLOWED", "airfare", "", ""], ["expense", "R3", "expenseType", "NOT_ALLOWED", "entertainment", "", ""], ["expense", "R4", "amount", "GT", "250", "", ""]]
Input:    expensesData = [["E1", "T1", "49.99", "supplies", "restaurant", "Outback Roadhouse"], ["E2", "T1", "125.00", "supplies", "retailer", "Staples"], ["E3", "T2", "153.00", "meals", "restaurant", "Olive Yurt"], ["E4", "T2", "1996.00", "airfare", "transportation", "Southeast Airlines"], ["E5", "T2", "34.68", "meals", "restaurant", "The Great Grill"], ["E6", "T2", "22.40", "meals", "restaurant", "The Great Grill"], ["E7", "T3", "59.50", "entertainment", "theater", "Silver Screen"]]
Expected: ["E3: R1", "E4: R2; R4", "E7: R3"]
```

**Case 2**

```
Input:    rulesData = [["expense", "R1", "amount", "GT", "100", "vendorType", "restaurant"], ["expense", "R2", "amount", "GT", "500", "vendorType", "hotel"], ["expense", "R3", "amount", "LT", "10", "", ""], ["expense", "R4", "expenseType", "NOT_ALLOWED", "gambling", "", ""], ["expense", "R5", "expenseType", "NOT_ALLOWED", "alcohol", "", ""], ["expense", "R6", "amount", "GT", "1000", "", ""], ["expense", "R7", "vendorName", "EQ", "Blocked Vendor Inc", "", ""], ["expense", "R8", "amount", "GT", "50", "expenseType", "meals"]]
Input:    expensesData = [["E1", "T1", "150.00", "meals", "restaurant", "Fancy Bistro"], ["E2", "T1", "45.00", "meals", "restaurant", "Cafe Corner"], ["E3", "T2", "750.00", "lodging", "hotel", "Grand Hotel"], ["E4", "T2", "5.50", "supplies", "retailer", "Dollar Store"], ["E5", "T3", "200.00", "gambling", "casino", "Lucky Casino"], ["E6", "T3", "85.00", "alcohol", "bar", "Happy Hour Bar"], ["E7", "T4", "2500.00", "equipment", "retailer", "Tech Store"], ["E8", "T4", "300.00", "supplies", "retailer", "Blocked Vendor Inc"], ["E9", "T5", "1500.00", "lodging", "hotel", "Luxury Resort"], ["E10", "T5", "75.00", "meals", "restaurant", "Steakhouse"], ["E11", "T6", "99.99", "meals", "restaurant", "Diner"], ["E12", "T6", "50.00", "transport", "taxi", "City Cab"]]
Expected: ["E1: R1; R8", "E3: R2", "E4: R3", "E5: R4", "E6: R5", "E7: R6", "E8: R7", "E9: R2; R6", "E10: R8", "E11: R8"]
```

**Case 3**

```
Input:    rulesData = [["expense", "R1", "amount", "GT", "100", "", ""], ["expense", "R2", "amount", "LT", "10", "", ""], ["expense", "R3", "amount", "GT", "50", "vendorType", "restaurant"]]
Input:    expensesData = [["E1", "T1", "100.00", "meals", "restaurant", "Exactly 100"], ["E2", "T1", "100.01", "meals", "retailer", "Just Over 100"], ["E3", "T1", "10.00", "supplies", "retailer", "Exactly 10"], ["E4", "T1", "9.99", "supplies", "retailer", "Just Under 10"], ["E5", "T2", "75.00", "meals", "retailer", "Not Restaurant"], ["E6", "T2", "75.00", "meals", "restaurant", "Is Restaurant"], ["E7", "T2", "50.00", "meals", "restaurant", "Exactly 50 Restaurant"]]
Expected: ["E1: R3", "E2: R1", "E4: R2", "E6: R3"]
```

**Case 4**

```
Input:    rulesData = [["expense", "R1", "amount", "GT", "100", "", ""], ["expense", "R2", "amount", "GT", "200", "", ""], ["expense", "R3", "vendorType", "EQ", "restaurant", "", ""]]
Input:    expensesData = [["E1", "T1", "250.00", "meals", "restaurant", "Alpha Bistro"], ["E2", "T1", "150.00", "meals", "restaurant", "Beta Diner"], ["E3", "T2", "90.00", "meals", "restaurant", "Gamma Grill"], ["E4", "T2", "300.00", "supplies", "retailer", "Delta Store"], ["E5", "T3", "80.00", "supplies", "retailer", "Epsilon Mart"]]
Expected: ["E1: R1; R2; R3", "E2: R1; R3", "E3: R3", "E4: R1; R2"]
```

**Case 5**

```
Input:    rulesData = [["expense", "R1", "amount", "GT", "50", "vendorType", "restaurant"], ["expense", "R2", "expenseType", "NOT_ALLOWED", "meals", "", ""], ["expense", "R3", "amount", "LT", "20", "", ""]]
Input:    expensesData = [["E1", "T1", "60.00", "meals", "restaurant", "Combo Meal"], ["E2", "T1", "10.00", "meals", "restaurant", "Cheap Meal"], ["E3", "T2", "70.00", "meals", "retailer", "Retail Meal"], ["E4", "T2", "5.00", "supplies", "restaurant", "Small Supply"]]
Expected: ["E1: R1; R2", "E2: R2; R3", "E3: R2", "E4: R3"]
```
