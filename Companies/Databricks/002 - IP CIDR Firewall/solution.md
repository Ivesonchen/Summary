# IP CIDR Firewall

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | HARD |
| Topics | BIT_MANIPULATION |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/684baaa84023c4f502877df2/practice?questionId=684bada44023c4f502877df5 |

## Problem

*(This question is a variation of the LeetCode question [751. IP to CIDR](https://leetcode.com/problems/ip-to-cidr/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

An **IP address** is a formatted 32-bit unsigned integer where each group of 8 bits is printed as a decimal number and the dot character `'.'` splits the groups. For example, the binary number `00001111 10001000 11111111 01101011` (spaces added for clarity) formatted as an IP address would be `"15.136.255.107"`.

A **CIDR block** is a format used to denote a specific set of IP addresses. It is a string consisting of a base IP address, followed by a slash, followed by a prefix length `k`. The addresses it covers are all the IPs whose first `k` bits are the same as the base IP address.

Design an IP firewall that determines whether an IPv4 address is allowed or denied based on an ordered list of `"ALLOW"` or `"DENY"` rules. Each rule specifies either a single IP or a CIDR block, and only the **first matching rule** decides the result.

Implement the `IpFirewall` class:
- `IpFirewall(List<List<String>> rules)` Initializes a firewall with the given list of `[action, cidr]` rules in priority order.
  - `action` is either `"ALLOW"` or `"DENY"`.
  - `cidr` is either an IP (e.g., `"1.2.3.4"`) or a network CIDR (e.g., `"192.168.0.0/16"`).

- `boolean allowAccess(String ip)` Returns `true` if the `ip` is allowed by the first rule it matches; otherwise, returns `false`. It is guaranteed that the `ip` will match at least one rule.

**Constrains**
- The given IP or CIDR format in the input is always valid.

**Example**

> **Input:**
> ["IpFirewall", "allowAccess", "allowAccess", "allowAccess", "allowAccess"]
> [[["ALLOW", "192.168.1.100"], ["DENY", "192.168.1.0/24"], ["ALLOW", "192.168.0.0/16"], ["DENY", "0.0.0.0/0"]], ["192.168.1.100"], ["192.168.1.50"], ["192.168.2.10"], ["10.0.0.1"]]
> **Output:**
> [null, true, false, true, false]
> **Explanation:**
>
> * `IpFirewall firewall= new IpFirewall(rules);`
> * `firewall.allowAccess("192.168.1.100");` // Returns true. The first rule (["ALLOW", "192.168.1.100"]) matches the specific IP and allows it.
> * `firewall.allowAccess("192.168.1.50");` // Returns false. The second rule (["DENY", "192.168.1.0/24"]) denies the "/24" subnet.
> * `firewall.allowAccess("192.168.2.10");` // Returns true. The third rule (["ALLOW", "192.168.0.0/16"]) allows the broader "/16" subnet.
> * `firewall.allowAccess("10.0.0.1");` // Returns false. The fourth rule (["DENY", "0.0.0.0/0"]]) is the catch-all "DENY".

## 推荐算法

**按规则顺序比较 IPv4 地址的高位前缀**

把四段地址依次拼成 32 位数。两个地址异或后，高 k 位全为零就说明这 k 位相同。题目要求第一条命中的规则生效，不能先按前缀长度排序。前缀为零时直接命中，避免在 Java 中右移 32 位。

设规则数为 n。IPv4 长度固定，初始化时间和空间均为 O(n)，一次查询最坏时间 O(n)，查询额外空间 O(1)。

## 伪代码

```text
依次读取规则，把动作、地址和前缀长度按原顺序存好
    单个地址的前缀长度按 32 处理
    转换地址时，每读一段就把已有值左移 8 位，再并入这段
查询时把输入地址同样转成 32 位数，顺序检查各条规则
    若前缀长 k 为 0，或两地址异或后无符号右移 32 − k 位得到 0
        立即返回该动作是否为 ALLOW
没有命中则返回假
```

## Solution

```java
import java.util.*;
import java.math.*;

class Rule {
    final boolean allow;
    final int network; // 32-bit network address
    final int prefixLen; // 0 … 32

    Rule(boolean allow, int network, int prefixLen) {
        this.allow = allow;
        this.network = network;
        this.prefixLen = prefixLen;
    }
}

public class IpFirewall {
    private final List<Rule> rules;

    public IpFirewall(List<List<String>> rules) {
        this.rules = new ArrayList<>();
        for (List<String> r : rules) {
            boolean allow = "ALLOW".equals(r.get(0));
            String cidr = r.get(1);
            String ipPart;
            int prefix;
            if (cidr.contains("/")) {
                String[] p = cidr.split("/");
                ipPart = p[0];
                prefix = Integer.parseInt(p[1]);
            } else { // single host → /32
                ipPart = cidr;
                prefix = 32;
            }
            this.rules.add(new Rule(allow, ipToInt(ipPart), prefix));
        }
    }

    public boolean allowAccess(String ip) {
        int ipInt = ipToInt(ip);
        for (Rule rule : rules) {
            // Check if the IP address matches the network prefix up to prefixLen bits
            if (rule.prefixLen == 0 || ((ipInt ^ rule.network) >>> (32 - rule.prefixLen)) == 0) {
                return rule.allow;
            }
        }
        return false;
    }

    private static int ipToInt(String ip) {
        String[] parts = ip.split("\\.");
        int res = 0;
        for (String part : parts)
            res = (res << 8) | Integer.parseInt(part);
        return res;
    }
}
```

## Signature

```java
public boolean allowAccess(String ip)
```

## Test cases

**Case 1**

```
# IpFirewall
Input:    arg0 = [["ALLOW", "192.168.1.100"], ["DENY", "192.168.1.0/24"], ["ALLOW", "192.168.0.0/16"], ["DENY", "0.0.0.0/0"]]
Expected: null
# allowAccess
Input:    ip = "192.168.1.100"
Expected: true
# allowAccess
Input:    ip = "192.168.1.50"
Expected: false
# allowAccess
Input:    ip = "192.168.2.10"
Expected: true
# allowAccess
Input:    ip = "10.0.0.1"
Expected: false
```

**Case 2**

```
# IpFirewall
Input:    arg0 = [["DENY", "10.0.0.0/16"], ["ALLOW", "10.0.1.0/24"], ["DENY", "0.0.0.0/0"]]
Expected: null
# allowAccess
Input:    ip = "10.0.1.50"
Expected: false
# allowAccess
Input:    ip = "10.0.2.10"
Expected: false
# allowAccess
Input:    ip = "192.168.1.1"
Expected: false
```

**Case 3**

```
# IpFirewall
Input:    arg0 = [["ALLOW", "172.16.0.0/12"], ["DENY", "172.20.0.0/16"], ["ALLOW", "172.20.5.0/24"], ["DENY", "0.0.0.0/0"]]
Expected: null
# allowAccess
Input:    ip = "172.18.1.1"
Expected: true
# allowAccess
Input:    ip = "172.20.1.1"
Expected: true
# allowAccess
Input:    ip = "172.20.5.10"
Expected: true
```

**Case 4**

```
# IpFirewall
Input:    arg0 = [["ALLOW", "10.0.0.1"], ["DENY", "10.0.0.0/24"], ["ALLOW", "10.0.0.0/16"], ["DENY", "0.0.0.0/0"], ["ALLOW", "192.168.1.0/24"], ["ALLOW", "172.16.0.0/12"], ["DENY", "8.8.8.8"]]
Expected: null
# allowAccess
Input:    ip = "10.0.0.1"
Expected: true
# allowAccess
Input:    ip = "10.0.0.50"
Expected: false
# allowAccess
Input:    ip = "10.0.1.1"
Expected: true
# allowAccess
Input:    ip = "10.1.0.1"
Expected: false
# allowAccess
Input:    ip = "192.168.1.1"
Expected: false
# allowAccess
Input:    ip = "172.16.1.1"
Expected: false
# allowAccess
Input:    ip = "8.8.8.8"
Expected: false
```

**Case 5**

```
# IpFirewall
Input:    arg0 = [["ALLOW", "0.0.0.0/32"], ["ALLOW", "255.255.255.255"], ["DENY", "127.0.0.1"], ["ALLOW", "192.168.0.0/24"], ["DENY", "0.0.0.0/0"]]
Expected: null
# allowAccess
Input:    ip = "0.0.0.0"
Expected: true
# allowAccess
Input:    ip = "255.255.255.255"
Expected: true
# allowAccess
Input:    ip = "127.0.0.1"
Expected: false
# allowAccess
Input:    ip = "192.168.0.1"
Expected: true
```

**Case 6**

```
# IpFirewall
Input:    arg0 = [["ALLOW", "10.0.0.0/31"], ["DENY", "10.0.0.4/30"], ["ALLOW", "10.0.0.0/8"], ["DENY", "0.0.0.0/0"]]
Expected: null
# allowAccess
Input:    ip = "10.0.0.0"
Expected: true
# allowAccess
Input:    ip = "10.0.0.1"
Expected: true
# allowAccess
Input:    ip = "10.0.0.2"
Expected: true
# allowAccess
Input:    ip = "10.0.0.5"
Expected: false
# allowAccess
Input:    ip = "10.0.0.8"
Expected: true
```
