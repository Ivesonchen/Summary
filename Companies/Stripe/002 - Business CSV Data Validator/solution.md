# Business CSV Data Validator

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | STRING, SIMULATION |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/696fea94b7afade5b30a39c4/practice?questionId=696feb8db7afade5b30a39ca |

## Problem

You are developing a data ingestion component for a large-scale analytics platform. The platform receives raw data in a simplified CSV format, where each line represents a record with specific attributes. Before storage or analysis, all incoming data must be strictly validated to maintain data quality and comply with business requirements.

The system provides three inputs:

1. `data`: A list of strings, with each string representing a row in a CSV table containing `n` rows and 6 columns per row. Each row follows the format `"col1,col2,col3,col4,col5,col6"`, and the first row is always the header.
2. `forbiddenWords`: A list of strings containing words that are **prohibited** in specific fields.
3. `ignoreWords`: A list of strings consisting of common words (stop words) that should be **ignored** only during cross-column content comparison.

For each data row (excluding the header), determine whether it is `"VALID"` or `"INVALID"` by applying the following four rules in order:

* **`RULE_1`: Schema & Completeness**.
  Every column value must be **non-empty** after trimming any leading or trailing whitespace.

* **`RULE_2`: Column 5 Length Check**.
  The 5th column (`col5`), once trimmed, must have a length between **5 and 31 characters** (inclusive).

* **`RULE_3`: Forbidden Words in Column 2**.
  The 2nd column (`col2`) must not contain any word from `forbiddenWords`.

  * Matching is case-insensitive.
  * Words are defined as tokens separated by whitespace.

* **`RULE_4`: Cross-Column Word Match**.
  A **valid word** is a lowercase word not found in `ignoreWords`. The row meets this rule only if **at least 50%** of valid words in `col2` are also present as valid words in either `col4` or `col5`.

  * If `col2` has zero valid words, the row is **invalid**.
  * Repeated valid words in `col2` are only counted once for percentage calculation.

If a row satisfies all rules, label it as `"VALID"`. If it fails any rule, label it as `"INVALID: RULE_X"`, where `X` is the number of the **first** failed rule. Return a list of validation results of length `n - 1` (excluding the header), with each result corresponding to a data row.

**Constraints:**

* `$$1$$` ≤ `data.length` ≤ `$$10^4$$`
* `data[i]` consists of ASCII characters.
* `forbiddenWords` and `ignoreWords` can contain up to `$$10^3$$` elements.
*  Fields are separated strictly by a single comma (`','`).
*  There is no support for quotes or escape characters.
* Commas will never appear as part of the content within a field.

**Example 1:**

> **Input:** data = ["col1,col2,col3,col4,col5,col6",
>                "id1,Land Water,c,d,land water llc,f",
>                "id2,Good Company,c,d,land water,f",
>                "id3,Apple banana,c,d,banana orange,f",
>                "id4, ,c,d,hello world,f",
>                "id5,LLC Inc,c,d,something real,f",
>                "id6,blue sky ocean,c,d,green yellow pink,f",
>                "id7,Best Group,c,d,hello group,f",
>                "id8,land water,c,d,land,f"],
> forbiddenWords = ["company", "firm", "co.", "corporation", "group"],
> ignoreWords = ["llc", "inc"]
> **Output:** ["VALID", "INVALID:RULE_3", "VALID", "INVALID:RULE_1", "INVALID:RULE_4", "INVALID:RULE_4", "INVALID:RULE_3", "INVALID:RULE_2"]
> **Explanation:** All violations are listed below:
> * Row 2: `col2` violates "RULE_3" as it contains `forbiddenWords` "Company". It violates "RULE_3".
> * Row 4: `col2` violates "RULE_1" as it contains only whitespace.
> * Row 5: `col2` violates "RULE_4" as both words are in `ignoreWords`.
> * Row 6: `col2` violates "RULE_4" as words ("blue", "sky", "ocean") do not appear in `col4` or `col5`.
> * Row 8: `col5` violates "RULE_2"as its length is 4.
>

**Example 2:**

> **Input:** data = ["col1,col2,col3,col4,col5,col6",
>                "id1,hello world,c,d,hello there,f"],
> forbiddenWords = ["bad", "wrong"],
ignoreWords = []
> **Output:** ["VALID"]

**Example 3:**

> **Input:** data = ["col1,col2,col3,col4,col5,col6",
>                "id1,good name,c,d,test,f"],
> forbiddenWords = [],
ignoreWords = []
> **Output:** ["INVALID:RULE_2"]

## 推荐算法

**按优先级逐行校验，用集合计算不同词的覆盖率**

一次只报最早失败的规则。停用词仍要接受禁词检查，只有计算覆盖率时才能删掉。第二列每个不同的有效词只投一票，分母非零且命中数的两倍不小于分母就通过。错误串按示例在冒号后不加空格。

数据与两个词表共 L 个字符，词表占 D 个字符，最长行长 w，有 n 行。平均时间 O(L)，含输出空间 O(D + w + n)。

## 伪代码

