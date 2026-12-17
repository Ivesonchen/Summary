# Monsters Battle

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH, DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/6779ba69dcf91f8e3c1c310e/practice?questionId=6779c17edcf91f8e3c1c310f |

## Problem

You are given a hierarchy of monsters represented as a **n-ary** tree. Each monster has a unique name, a list of monsters it can defeat, and a hostile status. A monster marked with an asterisk (`"*"`) is considered **hostile**.

Given a list of monsters and the root monster, return a list of **non-hostile** monsters that can defeat **all** hostile monsters in the hierarchy.

Each monster is defined by:
  - `name`: A string representing the monster's name.
  - `isHostile`: A boolean indicating if the monster is hostile (`true`) or not (`false`).
  - `toBeat`: A list of monsters that this monster can defeat.

**Constraints:**
- The number of monsters in the hierarchy is between `$$1$$` and `$$10^4$$`.
- Each monster's name is unique and consists of lowercase and uppercase English letters.
- The hierarchy forms a valid tree structure (no cycles).
- There is at least one non-hostile monster in the hierarchy.

**Example 1:**
> **Input:**
>
> ```
>            Dragon
>          /    |    \
>     Goblin   Ghost   Vampire
>      /  \             |
>    Imp  Werewolf*   Zombie
>      |      |
>   Slime*  Demon
> ```
>
>**Output:** ["Goblin", "Dragon"]
>
>**Explanation:** "Goblin" can defeat both "Slime" and "Werewolf" (hostile). Since "Goblin" can defeat all hostile monsters, "Dragon" indirectly defeats all hostile monsters as well.

**Example 2:**
> **Input:**
>
> ```
>              Dragon
>                |
>             Skeleton
>           /          \
>       Goblin       Chimera
>     /         \           |
>   Demon     Zombie      Ghost*
>    |           |
>  Cerebus*  Lava Beast*
> ```
>
>**Output:** ["Skeleton", "Dragon"]
>

**Example 3:**
> **Input:**
>
> ```
>             Demon*
>               |
>             Slime*
> ```
>
>**Output:** []

## 推荐算法

**用显式栈做后序遍历，汇总每棵子树中的敌对节点数**

沿树向下能直接或间接击败所有后代。非敌对节点只要子树内的敌对数等于全树总数，就没有遗漏。先统计子节点再判断父节点，也就得到示例中后代在先的顺序。用栈记录进度可处理深链。

设有 n 个节点、树高 h、答案 k 个。总时间 O(n)，栈空间 O(h)，结果空间 O(k)。

## 伪代码

```text
根为空或本身敌对就返回空列表，因为没有后代能击败根
统计整份名单里的敌对总数，把根压栈
每次压栈记住节点、尚未处理的孩子和本节点贡献的敌对数 0 或 1
栈非空时查看栈顶
    若还有孩子，按原顺序取下一个压栈，先处理它
    否则，若节点非敌对且累计数等于总数，将该节点加入答案
    弹出已处理的节点，若还有父节点，把累计数加给父节点
返回答案；没有敌对节点时所有节点都符合
```

## Solution

```java
import java.util.*;

class Monster {
    String name;
    List<Monster> toBeat;
    boolean isHostile;

    public Monster(String name, List<Monster> toBeat, boolean isHostile) {
        this.name = name;
        this.toBeat = toBeat;
        this.isHostile = isHostile;
    }

    public String toString() {
        return name;
    }
}

public class Solution {
    private static class Frame {
        final Monster node;
        final Iterator<Monster> children;
        int hostile;

        Frame(Monster node) {
            this.node = node;
            children = node.toBeat.iterator();
            hostile = node.isHostile ? 1 : 0;
        }
    }

    public List<Monster> findEligibleMonsters(List<Monster> monsters, Monster root) {
        List<Monster> result = new ArrayList<>();
        if (root == null || root.isHostile) return result;
        int total = 0;
        for (Monster m : monsters) if (m.isHostile) total++;
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(root));
        while (!stack.isEmpty()) {
            Frame current = stack.peek();
            if (current.children.hasNext()) {
                stack.push(new Frame(current.children.next()));
                continue;
            }
            if (!current.node.isHostile && current.hostile == total) {
                result.add(current.node);
            }
            stack.pop();
            if (!stack.isEmpty()) stack.peek().hostile += current.hostile;
        }
        return result;
    }
}
```
