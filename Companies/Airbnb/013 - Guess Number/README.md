# Guess Number

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68cdc7e53735a578b6f27eeb/practice?questionId=68cdc7ec3735a578b6f27eec |

## Problem

You have access to an interactive server that hosts a secret puzzle. Your objective is to guess a **hidden 4-digit number**. The secret number is composed of digits `'0'` through `'9'`, and may have leading zeros.

To solve the puzzle, you interact with a predefined server named `GuessServer`, which exposes a function `guessNumber`. You submit a 4-digit string to this function as your guess, and it returns the number of digits that are correct in **both value and position**.

The definition of `GuessServer` is as follows:

```java
class GuessServer {
    ...
    public int guessNumber(String guess) {...}
}
```

For example, if the secret is `"1211"`:
* `guessNumber("1214")` returns `3`, because the digits `"1"`, `"2"`, and `"1"` are all correct and in the proper positions of the secret.
* `guessNumber("9999")` returns `0`.

Your task is to implement a function that determines the secret number by making multiple calls to `GuessServer`, and find the secret with as **few guesses as possible**.

**Constraints:**

* The secret number is always a 4-digit string.
* Each digit is a character from `'0'` to `'9'`.

**Example**

> **Input:** secret = "1234" (unknown to your function)
> **Output:** "1234"
> **Explanation:** Your function should output the exact secret after as few calls as possible.
