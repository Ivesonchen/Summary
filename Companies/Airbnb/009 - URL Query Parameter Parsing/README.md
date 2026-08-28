# URL Query Parameter Parsing

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68e02904846fd9cdeb438e4d/practice?questionId=68e02ab4846fd9cdeb438e4e |

## Problem

A web service receives HTTP GET requests where the URL may include a **query string**, which is the part after the first question mark `'?'`. Your task is to parse the query parameters and return a mapping of keys to their values.

Parse the query string according to the following rules:

1. **Key-Value Extraction:**
    - For each `key=value` pair, include `key: value` in the result.
      * For example, the query string `"year=100&type=action"` should produce `{"year": "100", "type": "action"}`. 
    - If a key appears **without a value** (i.e., `"...?key"`), its value is the boolean `true`.
      * For example, the query string `"book"` should produce `{"book": true}`.
    - If a key appears multiple times, aggregate its values into a list (in the order of the value present)
      * For example, the query string `"type=scifi&type=action"` should produce `{"type": ["action", "scifi"]}`.
      * For another example, `"key&key=value1&key=value2"` should produce `{"key": ["value2", "value1", true]}`.

2. **Special Characters (For simplify, only consider these two special characters now):**
    - Replace `"%26"` with `'&'`, and `"%3D"` with `'='` in both keys and values.
      * For example, the query string `"type%26view=scifi&area%3Dcity=action"` should produce `{"type&view": "scifi", "area=city": "action"}`.

Return the parsed result as a map (dictionary), where keys are strings and values are either:

- a string,
- a boolean (`true`), or
- a list of strings.

If the URL contains no query string or the query string is empty, return an empty map.

**Constraints:**

* The input string `url` always represents a valid URL.
* The query string, if present, never contains malformed parameters.
* The total length of `url` ≤ 10⁴.
* The total number of parameters in the query string ≤ 500.

**Example 1:**

> **Input:** url = "http://example.com/api?year=100&type=action&type%26view=scifi"
> **Output:** {"type&view": "scifi", "year": "100", "type": "action"}
> **Explanation:** The query string is "year=100&type=action&type%26view=scifi", which is parsed as:
>
> - "year=100" => key "year", value "100".
> - "type=action" => key "type", value "action".
> - "type%26view=scifi" => key "type&view" (after decoding), value "scifi".
> 

**Example 2:**

> **Input:** url = "http://example.com/api?book"
> **Output:** {"book": true}

**Example 3:**

> **Input:** url = "http://example.com/api?type=scifi&type=action"
> **Output:** {"type": ["scifi", "action"]}
