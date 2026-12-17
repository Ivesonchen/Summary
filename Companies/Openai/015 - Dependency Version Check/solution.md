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

## 推荐算法

**利用支持状态的单调性，二分缩小首个受支持版本的候选区间**

版本列表已经有序，支持状态只会从假变真。至少有一个版本受支持，所以末项可以直接作右边界。中点受支持时仍可能是第一个，必须保留它。只剩一个候选时无需再调用检查器。

设版本数 n，列表可随机访问，版本字段长度有界。最多调用检查器 ⌈log₂ n⌉ 次，时间 O(log(n+1))，额外空间 O(1)。

## 伪代码

```text
保存给定的版本检查器
将左右边界设为列表首尾下标
当左边界小于右边界时，选取向下取整的中点
    用 isSupported 检查中点版本，若支持就把右边界收至中点
    若不支持，把左边界移到中点的下一项
返回两端相遇处的版本原文
```

## Solution

```java
import java.util.*;

class VersionChecker {
    private final String minSupportedVersion;
    private int callCount;

    public VersionChecker(String minSupportedVersion) {
        this.minSupportedVersion = minSupportedVersion;
    }

    public boolean isSupported(String version) {
        callCount++;
        String[] a = version.split("\\.");
        String[] b = minSupportedVersion.split("\\.");
        for (int i = 0; i < 3; i++) {
            int x = Integer.parseInt(a[i]), y = Integer.parseInt(b[i]);
            if (x != y) return x > y;
        }
        return true;
    }

    public int getCallCount() {
        return callCount;
    }
}

class Solution {
    private final VersionChecker checker;

    public Solution(VersionChecker checker) {
        this.checker = checker;
    }

    public String findEarliestSupported(List<String> versions) {
        int left = 0, right = versions.size() - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (checker.isSupported(versions.get(mid))) right = mid;
            else left = mid + 1;
        }
        return versions.get(left);
    }
}
```
