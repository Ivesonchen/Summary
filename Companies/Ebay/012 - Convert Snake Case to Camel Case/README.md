# Convert Snake Case to Camel Case

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/69e91b59fbaf3da641828611/practice?questionId=69e926affbaf3da641828639 |

## Problem

Your team is migrating a codebase where a coworker used snake case naming (e.g., `"my_counter"`), but your company's convention requires lower camel case (e.g., `"myCounter"`).

Given a source code string `src`, return the string with **all** snake case occurrences converted to lower camel case. You are not restricted to variable names. Replace **all** instances of snake case found anywhere in the string.

- Words are separated by **single** underscores and should be converted to lower camel case format.
- Variable names may start with one or more underscores, and these should be preserved. For example, `"__the_variable"` should become `"__theVariable"`. 
- Variable names may end with trailing underscores, and these should be preserved. For example, `"the_variable__"` should become `"theVariable__"`.
- All snake case segments consist of lowercase English letters, with only one `"_"` between words within a segment.

**Constraints:**

- 0 ≤ `src.length` ≤10<sup>5</sup>

**Example 1:**
> **Input:** src = "This is the doc_string for __secret_fun"
> **Output:** "This is the docString for __secretFun"
> **Explanation:** The string contains two snake case segments. `"doc_string"` is converted to `"docString"` by removing the underscore and capitalizing the following letter. `"__secret_fun"` has two leading underscores that are preserved; the body `"secret_fun"` becomes `"secretFun"`, yielding `"__secretFun"`.

**Example 2:**
> **Input:** src = "int my_counter = get_user_id(\_\_secret_value__);"
> **Output:** "int myCounter = getUserId(\_\_secretValue__);"

**Example 3:**
> **Input:** src = "// parse_http_response and store in \_\_cache_key__ after retry_count"
> **Output:** "// parseHttpResponse and store in \_\_cacheKey__ after retryCount"

## Signature

```java
public String solution(String src)
```

## Test cases

**Case 1**

```
Input:    src = "This is the doc_string for __secret_fun"
Expected: "This is the docString for __secretFun"
```

**Case 2**

```
Input:    src = "int my_counter = get_user_id(__secret_value__);"
Expected: "int myCounter = getUserId(__secretValue__);"
```

**Case 3**

```
Input:    src = "// parse_http_response and store in __cache_key__ after retry_count"
Expected: "// parseHttpResponse and store in __cacheKey__ after retryCount"
```

**Case 4**

```
Input:    src = "__very_long_private_variable__ = old_config_value + new_config_value;"
Expected: "__veryLongPrivateVariable__ = oldConfigValue + newConfigValue;"
```

**Case 5**

```
Input:    src = "keep __hello__ and a__b and _ alone, but convert good_name and _private_value_"
Expected: "keep __hello__ and a__b and _ alone, but convert goodName and _privateValue_"
```

**Case 6**

```
Input:    src = "obj.set_user_name(user_profile.get_full_name(), default_user_id);"
Expected: "obj.setUserName(userProfile.getFullName(), defaultUserId);"
```

**Case 7**

```
Input:    src = "user_ID should stay, version_2_value should partially stay, but user_id_value converts"
Expected: "user_ID should stay, version_2_value should partially stay, but userIdValue converts"
```

**Case 8**

```
Input:    src = "if (__old_name__ != new_name) { update_user_record(__old_name__, new_name__); log_event_name(); }"
Expected: "if (__oldName__ != newName) { updateUserRecord(__oldName__, newName__); logEventName(); }"
```