```text
去除词表项两端空白并转小写，分别建立禁词集和停用词集
跳过表头，按输入顺序检查各行，任一规则失败就记录 INVALID:RULE_编号 并换行
    按逗号切分并保留末尾空列，列数不是 6 或任一列去空白后为空则报规则 1
    修剪后第五列长度不在闭区间 [5, 31] 则报规则 2
    第二列转小写并按空白分词，若有完整词命中禁词集则报规则 3
    分别取第二列和第四、五列合并后的不重复小写词，去掉停用词，记为 A 和 B
    若 A 为空或 2 × |A ∩ B| < |A| 则报规则 4，否则记录 VALID
返回各数据行的判定列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> validateDatasetRows(List<String> data, List<String> forbiddenWords,
                                            List<String> ignoreWords) {
        List<String> result = new ArrayList<>();
        if (data == null || data.size() <= 1) return result;
        Set<String> forbidden = normalize(forbiddenWords);
        Set<String> ignored = normalize(ignoreWords);
        for (int i = 1; i < data.size(); i++) {
            result.add(validate(data.get(i), forbidden, ignored));
        }
        return result;
    }

    private Set<String> normalize(List<String> words) {
        Set<String> result = new HashSet<>();
        if (words != null) {
            for (String word : words) {
                if (word != null) result.add(word.trim().toLowerCase(Locale.ROOT));
            }
        }
        return result;
    }

    private Set<String> words(String field) {
        return new HashSet<>(Arrays.asList(field.toLowerCase(Locale.ROOT).split("\\s+")));
    }

    private String validate(String row, Set<String> forbidden, Set<String> ignored) {
        String[] fields = row.split(",", -1);
        if (fields.length != 6) return "INVALID:RULE_1";
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
            if (fields[i].isEmpty()) return "INVALID:RULE_1";
        }
        int len = fields[4].length();
        if (len < 5 || len > 31) return "INVALID:RULE_2";
        Set<String> source = words(fields[1]);
        for (String word : source) {
            if (forbidden.contains(word)) return "INVALID:RULE_3";
        }
        source.removeIf(ignored::contains);
        if (source.isEmpty()) return "INVALID:RULE_4";
        Set<String> other = words(fields[3]);
        other.addAll(words(fields[4]));
        other.removeIf(ignored::contains);
        int matches = 0;
        for (String word : source) {
            if (other.contains(word)) matches++;
        }
        return matches * 2 >= source.size() ? "VALID" : "INVALID:RULE_4";
    }
}
```

## Signature

```java
public List<String> validateDatasetRows(List<String> data, List<String> forbiddenWords, List<String> ignoreWords)
```

## Test cases

**Case 1**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,Land Water,c,d,land water llc,f", "id2,Good Company,c,d,land water,f", "id3,Apple banana,c,d,banana orange,f", "id4, ,c,d,hello world,f", "id5,LLC Inc,c,d,something real,f", "id6,blue sky ocean,c,d,green yellow pink,f", "id7,Best Group,c,d,hello group,f", "id8,land water,c,d,land,f"]
Input:    forbiddenWords = ["company", "firm", "co.", "corporation", "group"]
Input:    ignoreWords = ["llc", "inc"]
Expected: ["VALID", "INVALID:RULE_3", "VALID", "INVALID:RULE_1", "INVALID:RULE_4", "INVALID:RULE_4", "INVALID:RULE_3", "INVALID:RULE_2"]
```

**Case 2**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,hello world,c,d,hello there,f"]
Input:    forbiddenWords = ["bad", "wrong"]
Input:    ignoreWords = []
Expected: ["VALID"]
```

**Case 3**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,good name,c,d,test,f"]
Input:    forbiddenWords = []
Input:    ignoreWords = []
Expected: ["INVALID:RULE_2"]
```

**Case 4**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,Best FIRM ever,c,d,best ever things,f"]
Input:    forbiddenWords = ["firm", "company"]
Input:    ignoreWords = []
Expected: ["INVALID:RULE_3"]
```

**Case 5**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,name,c,d,valid length,f,extra"]
Input:    forbiddenWords = []
Input:    ignoreWords = []
Expected: ["INVALID:RULE_1"]
```

**Case 6**

```
Input:    data = ["col1,col2,col3,col4,col5,col6"]
Input:    forbiddenWords = []
Input:    ignoreWords = []
Expected: []
```

**Case 7**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,tech solutions,c,d,tech support company,f", "id2,ocean blue,c,d,green forest land,f", "id3,Great co. name,c,d,great naming system,f", "id4,quality services,c,d,quality excellent services,f", "id5,abc xyz,c,d,this is a very long column textx,f", "id6,final test,c,d,final testing,"]
Input:    forbiddenWords = ["co.", "firm"]
Input:    ignoreWords = ["the", "a"]
Expected: ["VALID", "INVALID:RULE_4", "INVALID:RULE_3", "VALID", "INVALID:RULE_2", "INVALID:RULE_1"]
```

**Case 8**

```
Input:    data = ["col1,col2,col3,col4,col5,col6", "id1,alpha LLC beta,c,d,alpha INC,f", "id2,red green blue,c,d,red orange purple,f", "id3,sun moon star,c,d,moon star galaxy,f", "id4,ACME Corporation,c,d,acme corp systems,f", "id5,ok words, ,d,hello world,f", "id6,some name,c,d,123456789012345678901234567890123,f", "id7,llc alpha,c,d,llc inc,f"]
Input:    forbiddenWords = ["company", "firm", "co.", "corporation", "group"]
Input:    ignoreWords = ["llc", "inc", "the", "a"]
Expected: ["VALID", "INVALID:RULE_4", "VALID", "INVALID:RULE_3", "INVALID:RULE_1", "INVALID:RULE_2", "INVALID:RULE_4"]
```
