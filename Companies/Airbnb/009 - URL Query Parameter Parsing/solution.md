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

## 推荐算法

**先按原始分隔符切分，再解码并按键归组**

编码后的 & 和 = 属于内容，不一定是参数的边界。先切分再还原字符，就不会拆错键值。一个键可能出现多次，读入时统一保存列表，最后再决定是否简化为单值。

设 URL 长 n，平均时间 O(n)，空间 O(n)，包括解码后的键和值。

## 伪代码

```text
找到第一个问号，若其后没有查询串就返回空映射
按 & 切分查询串并忽略空片段
    若有等号，仅在第一个等号处拆开；没有等号则把值设为真
    在键和字符串值中把 %26 与 %3D 还原为对应字符
    把值追加到该键的列表，保留输入顺序
每个键只有一个值时取出单值，否则保留列表，返回映射
```

## Solution

```java
import java.util.*;

public class Solution {
    public Map<String, Object> parseUrl(String url) {
        int idx = url.indexOf('?');
        if (idx == -1 || idx == url.length() - 1) {
            return new HashMap<>();
        }

        String queryString = url.substring(idx + 1);
        Map<String, List<Object>> map = new HashMap<>();

        String[] params = queryString.split("&");
        for (String param : params) {
            if (param.isEmpty())
                continue;

            String key;
            Object value;

            if (param.contains("=")) {
                // Key-value pair
                int equalIndex = param.indexOf('=');
                key = param.substring(0, equalIndex);
                String valueStr = param.substring(equalIndex + 1);

                // Decode special characters
                key = decode(key);
                value = decode(valueStr);
            } else {
                // Key without value
                key = decode(param);
                value = true;
            }

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(value);
        }

        // Convert to final result format
        Map<String, Object> result = new HashMap<>();
        for (Map.Entry<String, List<Object>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<Object> values = entry.getValue();

            if (values.size() == 1) {
                result.put(key, values.get(0));
            } else {
                result.put(key, values);
            }
        }

        return result;
    }

    // Decode special characters
    private String decode(String str) {
        return str.replace("%26", "&").replace("%3D", "=");
    }

    public static void main(String[] args) {
        Map<String, Object> res1 = (new Solution())
                .parseUrl("http://example.com/api?year=100&type=action&type%26view=scifi");
        System.out.println(res1); // Expected: {"type&view": "scifi", "year": "100", "type": "action"}

        Map<String, Object> res2 = (new Solution()).parseUrl("http://example.com/api?book");
        System.out.println(res2); // Expected: {"book": true}

        Map<String, Object> res3 = (new Solution()).parseUrl("http://example.com/api?type=scifi&type=action");
        System.out.println(res3); // Expected: {"type": ["scifi", "action"]}

        Map<String, Object> res4 = (new Solution())
                .parseUrl("http://example.com/api?type%26view=scifi&area%3Dcity=action");
        System.out.println(res4); // Expected: {"type&view": "scifi", "area": "city=action"}

        Map<String, Object> res5 = (new Solution()).parseUrl("http://example.com/api?key&key=value1&key=value2");
        System.out.println(res5); // Expected: {"key": [true, "value1", "value2"]}

        Map<String, Object> res6 = (new Solution()).parseUrl(
                "http://api.example.com/search?q=java%26python&category=tech&q=coding&standalone&category=programming");
        System.out.println(res6); // Expected: {"q": ["java&python", "coding"], "category": ["tech",
                                  // "programming"], "standalone": true}

        Map<String, Object> res7 = (new Solution()).parseUrl("http://example.com/api");
        System.out.println(res7); // Expected: {}

        Map<String, Object> res8 = (new Solution()).parseUrl("http://example.com/api?");
        System.out.println(res8); // Expected: {}
    }
}
```
