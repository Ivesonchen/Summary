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

    @Override
    public String toString() {
        return name;
    }
}

public class Solution {
    private int dfs(Monster node, int target, List<Monster> res) {
        int count = 0;
        if (node.isHostile) {
            count++;
        }

        for (Monster chid : node.toBeat) {
            count += dfs(chid, target, res);
        }

        if (count == target && !node.isHostile) {
            res.add(node);
        }
        return count;

    }

    public List<Monster> findEligibleMonsters(List<Monster> monsters, Monster root) {
        List<Monster> res = new ArrayList<>();
        if (root == null || root.isHostile) {
            return res;
        }

        int num = 0;// num of hostile
        for (Monster monster : monsters) {
            if (monster.isHostile) {
                num++;
            }
        }

        dfs(root, num, res);
        return res;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    //           Dragon
    //         /    |    \
    //   Goblin   Ghost   Vampire
    //    /  \             |
    //  Imp  Werewolf*   Zombie
    //   |      |
    //  Slime*  Demon
    public static void test1() {
        Solution solution = new Solution();
        Monster slime = new Monster("Slime", List.of(), true);
        Monster demon = new Monster("Demon", List.of(), false);
        Monster imp = new Monster("Imp", List.of(slime), false);
        Monster werewolf = new Monster("Werewolf", List.of(demon), true);
        Monster goblin = new Monster("Goblin", List.of(imp, werewolf), false);
        Monster ghost = new Monster("Ghost", List.of(), false);
        Monster zombie = new Monster("Zombie", List.of(), false);
        Monster vampire = new Monster("Vampire", List.of(zombie), false);
        Monster dragon = new Monster("Dragon", List.of(goblin, ghost, vampire), false);

        List<Monster> input = List.of(slime, demon, imp, werewolf, goblin, ghost, zombie, vampire
                , dragon);
        List<Monster> result = solution.findEligibleMonsters(input, dragon);
        System.out.println(String.format("Test 1 - Result: %s, expected: [Goblin, Dragon]", result));
    }

    //            Dragon
    //               |
    //            Skeleton
    //          /          \
    //      Goblin       Chimera
    //    /         \           |
    //  Demon     Zombie      Ghost*
    //   |           |
    //  Cerebus*  Lava beast*
    public static void test2() {
        Solution solution = new Solution();
        Monster cerebus = new Monster("Cerebus", List.of(), true);
        Monster lavaBeast = new Monster("Lava beast", List.of(), true);
        Monster demon = new Monster("Demon", List.of(cerebus), false);
        Monster zombie = new Monster("Zombie", List.of(lavaBeast), false);
        Monster goblin = new Monster("Goblin", List.of(demon, zombie), false);
        Monster ghost = new Monster("Ghost", List.of(), true);
        Monster chimera = new Monster("Chimera", List.of(ghost), false);
        Monster skeleton = new Monster("Skeleton", List.of(goblin, chimera), false);
        Monster dragon = new Monster("Dragon", List.of(skeleton), false);
        List<Monster> input = List.of(cerebus, lavaBeast, demon, zombie, goblin, ghost, chimera,
                skeleton, dragon);
        List<Monster> result = solution.findEligibleMonsters(input, dragon);
        System.out.println(String.format("Test 2 - Result: %s, expected: [Skeleton, Dragon]", result));
    }

    //            Demon*
    //               |
    //            Slime*
    public static void test3() {
        Solution solution = new Solution();
        Monster slime = new Monster("Slime", List.of(), true);
        Monster demon = new Monster("Demon", List.of(slime), true);

        List<Monster> input = List.of(slime, demon);
        List<Monster> result = solution.findEligibleMonsters(input, slime);
        System.out.println(String.format("Test 3 - Result: %s, expected: []",
                result));
    }
}
