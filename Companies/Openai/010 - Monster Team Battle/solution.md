# Monster Team Battle

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69a3a99d6e73e4abccc9c106/practice?questionId=69a3aa7d6e73e4abccc9c109 |

## Problem

Simulate a deterministic, turn-based monster battle between two ordered teams of monsters. The system should execute the fight step by step and produce a complete, chronological battle log that describes every event.

You are given the following definitions for `Monster` and `Team`:

```java
class Monster {
    String name;   // Unique identifier of the monster.
    int health;   // Initial hit points.
    int attack;   // Damage inflicted when attacking.
    ...
}
```

```java
class Team {
    String label;           // Team identifier, either "A" or "B".
    List<Monster> monsters; // Monsters listed in spawn order.
}
```

Implement the method `simulateBattle(teamA, teamB)` that runs the battle simulation and returns a list of event strings according to the rules below:

* The active monster of a team is the **first** monster in its list whose `health` is greater than `0`.
* **Round Flow**:
  1. **Attack**: Team A's active monster attacks Team B's active monster, dealing damage equal to its `attack` value. Record an `"[ATTACK]"` event.
  2. **Apply Damage**: Reduce the defender's `health` by the damage amount. If the defender's `health` becomes less than or equal to `0`, it dies immediately.
  3. **Counterattack**: If the defender survives, it immediately counterattacks the original attacker using its own `attack` value. Record another `"[ATTACK]"` event.

* **Cleanup**: Whenever a monster's `health` becomes less than or equal to `0`, immediately log a `"[DEATH]"` event. The next surviving monster in that team becomes the new active monster.

* **Termination**:  The battle ends as soon as one team has no monsters remaining with `health` greater than `0`. At that moment, record a `"[RESULT]"` event declaring the winning team.

**Event Formats**

* **Attack Event**:
  `"[ATTACK] <attacker_team>:<attacker_name> -> <defender_team>:<defender_name> | DMG=<damage> | HP:<before> -> <after>"`

* **Death Event**:
  `"[DEATH] <team>:<monster_name> defeated | NEXT=<next_monster_label_or_NONE>"`
  where the value of `"NEXT"` is either `"<label>:<name>"` or `"NONE"`.

* **Result Event**:
  `"[RESULT] WINNER=<team>"`

You may assume a monster of team A always starts the first attack.

**Constraints:**
- Team size is less than 10<sup>4</sup>
- 1 ≤ `health`, `attack` ≤ 10<sup>9</sup>

**Example:**
> **Input:**
> ["Monster", "Monster", "Team", "Team", "simulateBattle"]
> [["Dragon", 10, 5], ["Goblin", 12, 3], ["A", monster1], ["B", monster2], [teamA, teamB], []]
>
> **Output:**
> [
> &nbsp;&nbsp;"[ATTACK] A:Dragon -> B:Goblin | DMG=5 | HP:12 -> 7",
> &nbsp;&nbsp;"[ATTACK] B:Goblin -> A:Dragon | DMG=3 | HP:10 -> 7",
> &nbsp;&nbsp;"[ATTACK] A:Dragon -> B:Goblin | DMG=5 | HP:7 -> 2",
> &nbsp;&nbsp;"[ATTACK] B:Goblin -> A:Dragon | DMG=3 | HP:7 -> 4",
> &nbsp;&nbsp;"[ATTACK] A:Dragon -> B:Goblin | DMG=5 | HP:2 -> 0",
> &nbsp;&nbsp;"[DEATH] B:Goblin defeated | NEXT=NONE",
> &nbsp;&nbsp;"[RESULT] WINNER=A"
> ]

## 推荐算法

**用两个出场下标逐回合更新生命值和事件日志**

两队按固定次序出场，已退场的成员不会回来，所以每队只需一个向前移动的下标。一次交互后立即检查生命值，才能区分本轮可以回应的成员与下轮才出场的替补。日志用实际发生顺序记录每一步。

设共生成 E 条日志，字符总数为 L，队员列表支持随机访问。时间 O(E+L)，除日志和单条格式化外的状态空间 O(1)，输出空间 O(E+L)。

