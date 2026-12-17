# Design Access System

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6827eeb4f13ac663af91d7a2/practice?questionId=68377035587136177f847c00 |

## Problem

Advertisers run marketing campaigns that target users in specific geographic regions. These regions form a fixed hierarchy. For example:
- `"World"` contains `"Europe"` and `"US"`.
- `"Europe"` contains `"France"` and `"Germany"`.
- `"France"` contains `"Paris"` and `"Nice"` and so on.

When an advertiser is granted access to a region, they automatically gain permission to all of its subregions. Likewise, revoking access to a region removes permission for that region and every subregion beneath it. You are asked to design a system that efficiently performs these grant and revoke operations for any advertiser and any region in the hierarchy.

Implement the `AccessSystem` class:

* `AccessSystem(String[][] edges)` Initialize the system with is a list of `[<region>, <subregion>]` pairs that define the entire region hierarchy for permission tracking.

* `void grantAccess(String advertiserId, String regionId)`
  Grants **access permission** for the specified advertiser on the given region and its entire subregions. The call is ignored if the region ID is invalid.

* `void revokeAccess(String advertiserId, String regionId)`
  Grants **deny permission** for the specified advertiser on the given region and its entire subregions. The call is ignored if the region ID is invalid.

* `boolean checkAccess(String advertiserId, String regionId)`
  Returns `true` if the advertiser currently has permission to access the given region. Returns `false` for invalid region IDs or advertisers without "access" permission.

**Constrains**
- You may assume the given `advertiserId` in the calls is always valid, but `regionId` may not exist.

**Example**
> **Input:**
><img src="https://res.cloudinary.com/algro/image/upload/v1748550950/production/post/6827eeb4f13ac663af91d7a2/dezq22af8ckxjyafwnpc.png" alt="" height="330" width="450" />
>["AccessSystem", "grantAccess", "checkAccess", "grantAccess", "checkAccess", "checkAccess", "revokeAccess", "checkAccess", "grantAccess", "checkAccess", "revokeAccess", "checkAccess", "checkAccess", "revokeAccess", "checkAccess", "grantAccess", "checkAccess", "checkAccess", "checkAccess"]
>
> [[[["World", "Europe"], ["World", "US"], ["Europe", "France"], ["Europe", "Germany"], ["France", "Paris"], ["France", "Nice"], ["Germany", "Berlin"], ["US", "California"], ["US", "Washington"], ["California", "San Francisco"], ["California", "Los Angeles"]]], ["ad1", "France"], ["ad1", "Paris"], ["ad2", "US"], ["ad2", "California"], ["ad2", "Paris"], ["ad1", "Europe"], ["ad1", "Paris"], ["ad1", "World"], ["ad1", "Berlin"], ["ad1", "US"], ["ad1", "Los Angeles"], ["ad1", "Nice"], ["ad1", "France"], ["ad1", "Nice"], ["ad1", "Paris"], ["ad1", "France"], ["ad1", "Paris"], ["ad2", "California"]]
>
> **Output:**
> [null, null, true, null, true, false, null, false, null, true, null, false, true, null, false, null, false, true, true]
>
> **Explanation:**
> * `AccessSystem sys = new AccessSystem(edges);`
> * `sys.grantAccess("ad1", "France");`
> * `sys.checkAccess("ad1", "Paris");` // Return true. The access permission is inherited from "France".
> * `sys.grantAccess("ad2", "US");`
> * `sys.checkAccess("ad2", "California");` // Return true, The access permission is inherited from "US".
> * `sys.checkAccess("ad2", "Paris");` // Return false, as Paris is not granted accesss
> * `sys.revokeAccess("ad1", "Europe");`
> * `sys.checkAccess("ad1", "Paris");` // Return false, as the access was revoked when the advertiser was revoked to access "Europe".
> * `sys.grantAccess("ad1", "World");`
> * `sys.checkAccess("ad1", "Berlin");` // Return true.
> * `sys.revokeAccess("ad1", "US");`
> * `sys.checkAccess("ad1", "Los Angeles");` // Return false.
> * `sys.checkAccess("ad1", "Nice");` // Return true.
> * `sys.revokeAccess("ad1", "France");`
> * `sys.checkAccess("ad1", "Nice");` // Return false.
> * `sys.grantAccess("ad1", "Paris");`
> * `sys.checkAccess("ad1", "France");` // Return false.
> * `sys.checkAccess("ad1", "Paris");` // Return true.
> * `sys.checkAccess("ad2", "California");` // Return true.

