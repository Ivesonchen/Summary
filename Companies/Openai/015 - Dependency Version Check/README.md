# Dependency Version Check

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/6913fa95fa8a311e42671e68/practice?questionId=6913fb43fa8a311e42671e69 |

## Problem

A software company is managing its product releases. They maintain a list of all software versions, sorted in **ascending** chronological order. A new, critical feature was supported in one of these versions, and if a version has the feature, all **subsequent** versions also support it.

You are given this sorted list of version strings, `versions`. Each version string follows the `"MAJOR.MINOR.PATCH"` format (e.g., `"103.3.2"`),  and you must use the provided `VersionChecker` API to identify the first version with the feature.

You are given the `VersionChecker` API:

```java
/* This is a provided API class. */
class VersionChecker {
    /**
     * @param version A version string.
     * @return true if the version is supported, false otherwise.
     */
    public boolean isSupported(String version);
}
```

Implement the `Solution` class:
- `Solution(VersionChecker checker)`
  Initializes your solution with the provided checker API.

- `String findEarliestSupported(List<String> versions)` Find and return the **earliest** version string in the list that is supported, following the rules:
  - You must use the `isSupported` method from `VersionChecker` class to check each version.
  - It is guaranteed that at least one version in the list is supported.
  - Your implementation should **minimize** the number of calls to `isSupported`.

**Constraints:**

  * 1 ≤ `versions.length` ≤ `$$10^5$$`
  * Each version string is in the format `"MAJOR.MINOR.PATCH"`.
  * 0 ≤ `MAJOR`, `MINOR`, `PATCH` ≤ `$$10^5$$`, and no part will have leading zeros.
  * The `versions` list is sorted in ascending order.

**Example:**

> **Input:**
> ["Solution", "findEarliestSupported"]
> ["VersionChecker("103.3.2")", ["101.1.2", "101.1.3", "101.2.1", "102.0.1", "103.3.2", "103.3.3"]]
>
> **Output:**
> [null, "103.3.2"]
>
> **Explanation:**
> - `checker = new VersionChecker("103.3.2")` // Creates a version checker that can determine whether a given version is supported, and the earliest version string is unknown to you.
> - `solution = new Solution(checker);`
> - `solution.findEarliestSupported([["101.1.2", "101.1.3", "101.2.1", "102.0.1", "103.3.2", "103.3.3"]);` // Returns "103.3.2", determined by making a series of `isSupported` calls.
