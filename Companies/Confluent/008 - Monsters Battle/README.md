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
