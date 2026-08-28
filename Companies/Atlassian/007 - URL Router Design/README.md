# URL Router Design

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68fa76eb0fa32e4d82f4fc1a/practice?questionId=68fa7c5e0fa32e4d82f4fc1f |

## Problem

Design a URL router that maps handler function names to registered URL patterns. The router must support **exact path matching** and also allow using the `'*'` wildcard in any segment of a pattern, where `'*'` matches **any single segment** in a query path.

When handling a query, the router should return the handler function name corresponding to the **most specific matching pattern**:

* Prefer the match with the **fewest wildcards**.
* If no pattern matches, return the empty string `""`.

Implement the `UrlRouter` class:

* `UrlRouter()` Initializes an empty URL router.

* `void put(String pattern, String funcName)` Registers the handler function name `funcName` for the pattern `pattern`.
  * Patterns may use the `'*'` wildcard in any segment.  A pattern can have any number of wildcards.
  * If the same `pattern` is registered again, its handler is updated to the latest `funcName`.

* `String get(String url)` Returns the handler function name for the **most specific** registered pattern matching the input `url`.
  * If multiple patterns match, return the one with the **fewest wildcards**.
  * If no pattern matches, return the empty string `""`.

**Constraints:**

* All `url` and pattern values start with `'/'` and consist of one or more segments separated by `'/'`.
* `funcName` is a non-empty string with at most 20 lowercase English letters, and different patterns can use the same `funcName`.
* 1 ≤ total calls to `put` and `get` ≤ 10<sup>4</sup>.

**Example**

> **Input:**
> ["UrlRouter", "put", "put", "put", "put", "get", "get", "get", "get", "get", "get"]
>
> [[], ["/\*", "oneWildcard"], ["/abc/\*", "abcOneWildcard"], ["/abc/*/\*", "abcTwoWildcards"], ["/abc/bcd", "exactMatch"], ["/abc/bcd"], ["/abc/def"], ["/xyz"], ["/abc/def/ghi"], ["/def/ghi"], ["/abc"]]
>
> **Output:**
> [null, null, null, null, null, "exactMatch", "abcOneWildcard", "oneWildcard", "abcTwoWildcards", "", "oneWildcard"]
>
> **Explanation:**
>
> * `UrlRouter router = new UrlRouter();`
> * `router.put("/*", "oneWildcard");`
> * `router.put("/abc/*", "abcOneWildcard");`
> * `router.put("/abc/*/*", "abcTwoWildcards");`
> * `router.put("/abc/bcd", "exactMatch");`
> * `router.get("/abc/bcd");` // Returns "exactMatch". Exact match takes priority over wildcards.
> * `router.get("/abc/def");` // Returns "abcOneWildcard". Matches both `"'/*"` and `"/abc/*"`, but `"/abc/*"` is more specific (same wildcard count, but longer prefix).
> * `router.get("/xyz");` // Returns "oneWildcard". Only `"/*"` matches.
> * `router.get("/abc/def/ghi");` // Returns "abcTwoWildcards". Only `"/abc/*/*"` matches this three-segment path.
> * `router.get("/def/ghi");` // Returns "". 
> * `router.get("/abc");` // Returns "oneWildcard". Only `"/*"` matches.

## Signature

```java
public void put(String pattern, String funcName)
public String get(String url)
```

## Test cases

**Case 1**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/*"
Input:    funcName = "oneWildcard"
Expected: null
# put
Input:    pattern = "/abc/*"
Input:    funcName = "abcOneWildcard"
Expected: null
# put
Input:    pattern = "/abc/*/*"
Input:    funcName = "abcTwoWildcards"
Expected: null
# put
Input:    pattern = "/abc/bcd"
Input:    funcName = "exactMatch"
Expected: null
# get
Input:    url = "/abc/bcd"
Expected: "exactMatch"
# get
Input:    url = "/abc/def"
Expected: "abcOneWildcard"
# get
Input:    url = "/xyz"
Expected: "oneWildcard"
# get
Input:    url = "/abc/def/ghi"
Expected: "abcTwoWildcards"
# get
Input:    url = "/def/ghi"
Expected: ""
# get
Input:    url = "/abc"
Expected: "oneWildcard"
```

**Case 2**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/api/*/data"
Input:    funcName = "wildcardFunc"
Expected: null
# put
Input:    pattern = "/api/v1/data"
Input:    funcName = "exactFunc"
Expected: null
# get
Input:    url = "/api/v1/data"
Expected: "exactFunc"
# get
Input:    url = "/api/v2/data"
Expected: "wildcardFunc"
# get
Input:    url = "/api/v1/info"
Expected: ""
```

**Case 3**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/a/*/c/*/e"
Input:    funcName = "twoWildcards"
Expected: null
# put
Input:    pattern = "/a/b/c/*/e"
Input:    funcName = "oneWildcard"
Expected: null
# put
Input:    pattern = "/a/*/c/d/e"
Input:    funcName = "oneWildcardAlt"
Expected: null
# put
Input:    pattern = "/a/b/c/d/e"
Input:    funcName = "exact"
Expected: null
# get
Input:    url = "/a/b/c/d/e"
Expected: "exact"
# get
Input:    url = "/a/b/c/x/e"
Expected: "oneWildcard"
# get
Input:    url = "/a/x/c/d/e"
Expected: "oneWildcardAlt"
# get
Input:    url = "/a/x/c/y/e"
Expected: "twoWildcards"
# get
Input:    url = "/a/b/c/d/f"
Expected: ""
```

**Case 4**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/product/*/details"
Input:    funcName = "wildcardProduct"
Expected: null
# put
Input:    pattern = "/product/123/details"
Input:    funcName = "exactProduct"
Expected: null
# put
Input:    pattern = "/user/*/profile"
Input:    funcName = "userProfile"
Expected: null
# get
Input:    url = "/product/123/details"
Expected: "exactProduct"
# get
Input:    url = "/product/456/details"
Expected: "wildcardProduct"
# get
Input:    url = "/user/alice/profile"
Expected: "userProfile"
```

**Case 5**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/*"
Input:    funcName = "rootWildcard"
Expected: null
# put
Input:    pattern = "/home"
Input:    funcName = "homeExact"
Expected: null
# put
Input:    pattern = "/*/*"
Input:    funcName = "doubleWildcard"
Expected: null
# put
Input:    pattern = "/api/*"
Input:    funcName = "apiWildcard"
Expected: null
# get
Input:    url = "/home"
Expected: "homeExact"
# get
Input:    url = "/about"
Expected: "rootWildcard"
# get
Input:    url = "/api/v1"
Expected: "apiWildcard"
# get
Input:    url = "/user/profile"
Expected: "doubleWildcard"
```

**Case 6**

```
# UrlRouter
Expected: null
# get
Input:    url = "/any/path"
Expected: ""
```
