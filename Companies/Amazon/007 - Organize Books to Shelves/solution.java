import java.util.*;
import java.math.*;

class Shelf {
    int bookCount; // Number of books assigned to this shelf
    int id;

    public Shelf(int bookCount, int id) {
        this.bookCount = bookCount;
        this.id = id;
    }
}

class Solution {
    public int[] assignShelves(int numShelves, int[] limits) {
        PriorityQueue<Shelf> shelfQueue = new PriorityQueue<>(
            (s1, s2) -> {
                int cmp = Integer.compare(s1.bookCount, s2.bookCount);
                if (cmp != 0) return cmp;
                return Integer.compare(s1.id, s2.id);
            }
        );

        int[] assignedShelves = new int[limits.length];
        for (int i = 0; i < numShelves; i++) {
            shelfQueue.add(new Shelf(0, i));
        }

        for (int i = 0; i < limits.length; i++) {
            int shelfLimit = limits[i];

            List<Shelf> deferred = new ArrayList<>();
            Shelf picked = null;

            // Poll until we find an id < shelfLimit
            while (!shelfQueue.isEmpty()) {
                Shelf cur = shelfQueue.poll();
                if (cur.id < shelfLimit) {
                    picked = cur;
                    break;
                }
                deferred.add(cur);
            }
            
            // Restore shelves that didn't meet the ID limit requirement
            shelfQueue.addAll(deferred);

            if (picked != null) {
                assignedShelves[i] = picked.id;
                picked.bookCount++;
                shelfQueue.add(picked);
            }
        }

        return assignedShelves;
    }
}
