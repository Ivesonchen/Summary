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