## 伪代码

```text
两队都从首位开始，建立空日志
只要双方都有人在场，先由 A 队当前成员行动
    将 B 队当前成员的生命值减去本次伤害，最低记为 0
    追加 [ATTACK]，按格式写双方、伤害、变化前后的生命值
    若 B 的当前成员归零，推进 B 的下标，追加 [DEATH] 和下一成员标签或 NONE，跳到下一轮
    否则由该 B 成员回应，更新 A 的生命值并同样写入 [ATTACK]
    若 A 的当前成员归零，推进 A 的下标并写入 [DEATH] 和接替者
追加 [RESULT] WINNER= 和仍有成员的队名，返回完整日志
```

## Solution

```java
import java.util.*;

class Monster {
    String name;
    int health;
    int attack;

    Monster(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }
}

class Team {
    String label;
    List<Monster> monsters;
    int activeIdx;

    Team(String label, List<Monster> monsters) {
        this.label = label;
        this.monsters = monsters;
        this.activeIdx = 0;
    }

    Monster getActive() {
        if (activeIdx < monsters.size()) {
            return monsters.get(activeIdx);
        }
        return null;
    }

    String advanceAndNextLabel() {
        activeIdx = activeIdx + 1;
        if (activeIdx < monsters.size()) {
            return label + ":" + monsters.get(activeIdx).name;
        }
        return "NONE";
    }

    boolean hasAlive() {
        return activeIdx < monsters.size();
    }
}

public class Solution {
    public List<String> simulateBattle(Team teamA, Team teamB) {
        List<String> log = new ArrayList<>();

        while (teamA.hasAlive() && teamB.hasAlive()) {
            Monster attacker = teamA.getActive();
            Monster defender = teamB.getActive();

            // Attacks
            int hpBefore = defender.health;
            defender.health = Math.max(0, defender.health - attacker.attack);
            log.add(String.format("[ATTACK] A:%s -> B:%s | DMG=%d | HP:%d -> %d",
                    attacker.name, defender.name, attacker.attack, hpBefore, defender.health));

            if (defender.health <= 0) {
                String nextLabel = teamB.advanceAndNextLabel();
                log.add(String.format("[DEATH] B:%s defeated | NEXT=%s", defender.name, nextLabel));
                continue; // defeated defender cannot counterattack
            }

            // Counterattacks
            int hpBeforeA = attacker.health;
            attacker.health = Math.max(0, attacker.health - defender.attack);
            log.add(String.format("[ATTACK] B:%s -> A:%s | DMG=%d | HP:%d -> %d",
                    defender.name, attacker.name, defender.attack, hpBeforeA, attacker.health));

            if (attacker.health <= 0) {
                String nextLabel = teamA.advanceAndNextLabel();
                log.add(String.format("[DEATH] A:%s defeated | NEXT=%s", attacker.name, nextLabel));
            }
        }

        String winner = teamA.hasAlive() ? "A" : "B";
        log.add("[RESULT] WINNER=" + winner);
        return log;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Solution solution = new Solution();
        Monster monster1 = new Monster("Dragon", 10, 5);
        Monster monster2 = new Monster("Goblin", 12, 3);
        Team teamA = new Team("A", Arrays.asList(monster1));
        Team teamB = new Team("B", Arrays.asList(monster2));

        List<String> log = solution.simulateBattle(teamA, teamB);
        System.out.println(log);
        // Expected:
        // [
        //   "[ATTACK] A:Dragon -> B:Goblin | DMG=5 | HP:12 -> 7",
        //   "[ATTACK] B:Goblin -> A:Dragon | DMG=3 | HP:10 -> 7",
        //   "[ATTACK] A:Dragon -> B:Goblin | DMG=5 | HP:7 -> 2",
        //   "[ATTACK] B:Goblin -> A:Dragon | DMG=3 | HP:7 -> 4",
        //   "[ATTACK] A:Dragon -> B:Goblin | DMG=5 | HP:2 -> 0",
        //   "[DEATH] B:Goblin defeated | NEXT=NONE",
        //   "[RESULT] WINNER=A"
        // ]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        Solution solution = new Solution();
        Monster monster1 = new Monster("Warrior", 5, 4);
        Monster monster2 = new Monster("Goblin", 3, 1);
        Monster monster3 = new Monster("Orc", 10, 2);
        Team teamA = new Team("A", Arrays.asList(monster1));
        Team teamB = new Team("B", Arrays.asList(monster2, monster3));

        List<String> log = solution.simulateBattle(teamA, teamB);
        System.out.println(log);
        // Expected:
        // [
        //   "[ATTACK] A:Warrior -> B:Goblin | DMG=4 | HP:3 -> 0"
        //   "[DEATH] B:Goblin defeated | NEXT=B:Orc"
        //   "[ATTACK] A:Warrior -> B:Orc | DMG=4 | HP:10 -> 6"
        //   "[ATTACK] B:Orc -> A:Warrior | DMG=2 | HP:5 -> 3"
        //   "[ATTACK] A:Warrior -> B:Orc | DMG=4 | HP:6 -> 2"
        //   "[ATTACK] B:Orc -> A:Warrior | DMG=2 | HP:3 -> 1"
        //   "[ATTACK] A:Warrior -> B:Orc | DMG=4 | HP:2 -> 0"
        //   "[DEATH] B:Orc defeated | NEXT=NONE"
        //   "[RESULT] WINNER=A"
        // ]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");

        Solution solution = new Solution();
        Monster monster1 = new Monster("Knight", 10, 3);
        Monster monster2 = new Monster("Mage", 6, 5);
        Monster monster3 = new Monster("Goblin", 4, 2);
        Monster monster4 = new Monster("Troll", 15, 4);
        Monster monster5 = new Monster("Dragon", 8, 6);
        Team teamA = new Team("A", Arrays.asList(monster1, monster2));
        Team teamB = new Team("B", Arrays.asList(monster3, monster4, monster5));

        List<String> log = solution.simulateBattle(teamA, teamB);
        System.out.println(log);
        // Expected:
        // [
        //   "[ATTACK] A:Knight -> B:Goblin | DMG=3 | HP:4 -> 1",
        //   "[ATTACK] B:Goblin -> A:Knight | DMG=2 | HP:10 -> 8",
        //   "[ATTACK] A:Knight -> B:Goblin | DMG=3 | HP:1 -> 0",
        //   "[DEATH] B:Goblin defeated | NEXT=B:Troll",
        //   "[ATTACK] A:Knight -> B:Troll | DMG=3 | HP:15 -> 12",
        //   "[ATTACK] B:Troll -> A:Knight | DMG=4 | HP:8 -> 4",
        //   "[ATTACK] A:Knight -> B:Troll | DMG=3 | HP:12 -> 9",
        //   "[ATTACK] B:Troll -> A:Knight | DMG=4 | HP:4 -> 0",
        //   "[DEATH] A:Knight defeated | NEXT=A:Mage",
        //   "[ATTACK] A:Mage -> B:Troll | DMG=5 | HP:9 -> 4",
        //   "[ATTACK] B:Troll -> A:Mage | DMG=4 | HP:6 -> 2",
        //   "[ATTACK] A:Mage -> B:Troll | DMG=5 | HP:4 -> 0",
        //   "[DEATH] B:Troll defeated | NEXT=B:Dragon",
        //   "[ATTACK] A:Mage -> B:Dragon | DMG=5 | HP:8 -> 3",
        //   "[ATTACK] B:Dragon -> A:Mage | DMG=6 | HP:2 -> 0",
        //   "[DEATH] A:Mage defeated | NEXT=NONE",
        //   "[RESULT] WINNER=B",
        // ]
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");

        Solution solution = new Solution();
        Monster monster1 = new Monster("Dragon", 20, 5);
        Team teamA = new Team("A", Arrays.asList(monster1));
        Team teamB = new Team("B", new ArrayList<>());

        List<String> log = solution.simulateBattle(teamA, teamB);
        System.out.println(log);
        // Expected:
        // [
        //   "[RESULT] WINNER=A"
        // ]
    }
}
```
