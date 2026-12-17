# Hotel Booking Reminder

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE, SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/697bdcdd9731315964cfaf6e/practice?questionId=697bdcee9731315964cfaf6f |

## Problem

A hotel reservation system is responsible for creating email communication schedules for its guests, based on their booking details. You're given two JSON-like objects: `reservations` and `emailTouchpoints`.

The `reservations` object contains:

* `"guest_name"`: the guest's name (string)
* `"room_type"`: booked room category (string)
* `"check_in_day"`: the day of check-in (integer)
* `"stay_length"`: total number of days of the stay (integer)

The `emailTouchpoints` object maps timing markers to email subjects:

* `"start"`: schedule an email on the check-in day
* `"end"`: schedule an email on the check-out day (`check_in_day + stay_length`)
* Negative integer string keys (like `"-15"`, `"-7"`): schedule emails that many days **before** the check-out day

Return all scheduled email notifications for all guests, sorted by the sending date (earliest to latest). Each notification should be formatted like this:
`"<day>: [<subject>] Booking: <guest_name> (<room_type>)"`

Only include notifications where the calculated day is on or after the guest's `check_in_day`. If multiple notifications fall on the same day, their order doesn't matter. Notifications on different days must be sorted chronologically.

**Constraints:**
- `$$1$$` ≤ `reservations.length` ≤ `$$1000$$`
- `$$0$$` ≤ `check_in_day` ≤ `$$10^9$$`
- `$$1$$` ≤ `stay_length` ≤ `$$1000$$`
- `emailTouchpoints` contains `"start"`, `"end"`, and any number of negative integer string keys

**Example:**
> **Input:**
reservations = [
&nbsp;&nbsp;{
&nbsp;&nbsp;&nbsp;&nbsp;"guest_name":&nbsp;"John",
&nbsp;&nbsp;&nbsp;&nbsp;"room_type":&nbsp;"Standard",
&nbsp;&nbsp;&nbsp;&nbsp;"check_in_day":&nbsp;0,
&nbsp;&nbsp;&nbsp;&nbsp;"stay_length":&nbsp;30
&nbsp;&nbsp;},
&nbsp;&nbsp;{
&nbsp;&nbsp;&nbsp;&nbsp;"guest_name":&nbsp;"Alice",
&nbsp;&nbsp;&nbsp;&nbsp;"room_type":&nbsp;"Suite",
&nbsp;&nbsp;&nbsp;&nbsp;"check_in_day":&nbsp;1,
&nbsp;&nbsp;&nbsp;&nbsp;"stay_length":&nbsp;15
&nbsp;&nbsp;}
],
emailTouchpoints = {
&nbsp;&nbsp;"start":&nbsp;"Welcome",
&nbsp;&nbsp;"-15":&nbsp;"Upcoming Checkout",
&nbsp;&nbsp;"end":&nbsp;"Thank You"
}
>
> **Output:** ["0: [Welcome] Booking: John (Standard)",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "1: [Upcoming Checkout] Booking: Alice (Suite)",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "1: [Welcome] Booking: Alice (Suite)",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "15: [Upcoming Checkout] Booking: John (Standard)",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "16: [Thank You] Booking: Alice (Suite)",
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "30: [Thank You] Booking: John (Standard)"]
>
> **Explanation:** The email sending schedule is calculated as follows:
> - "John" (check-in day 0, stay length 30):
>   - Day 0: Welcome email (check-in)
>   - Day 15: "Upcoming Checkout" reminder (15 days before checkout: 30 - 15 = 15)
>   - Day 30: Thank You email (check-out)
> - "Alice" (check-in day 1, stay length 15):
>   - Day 1: Welcome email and "Upcoming Checkout" reminder (15 days before checkout: 16 - 15 = 1)
>   - Day 16: Thank You email

## 推荐算法

**换算每个触发日，按日期分组后排序**

负数偏移以退房日为基准，不是以入住日为基准。提醒落在入住当天仍然有效，可能与欢迎邮件重合。按日期保存邮件列表而非单封邮件，就能保留同日的所有通知。

