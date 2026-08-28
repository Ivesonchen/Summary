# Design Path Key Value Store

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | TRIE, STRING |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/678334c4d0faf7ec64cc3ad7/practice?questionId=678365c4d0faf7ec64cc3ad9 |

## Problem

Implement a hierarchical key-value store where each path follows a directory-like structure (e.g., `/a/b/c`). The store begins with a root path `/`, which always exists with a string value `"root"`. Operations include creating paths under existing parents, setting values on existing paths, retrieving values, and deleting leaf paths only (except the root).

Implement the `PathKeyValueStore` with the specified behaviors:

- `PathKeyValueStore()`: Initialize the hierarchical path key-value store.
- `String create(String path, String value)`: Creates a new key-value pair in the hierarchy.
    - The `path` must have a valid parent path that already exists.
    - The `path` must not already exist.
    - For a successful operation, return the key; otherwise, return an empty string.

- `String set(String path, String value)`: Updates the value associated with an existing path.
    - The `path` must already exist.
    - For a successful operation, return the key; otherwise, return an empty string.

- `String get(String path)`: Retrieves the value associated with the specified `path`.
    - The `path` must already exist.
    - For a successful operation, return the value; otherwise, return an empty string.

- `String remove(String path)`: Removes the specified `path` if it has no children.
    - The `path` must already exist.
    - The `path` must have no children to be removed.
    - The root path `/` cannot be removed.
    - For a successful operation, return the key; otherwise, return an empty string.

**Note:**

1. The root path `/` always exists and its value is initialized to `"root"`.
2. Path keys are case-sensitive and unique.

**Constraints:**
- All path strings are valid and follow the hierarchical format.
- Operations must be optimized for efficiency.

**Example 1:**
> **Input:**
> ["PathKeyValueStore", "create", "create", "create", "get", "create", "set", "get", "remove", "remove", "remove"]
>
> [[], ["/foo", "foo"], ["/foo/bar/quz", "quz"], ["/foo/bar", "bar"], ["/foo/bar"], ["/foo/bar/quz", "quz"], ["/foo/bar", "bar2"], ["/foo/bar"], ["/"], ["/foo"], ["/foo/bar/quz"]]
>
>**Output:**
> [null, "/foo", "", "/foo/bar", "bar", "/foo/bar/quz", "/foo/bar", "bar2", "", "", "/foo/bar/quz"]
>
> **Explanation:**  
> - `PathKeyValueStore store = new PathKeyValueStore();`  
> - `store.create("/foo", "foo");` // Returns "/foo".  
> - `store.create("/foo/bar/quz", "quz");` // Returns "" because parent "/foo/bar" doesn’t exist.
> - `store.create("/foo/bar", "bar");` // Returns "/foo/bar".  
> - `store.get("/foo/bar");` // Returns "bar".  
> - `store.create("/foo/bar/quz", "quz");` // Returns "/foo/bar/quz".  
> - `store.set("/foo/bar", "bar2");` Returns "/foo/bar".  
> - `store.get("/foo/bar");` // Returns "bar2".  
> - `store.remove("/");` // Returns "" because the root cannot be removed.
> - `store.remove("/foo");` // Returns "" because "/foo" is not a leaf path.
> - `store.remove("/foo/bar/quz");` // Returns "/foo/bar/quz".

## Signature

```java
public String create(String path, String value)
public String set(String path, String value)
public String get(String path)
public String remove(String path)
```

## Test cases

**Case 1**

```
# PathKeyValueStore
Expected: null
# create
Input:    path = "/foo"
Input:    value = "foo"
Expected: "/foo"
# create
Input:    path = "/foo/bar/quz"
Input:    value = "quz"
Expected: ""
# create
Input:    path = "/foo/bar"
Input:    value = "bar"
Expected: "/foo/bar"
# get
Input:    path = "/foo/bar"
Expected: "bar"
# create
Input:    path = "/foo/bar/quz"
Input:    value = "quz"
Expected: "/foo/bar/quz"
# set
Input:    path = "/foo/bar"
Input:    value = "bar2"
Expected: "/foo/bar"
# get
Input:    path = "/foo/bar"
Expected: "bar2"
# remove
Input:    path = "/"
Expected: ""
# remove
Input:    path = "/foo"
Expected: ""
# remove
Input:    path = "/foo/bar/quz"
Expected: "/foo/bar/quz"
```

**Case 2**

```
# PathKeyValueStore
Expected: null
# create
Input:    path = "/a"
Input:    value = "a1"
Expected: "/a"
# create
Input:    path = "/a/b"
Input:    value = "b1"
Expected: "/a/b"
# set
Input:    path = "/a/c"
Input:    value = "c1"
Expected: ""
# remove
Input:    path = "/a/b"
Expected: "/a/b"
# get
Input:    path = "/a/b"
Expected: ""
# create
Input:    path = "/a/b"
Input:    value = "b2"
Expected: "/a/b"
# create
Input:    path = "/a/c"
Input:    value = "c2"
Expected: "/a/c"
# set
Input:    path = "/a/b"
Input:    value = "b3"
Expected: "/a/b"
# get
Input:    path = "/a/c"
Expected: "c2"
# get
Input:    path = "/a/b"
Expected: "b3"
```

**Case 3**

```
# PathKeyValueStore
Expected: null
# create
Input:    path = "/x/y/z"
Input:    value = "Z"
Expected: ""
# create
Input:    path = "/x"
Input:    value = "X"
Expected: "/x"
# create
Input:    path = "/x/y"
Input:    value = "Y"
Expected: "/x/y"
# set
Input:    path = "/x"
Input:    value = "NewX"
Expected: "/x"
# get
Input:    path = "/x"
Expected: "NewX"
# remove
Input:    path = "/x/y"
Expected: "/x/y"
# remove
Input:    path = "/x"
Expected: "/x"
# remove
Input:    path = "/"
Expected: ""
# get
Input:    path = "/x"
Expected: ""
# get
Input:    path = "/"
Expected: "root"
```
