# Find Camera Admin User

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | GRAPH, BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a0b5e85c84b6e8a3be18bba/practice?questionId=6a0b5e8dc84b6e8a3be18bbb |

## Problem

Your organization uses a security camera system managed through a permissions dataset. Each permission entry is a triple describing a relationship between two entities: `(entityId, relationship, objectId)`. There are four possible relationships:

- `(user, "cameraOwner", camera)`: the user directly owns the camera.
- `(user, "groupMember", group)`: the user belongs to the group.
- `(group, "cameraOwner", camera)`: the group owns the camera and grants access to users who belong to this group, directly or indirectly.
- `(group, "groupMember", group)`: the first group is nested inside the second, inheriting its permissions. Group-membership relationships contain no cycles.

The set of cameras in the system consists of all `objectId` values from `"cameraOwner"` entries. A user has access to a camera if the user directly owns it, or if the user belongs to a group that owns it (directly or through nested group membership). Group nesting may be arbitrarily deep, and a user may belong to multiple groups.

Exactly one user in the organization is the **admin user**, who has access to **every** camera in the system. Given `permissions`, return the ID of the admin user.

**Constraints:**

- 1 ≤ `permissions.length` ≤ 10<sup>5</sup>
- `permissions[i].length` = 3
- 1 ≤ `permissions[i][j].length` ≤ 50
- User IDs begin with `"user"`, group IDs begin with `"group"`, and camera IDs begin with `"camera"`.
- Exactly one Admin user is guaranteed to exist.

**Example 1:**
> **Input:** permissions = [["user1", "cameraOwner", "camera1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user1", "groupMember", "group1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group1", "cameraOwner", "camera2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group1", "groupMember", "group2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group2", "cameraOwner", "camera3"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user2", "cameraOwner", "camera3"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user2", "groupMember", "group1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user3", "groupMember", "group2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user3", "cameraOwner", "camera1"]]
> **Output:** "user1"
> **Explanation:** The camera universe is {camera1, camera2, camera3}. "user1" owns "camera1" directly, accesses "camera2" through "group1", and accesses "camera3" through "group1" to "group2", covering all three. "user2" misses "camera1"; "user3" misses "camera2" Only "user1" is the admin.

**Example 2:**
> **Input:** permissions = [["user1", "cameraOwner", "camera1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user1", "groupMember", "group1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group1", "groupMember", "group2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group2", "cameraOwner", "camera2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group2", "groupMember", "group3"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group3", "cameraOwner", "camera3"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user2", "cameraOwner", "camera1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user2", "cameraOwner", "camera2"]]
> **Output:** "user1"

