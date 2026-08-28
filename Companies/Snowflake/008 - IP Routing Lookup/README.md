# IP Routing Lookup

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | HARD |
| Topics | TRIE, BIT_MANIPULATION |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/687eda1bcdb08328ca5a8482/practice?questionId=687eda22cdb08328ca5a8483 |

## Problem

An **IP address** is a formatted 32-bit unsigned integer where each group of 8 bits is printed as a decimal number and the dot character `'.'` splits the groups.

* For example, the binary number `11000000 10101000 00000001 01111011` (spaces added for clarity) formatted as an IP address would be `"192.168.1.123"`.

A **CIDR block** is a format used to denote a specific set of IP addresses. It is a string consisting of a base IP address, followed by a slash, followed by a prefix length *k*. The addresses it covers are all the IPs whose **first k bits** are the same as the base IP address.

* For example, `"192.168.1.0/24"` is a CIDR block with a prefix length of *24*. Any IP address whose binary representation matches `11000000 10101000 00000001 xxxxxxxx`, where *x* can be either `0` or `1`, is in the set covered by the CIDR block.

You are given a list of routing entries, where each entry is represented as a pair (`prefix`, `nextHop`):

* `prefix` is a string containing an IPv4 address and subnet mask in CIDR notation (for example, `"192.168.1.0/24"`).
* `nextHop` is a string representing the destination URL for that prefix.

You are also given a list of queries, where each `query` is a string representing an IPv4 address (for example, `"192.168.1.123"`).

For each `query`, determine the corresponding `nextHop` value by matching it to the **longest routing prefix** that contains it. If no prefix matches the query IP, return an empty string `""` for that query.

Return a list of `nextHop` strings for the queries, in the order of the queries.

**Constraints:**

* 1 ≤ `routes.length`, `queries.length` ≤ `$$10^5$$`
* Each `prefix` is a valid IPv4 address with a subnet mask in CIDR notation (`"a.b.c.d/x"`, `0 ≤ x ≤ 32`).
* Each `nextHop` and `query` is a non-empty string.
* All IP addresses are valid IPv4 addresses.

**Example 1:**
> **Input:** routes = \[\["10.0.0.0/8", "a.com"], \["10.1.0.0/16", "b.com"], \["10.1.2.0/24", "c.com"]], queries = \["10.1.2.7", "10.2.3.4", "192.168.1.1"]
> **Output:** \["c.com", "a.com", ""]
> **Explanation:**
> - "10.1.2.7" is covered by all three prefixes, but "10.1.2.0/24" is the longest routing prefix that matches, so "c.com" is returned.
> - "10.2.3.4" matches only "10.0.0.0/8", so "a.com" is returned.
> - "192.168.1.1" does not match any prefix.

**Example 2:**
> **Input:** routes = \[\["192.168.1.0/24", "url1.com"], \["192.168.0.0/16", "url2.com"]], queries = \["192.168.1.123", "192.168.2.10"]
> **Output:** \["url1.com", "url2.com"]

**Example 3:**
> **Input:** routes = \[\["0.0.0.0/0", "default.com"], \["10.0.0.0/8", "corporate.com"], \["10.1.1.0/24", "subnet.com"], \["10.1.1.100/30", "server\_farm.com"], \["10.1.1.101/32", "critical\_server.com"]], queries = \["10.1.1.101", "10.1.1.100", "10.1.1.104", "10.2.0.1", "8.8.8.8"]
> **Output:** \["critical\_server.com", "server\_farm.com", "subnet.com", "corporate.com", "default.com"]

## Signature

```java
public List<String> routeLookup(String[][] routes, String[] queries)
```

## Test cases

**Case 1**

```
Input:    routes = [["10.0.0.0/8", "a.com"], ["10.1.0.0/16", "b.com"], ["10.1.2.0/24", "c.com"]]
Input:    queries = ["10.1.2.7", "10.2.3.4", "192.168.1.1"]
Expected: ["c.com", "a.com", ""]
```

**Case 2**

```
Input:    routes = [["192.168.1.0/24", "url1.com"], ["192.168.0.0/16", "url2.com"]]
Input:    queries = ["192.168.1.123", "192.168.2.10"]
Expected: ["url1.com", "url2.com"]
```

**Case 3**

```
Input:    routes = [["0.0.0.0/0", "default.com"], ["10.0.0.0/8", "corporate.com"], ["10.1.1.0/24", "subnet.com"], ["10.1.1.100/30", "server_farm.com"], ["10.1.1.101/32", "critical_server.com"]]
Input:    queries = ["10.1.1.101", "10.1.1.100", "10.1.1.104", "10.2.0.1", "8.8.8.8"]
Expected: ["critical_server.com", "server_farm.com", "subnet.com", "corporate.com", "default.com"]
```

**Case 4**

```
Input:    routes = [["192.168.1.0/24", "net_main.com"], ["192.168.1.0/25", "net_first_half.com"], ["192.168.1.128/25", "net_second_half.com"], ["192.168.1.240/28", "net_sixteenth.com"], ["192.168.1.254/31", "redundant_pair.com"], ["192.168.0.0/23", "supernet.com"]]
Input:    queries = ["192.168.1.0", "192.168.1.127", "192.168.1.128", "192.168.1.240", "192.168.1.254", "192.168.1.255", "192.168.0.1"]
Expected: ["net_first_half.com", "net_first_half.com", "net_second_half.com", "net_sixteenth.com", "redundant_pair.com", "redundant_pair.com", "supernet.com"]
```

**Case 5**

```
Input:    routes = [["0.0.0.0/1", "zero_half.com"], ["128.0.0.0/1", "one_half.com"], ["64.0.0.0/2", "quarter_two.com"], ["128.0.0.0/9", "bit_pattern.com"], ["1.1.1.0/24", "dns_net.com"], ["169.254.0.0/16", "link_local.com"]]
Input:    queries = ["0.0.0.1", "64.0.0.1", "127.255.255.255", "128.0.0.1", "128.1.0.1", "1.1.1.1", "169.254.1.1", "192.0.2.1"]
Expected: ["zero_half.com", "quarter_two.com", "quarter_two.com", "bit_pattern.com", "bit_pattern.com", "dns_net.com", "link_local.com", "one_half.com"]
```
