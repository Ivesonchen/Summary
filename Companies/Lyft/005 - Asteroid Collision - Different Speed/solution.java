import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> asteroidColliVar(List<Integer> mass, List<Integer> speed) {
        // List: l[0] for masses, l[1] for speeds of remaining asteroids
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> l0 = new ArrayList<>();
        List<Integer> l1 = new ArrayList<>();
        l.add(l0);
        l.add(l1);
        for (int i = 0; i < mass.size(); i++) {
            // Resolve collisions while conditions are met
            boolean broke = false;
            while (!l1.isEmpty() && ((l1.get(l1.size() - 1) > 0 && speed.get(i) < 0) || (l1.get(l1.size() - 1) * speed.get(i) > 0 && l1.get(l1.size() - 1) > speed.get(i)))) {
                if (l0.get(l0.size() - 1) > mass.get(i)) {
                    // Current asteroid is destroyed
                    broke = true;
                    break;
                } else if (l0.get(l0.size() - 1) < mass.get(i)) {
                    // Remove lighter asteroid
                    l0.remove(l0.size() - 1);
                    l1.remove(l1.size() - 1);
                } else {
                    // Both asteroids are destroyed
                    l0.remove(l0.size() - 1);
                    l1.remove(l1.size() - 1);
                    broke = true;
                    break;
                }
            }
            if (!broke) {
                l0.add(mass.get(i));
                l1.add(speed.get(i));
            }
        }
        return l;
    }
}