## 推荐算法

**给地区变更编号，沿祖先链查找最后一次有效决定**

地区层级固定为一棵树。能影响某地区的操作只能发生在它自己或祖先上，生效的是其中时间最晚的一次，不一定是最近的祖先。这样更新父地区就不必逐个改写后代，也允许日后重新开放某个子地区。

设地区数 n，树高 h，已记录的广告主与地区组合数 p。按固定标识长度计，建树平均时间 O(n)，授予和撤销平均时间 O(1)，查询平均时间 O(h+1)，存储空间 O(n+p)，建树递归栈空间 O(h+1)。

## 伪代码

```text
从父子关系找出没有父节点的根，向下建树，为每个地区保存父指针和名称索引
授予或撤销时，若地区不存在就忽略
    否则增加全局序号，按广告主和地区覆盖该处的允许或拒绝记录及序号
查询时，若地区无效或该广告主没有记录，返回假
    从目标地区开始逐级走到根，比较这位广告主在各处的记录
    只保留序号最大的一条
仅当找到记录且最后一次决定为允许时返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

class RegionNode {
    String name;
    RegionNode parent;
    Map<String, RegionNode> children;  // child-name → child-node

    RegionNode(String name, RegionNode parent) {
        this.name = name;
        this.parent = parent;
        this.children = new HashMap<>();
    }
}

class Permission {
    boolean allow;
    int time;  // timestamp of last grant/revoke

    Permission(boolean allow, int time) {
        this.allow = allow;
        this.time = time;
    }
}

class AccessSystem {
    private Map<String, RegionNode> regionMap;  // name → node
    private Map<String, Map<RegionNode, Permission>> advertiserPermissions;
    private int timeCounter;

    public AccessSystem(String[][] edges) {
        regionMap = new HashMap<>();
        advertiserPermissions = new HashMap<>();
        timeCounter = 0;

        // build temporary parent→children lists
        Map<String, List<String>> childrenMap = new HashMap<>();
        Set<String> allNodes = new HashSet<>();
        Set<String> hasParent = new HashSet<>();
        for (String[] e : edges) {
            String p = e[0], c = e[1];
            childrenMap.computeIfAbsent(p, k -> new ArrayList<>()).add(c);
            allNodes.add(p);
            allNodes.add(c);
            hasParent.add(c);
        }

        // find root (node without parent)
        String rootName = null;
        for (String node : allNodes) {
            if (!hasParent.contains(node)) {
                rootName = node;
                break;
            }
        }
        // recursively build RegionNode tree
        buildTree(null, rootName, childrenMap);
    }

    private void buildTree(RegionNode parent, String name, Map<String, List<String>> childrenMap) {
        RegionNode node = new RegionNode(name, parent);
        regionMap.put(name, node);
        // recurse into each child
        List<String> children = childrenMap.get(name);
        if (children != null) {
            for (String child : children) {
                buildTree(node, child, childrenMap);
                node.children.put(child, regionMap.get(child));
            }
        }
    }

    public void grantAccess(String advertiserId, String regionId) {
        RegionNode node = regionMap.get(regionId);
        if (node == null) return;
        // ensure advertiser entry exists
        Map<RegionNode, Permission> advertiserMap =
            advertiserPermissions.computeIfAbsent(advertiserId, k -> new HashMap<>());
        timeCounter++;
        // record grant at this region
        advertiserMap.put(node, new Permission(true, timeCounter));
    }

    public void revokeAccess(String advertiserId, String regionId) {
        RegionNode node = regionMap.get(regionId);
        if (node == null) return;
        Map<RegionNode, Permission> advertiserMap =
            advertiserPermissions.computeIfAbsent(advertiserId, k -> new HashMap<>());
        timeCounter++;
        // record revoke at this region
        advertiserMap.put(node, new Permission(false, timeCounter));
    }

    public boolean checkAccess(String advertiserId, String regionId) {
        RegionNode node = regionMap.get(regionId);
        if (node == null) return false;
        Map<RegionNode, Permission> perms = advertiserPermissions.get(advertiserId);
        if (perms == null) return false;
        Permission effective = null;
        // walk up hierarchy to find the latest grant/revoke
        RegionNode current = node;
        while (current != null) {
            Permission p = perms.get(current);
            if (p != null && (effective == null || p.time > effective.time)) {
                effective = p;
            }
            current = current.parent;
        }
        // allow if the most recent permission was a grant
        return effective != null && effective.allow;
    }
}
```

