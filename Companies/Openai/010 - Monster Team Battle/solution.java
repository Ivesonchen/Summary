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