**Example 3:**
> **Input:** permissions = [["user1", "groupMember", "group1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user1", "groupMember", "group2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group1", "cameraOwner", "camera1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group2", "cameraOwner", "camera2"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["group2", "cameraOwner", "camera3"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user2", "groupMember", "group1"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["user2", "cameraOwner", "camera2"]]
> **Output:** "user1"

## 推荐算法

**沿成员关系向上广搜，合并直接和继承的所有权**

用户只能继承自己所属组及其上层组的权限，不能沿成员关系向下借用其他用户的权限。对每个用户独立遍历可达实体，按集合合并相机编号，就不会把多条路径带来的同一台相机重复计算。

有 p 条关系、u 个用户，编号长度有界。索引构建平均时间 O(p)，每名用户最多扫描 O(p) 条关系，总时间上界 O(p + up)，空间 O(p)。

## 伪代码

```text
从全部 cameraOwner 关系收集相机全集，并按实体记录直接拥有的相机
将 groupMember 关系记为从成员到上级组的有向边
逐一检查关系左侧以 user 开头的实体
    为本用户新建访问集合和相机集合，把用户标记并入队
    反复出队，将该实体直接拥有的相机加入集合
        对每个未访问的上级组，标记后入队
    若得到的相机集合与全集相等，立即返回该用户编号
题设保证唯一解，若遍历后仍未找到则返回 null
```

## Solution

```java
import java.util.*;

class Solution {
    public String findAdminUser(String[][] permissions) {
        Set<String> allCameras = new HashSet<>();
        Map<String, Set<String>> ownedCameras = new HashMap<>();
        Map<String, Set<String>> parentGroups = new HashMap<>();
        Set<String> entities = new HashSet<>();

        for (String[] entry : permissions) {
            String entity = entry[0];
            String relation = entry[1];
            String object = entry[2];
            entities.add(entity);

            if (relation.equals("cameraOwner")) {
                allCameras.add(object);
                addToMap(ownedCameras, entity, object);
            } else if (relation.equals("groupMember")) {
                addToMap(parentGroups, entity, object);
            }
        }

        for (String entity : entities) {
            if (!entity.startsWith("user")) {
                continue;
            }
            if (canAccessAll(entity, allCameras, ownedCameras, parentGroups)) {
                return entity;
            }
        }
        return null;
    }

    private void addToMap(Map<String, Set<String>> map, String key, String value) {
        Set<String> bucket = map.get(key);
        if (bucket == null) {
            bucket = new HashSet<>();
            map.put(key, bucket);
        }
        bucket.add(value);
    }

    private boolean canAccessAll(String user, Set<String> allCameras,
                                 Map<String, Set<String>> ownedCameras,
                                 Map<String, Set<String>> parentGroups) {
        Set<String> reachable = new HashSet<>();
        Set<String> visited = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();

        queue.add(user);
        visited.add(user);

        while (!queue.isEmpty()) {
            String node = queue.poll();

            Set<String> owned = ownedCameras.get(node);
            if (owned != null) {
                reachable.addAll(owned);
            }

            Set<String> parents = parentGroups.get(node);
            if (parents != null) {
                for (String parent : parents) {
                    if (!visited.contains(parent)) {
                        visited.add(parent);
                        queue.add(parent);
                    }
                }
            }
        }

        return reachable.equals(allCameras);
    }
}
```

## Signature

```java
public String findAdminUser(String[][] permissions)
```

## Test cases

**Case 1**

```
Input:    permissions = [["user1", "cameraOwner", "camera1"], ["user1", "groupMember", "group1"], ["group1", "cameraOwner", "camera2"], ["group1", "groupMember", "group2"], ["group2", "cameraOwner", "camera3"], ["user2", "cameraOwner", "camera3"], ["user2", "groupMember", "group1"], ["user3", "groupMember", "group2"], ["user3", "cameraOwner", "camera1"]]
Expected: "user1"
```

**Case 2**

```
Input:    permissions = [["userAlice", "cameraOwner", "cameraLobby"], ["userAlice", "groupMember", "groupJanitors"], ["groupJanitors", "groupMember", "groupStaff"], ["groupStaff", "cameraOwner", "cameraGarage"], ["groupStaff", "groupMember", "groupSecurity"], ["groupSecurity", "cameraOwner", "cameraRoof"], ["userBob", "cameraOwner", "cameraLobby"], ["userBob", "cameraOwner", "cameraGarage"]]
Expected: "userAlice"
```

**Case 3**

```
Input:    permissions = [["userAnna", "groupMember", "groupEastWing"], ["userAnna", "groupMember", "groupWestWing"], ["groupEastWing", "cameraOwner", "cameraEntrance"], ["groupWestWing", "cameraOwner", "cameraWarehouse"], ["groupWestWing", "cameraOwner", "cameraParking"], ["userBen", "groupMember", "groupEastWing"], ["userBen", "cameraOwner", "cameraWarehouse"]]
Expected: "userAnna"
```

**Case 4**

```
Input:    permissions = [["userSolo", "cameraOwner", "cameraOnly"]]
Expected: "userSolo"
```

**Case 5**

```
Input:    permissions = [["user1", "cameraOwner", "camera1"], ["user1", "cameraOwner", "camera2"], ["user2", "groupMember", "group1"], ["group1", "cameraOwner", "camera1"]]
Expected: "user1"
```

**Case 6**

```
Input:    permissions = [["userDeep", "groupMember", "groupLevel1"], ["groupLevel1", "groupMember", "groupLevel2"], ["groupLevel2", "groupMember", "groupLevel3"], ["groupLevel3", "cameraOwner", "camera1"], ["groupLevel3", "cameraOwner", "camera2"], ["groupLevel3", "cameraOwner", "camera3"], ["groupLevel3", "cameraOwner", "camera4"], ["userSurface", "cameraOwner", "camera1"], ["userSurface", "cameraOwner", "camera2"], ["userSurface", "cameraOwner", "camera3"]]
Expected: "userDeep"
```

**Case 7**

```
Input:    permissions = [["user1", "cameraOwner", "camera1"], ["user1", "groupMember", "group1"], ["group1", "cameraOwner", "camera1"], ["group1", "cameraOwner", "camera2"], ["user2", "cameraOwner", "camera1"]]
Expected: "user1"
```