## Signature

```java
public void grantAccess(String advertiserId, String regionId)
public void revokeAccess(String advertiserId, String regionId)
public boolean checkAccess(String advertiserId, String regionId)
```

## Test cases

**Case 1**

```
# AccessSystem
Input:    arg0 = [["World", "Europe"], ["World", "US"], ["Europe", "France"], ["Europe", "Germany"], ["France", "Paris"], ["France", "Nice"], ["Germany", "Berlin"], ["US", "California"], ["US", "Washington"], ["California", "San Francisco"], ["California", "Los Angeles"]]
Expected: null
# grantAccess
Input:    advertiserId = "ad1"
Input:    regionId = "France"
Expected: null
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Paris"
Expected: true
# grantAccess
Input:    advertiserId = "ad2"
Input:    regionId = "US"
Expected: null
# checkAccess
Input:    advertiserId = "ad2"
Input:    regionId = "California"
Expected: true
# checkAccess
Input:    advertiserId = "ad2"
Input:    regionId = "Paris"
Expected: false
# revokeAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Europe"
Expected: null
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Paris"
Expected: false
# grantAccess
Input:    advertiserId = "ad1"
Input:    regionId = "World"
Expected: null
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Berlin"
Expected: true
# revokeAccess
Input:    advertiserId = "ad1"
Input:    regionId = "US"
Expected: null
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Los Angeles"
Expected: false
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Nice"
Expected: true
# revokeAccess
Input:    advertiserId = "ad1"
Input:    regionId = "France"
Expected: null
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Nice"
Expected: false
# grantAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Paris"
Expected: null
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "France"
Expected: false
# checkAccess
Input:    advertiserId = "ad1"
Input:    regionId = "Paris"
Expected: true
# checkAccess
Input:    advertiserId = "ad2"
Input:    regionId = "California"
Expected: true
```

**Case 2**

```
# AccessSystem
Input:    arg0 = [["Root", "A"], ["A", "A1"], ["Root", "B"], ["B", "B1"]]
Expected: null
# grantAccess
Input:    advertiserId = "adv"
Input:    regionId = "Root"
Expected: null
# checkAccess
Input:    advertiserId = "adv"
Input:    regionId = "B1"
Expected: true
# revokeAccess
Input:    advertiserId = "adv"
Input:    regionId = "A"
Expected: null
# checkAccess
Input:    advertiserId = "adv"
Input:    regionId = "A1"
Expected: false
# checkAccess
Input:    advertiserId = "adv"
Input:    regionId = "B1"
Expected: true
# checkAccess
Input:    advertiserId = "adv"
Input:    regionId = "B"
Expected: true
# revokeAccess
Input:    advertiserId = "adv"
Input:    regionId = "Root"
Expected: null
# checkAccess
Input:    advertiserId = "adv"
Input:    regionId = "B"
Expected: false
# grantAccess
Input:    advertiserId = "adv"
Input:    regionId = "A1"
Expected: null
# checkAccess
Input:    advertiserId = "adv"
Input:    regionId = "A"
Expected: false
```

**Case 3**

```
# AccessSystem
Input:    arg0 = [["World", "Asia"], ["Asia", "China"], ["China", "Beijing"], ["World", "Africa"], ["Africa", "Egypt"], ["World", "Americas"], ["Americas", "Canada"], ["Canada", "Toronto"]]
Expected: null
# grantAccess
Input:    advertiserId = "x"
Input:    regionId = "World"
Expected: null
# checkAccess
Input:    advertiserId = "x"
Input:    regionId = "Egypt"
Expected: true
# revokeAccess
Input:    advertiserId = "x"
Input:    regionId = "World"
Expected: null
# grantAccess
Input:    advertiserId = "x"
Input:    regionId = "China"
Expected: null
# checkAccess
Input:    advertiserId = "x"
Input:    regionId = "Beijing"
Expected: true
# checkAccess
Input:    advertiserId = "x"
Input:    regionId = "Egypt"
Expected: false
# revokeAccess
Input:    advertiserId = "x"
Input:    regionId = "China"
Expected: null
# grantAccess
Input:    advertiserId = "x"
Input:    regionId = "Beijing"
Expected: null
# checkAccess
Input:    advertiserId = "x"
Input:    regionId = "China"
Expected: false
# checkAccess
Input:    advertiserId = "x"
Input:    regionId = "Beijing"
Expected: true
```