有 n 份预订、k 种触发点、d 个不同发送日，生成的消息总长为 L。平均时间 O(nk + d log d + L)，空间 O(d + L)。

## 伪代码

```text
逐份读取预订，用入住日加住宿天数算出退房日
    遍历每个触发点及其邮件主题
        start 取入住日，end 取退房日，负数键则加到退房日上
        日期早于入住日就跳过，恰好相等仍保留
        按「日期: [主题] Booking: 客人名 (房型)」生成邮件并加入当天的列表
将有邮件的日期按数值升序排列
按日期逐组拼接所有邮件并返回，同日不再排序
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<String> scheduleBookingEmails(List<Map<String, Object>> reservations, Map<String, String> emailTouchpoints) {
        Map<Integer, List<String>> dayMap = new HashMap<>();

        for (Map<String, Object> res : reservations) {
            String name = (String) res.get("guest_name");
            String room = (String) res.get("room_type");
            int begin = (Integer) res.get("check_in_day");
            int endDay = begin + (Integer) res.get("stay_length");

            for (Map.Entry<String, String> entry : emailTouchpoints.entrySet()) {
                String key = entry.getKey();
                String subject = entry.getValue();
                int day;

                if (key.equals("start")) {
                    day = begin;
                } else if (key.equals("end")) {
                    day = endDay;
                } else {
                    // Negative offsets are reminders before checkout.
                    day = endDay + Integer.parseInt(key);
                }

                if (day < begin) {
                    continue;
                }

                String msg = day + ": [" + subject + "] Booking: " + name + " (" + room + ")";
                if (!dayMap.containsKey(day)) {
                    dayMap.put(day, new ArrayList<>());
                }
                dayMap.get(day).add(msg);
            }
        }

        List<String> result = new ArrayList<>();
        List<Integer> sortedDays = new ArrayList<>(dayMap.keySet());
        Collections.sort(sortedDays);

        for (int day : sortedDays) {
            result.addAll(dayMap.get(day));
        }
        return result;
    }

    public static void test1() {
        System.out.println("===== Test 1 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "John");
        res1.put("room_type", "Standard");
        res1.put("check_in_day", 0);
        res1.put("stay_length", 30);
        reservations.add(res1);

        Map<String, Object> res2 = new HashMap<>();
        res2.put("guest_name", "Alice");
        res2.put("room_type", "Suite");
        res2.put("check_in_day", 1);
        res2.put("stay_length", 15);
        reservations.add(res2);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-15", "Upcoming Checkout");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "0: [Welcome] Booking: John (Standard)",
        //     "1: [Upcoming Checkout] Booking: Alice (Suite)",
        //     "1: [Welcome] Booking: Alice (Suite)",
        //     "15: [Upcoming Checkout] Booking: John (Standard)",
        //     "16: [Thank You] Booking: Alice (Suite)",
        //     "30: [Thank You] Booking: John (Standard)",
        // ]
    }

    public static void test2() {
        System.out.println("\n===== Test 2 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "Mia");
        res1.put("room_type", "Economy");
        res1.put("check_in_day", 0);
        res1.put("stay_length", 2);
        reservations.add(res1);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-2", "First Reminder");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "0: [First Reminder] Booking: Mia (Economy)",
        //     "0: [Welcome] Booking: Mia (Economy)",
        //     "2: [Thank You] Booking: Mia (Economy)",
        // ]
    }

    public static void test3() {
        System.out.println("\n===== Test 3 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "Liam");
        res1.put("room_type", "Standard");
        res1.put("check_in_day", 10);
        res1.put("stay_length", 3);
        reservations.add(res1);

        Map<String, Object> res2 = new HashMap<>();
        res2.put("guest_name", "Zoe");
        res2.put("room_type", "Suite");
        res2.put("check_in_day", 0);
        res2.put("stay_length", 5);
        reservations.add(res2);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-5", "Upcoming Checkout");
        emailTouchpoints.put("-2", "Second Reminder");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "0: [Upcoming Checkout] Booking: Zoe (Suite)",
        //     "0: [Welcome] Booking: Zoe (Suite)",
        //     "3: [Second Reminder] Booking: Zoe (Suite)",
        //     "5: [Thank You] Booking: Zoe (Suite)",
        //     "10: [Welcome] Booking: Liam (Standard)",
        //     "11: [Second Reminder] Booking: Liam (Standard)",
        //     "13: [Thank You] Booking: Liam (Standard)",
        // ]
    }

    public static void test4() {
        System.out.println("\n===== Test 4 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "Ivy");
        res1.put("room_type", "Deluxe");
        res1.put("check_in_day", 4);
        res1.put("stay_length", 1);
        reservations.add(res1);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-1", "Last Day");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "4: [Last Day] Booking: Ivy (Deluxe)",
        //     "4: [Welcome] Booking: Ivy (Deluxe)",
        //     "5: [Thank You] Booking: Ivy (Deluxe)",
        // ]
    }

    public static void test5() {
        System.out.println("\n===== Test 5 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "Noah");
        res1.put("room_type", "Single");
        res1.put("check_in_day", 0);
        res1.put("stay_length", 3);
        reservations.add(res1);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-10", "Too Early");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "0: [Welcome] Booking: Noah (Single)",
        //     "3: [Thank You] Booking: Noah (Single)",
        // ]
    }

    public static void test6() {
        System.out.println("\n===== Test 6 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "Emma");
        res1.put("room_type", "Presidential");
        res1.put("check_in_day", 5);
        res1.put("stay_length", 20);
        reservations.add(res1);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-1", "Final Reminder");
        emailTouchpoints.put("-7", "Week Left");
        emailTouchpoints.put("-15", "Halfway Reminder");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "5: [Welcome] Booking: Emma (Presidential)",
        //     "10: [Halfway Reminder] Booking: Emma (Presidential)",
        //     "18: [Week Left] Booking: Emma (Presidential)",
        //     "24: [Final Reminder] Booking: Emma (Presidential)",
        //     "25: [Thank You] Booking: Emma (Presidential)",
        // ]
    }

    public static void test7() {
        System.out.println("\n===== Test 7 =====");
        Solution solution = new Solution();

        List<Map<String, Object>> reservations = new ArrayList<>();
        Map<String, Object> res1 = new HashMap<>();
        res1.put("guest_name", "Ava");
        res1.put("room_type", "Standard");
        res1.put("check_in_day", 2);
        res1.put("stay_length", 4);
        reservations.add(res1);

        Map<String, Object> res2 = new HashMap<>();
        res2.put("guest_name", "Ben");
        res2.put("room_type", "Suite");
        res2.put("check_in_day", 2);
        res2.put("stay_length", 4);
        reservations.add(res2);

        Map<String, Object> res3 = new HashMap<>();
        res3.put("guest_name", "Kai");
        res3.put("room_type", "Deluxe");
        res3.put("check_in_day", 1);
        res3.put("stay_length", 5);
        reservations.add(res3);

        Map<String, String> emailTouchpoints = new HashMap<>();
        emailTouchpoints.put("start", "Welcome");
        emailTouchpoints.put("-2", "Reminder");
        emailTouchpoints.put("end", "Thank You");

        List<String> result = solution.scheduleBookingEmails(reservations, emailTouchpoints);
        System.out.println(result);
        // Expected:
        // [
        //     "1: [Welcome] Booking: Kai (Deluxe)",
        //     "2: [Welcome] Booking: Ava (Standard)",
        //     "2: [Welcome] Booking: Ben (Suite)",
        //     "4: [Reminder] Booking: Ava (Standard)",
        //     "4: [Reminder] Booking: Ben (Suite)",
        //     "4: [Reminder] Booking: Kai (Deluxe)",
        //     "6: [Thank You] Booking: Ava (Standard)",
        //     "6: [Thank You] Booking: Ben (Suite)",
        //     "6: [Thank You] Booking: Kai (Deluxe)",
        // ]
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }
}
```
