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
