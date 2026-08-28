import java.util.*;

class Entry {
    final int value;
    long birth; // inclusive
    long death = Long.MAX_VALUE; // exclusive

    Entry(int value, long birth) {
        this.value = value;
        this.birth = birth;
    }

    boolean aliveAt(long v) {
        return birth <= v && v < death;
    }
}

public class SnapshotSet {
    private final ArrayList<Entry> logHistory = new ArrayList<>(); // append-only history
    private final Map<Integer, Entry> liveEntryMap = new HashMap<>(); // currently present values
    private final PriorityQueue<Long> activeSnaps = new PriorityQueue<>(); // For gc support

    private long version = 0; // global logical clock
    private int gcIndex = 0; // First entry that may still be needed by any iterator


    public boolean add(int n) {
        if (liveEntryMap.containsKey(n)) return false;
        version++;
        Entry entry = new Entry(n, version);
        logHistory.add(entry);
        liveEntryMap.put(n, entry);
        return true;
    }

    public boolean remove(int n) {
        Entry entry = liveEntryMap.get(n);
        if (entry == null) return false;
        version++;
        entry.death = version;
        liveEntryMap.remove(n);
        return true;
    }

    public boolean contains(int n) {
        return liveEntryMap.containsKey(n);
    }

    public Iterator<Integer> getIterator() {
        activeSnaps.add(this.version);
        return new SnapshotIterator(this.version);
    }

    private final class SnapshotIterator implements Iterator<Integer> {
        private final long snap; // Fixed version this iterator sees
        private int idx; // Current position in the log history
        private Integer next; // Cached next element

        SnapshotIterator(long snap) {
            this.snap = snap;
            this.idx = gcIndex; // We never need to scan earlier than gcIndex
            advance();
        }

        @Override
        public boolean hasNext() {
            return next != null;
        }

        @Override
        public Integer next() {
            if (next == null) throw new NoSuchElementException();
            int res = next;
            advance();
            return res;
        }

        // Advances to the next visible entry in the log history for this snapshot.
        private void advance() {
            next = null;
            while (idx < logHistory.size()) {
                Entry entry = logHistory.get(idx++);

                if (entry.aliveAt(snap)) { 
                    // visible in this snapshot
                    next = entry.value;
                    return;
                }
            }

            // Exhausted, drop snapshot and try to GC
            activeSnaps.remove(snap);
            gc();
        }
    }

    // Discards history that no active iterator can reach.
    private void gc() {
        long oldestSnap = activeSnaps.isEmpty() ? version : activeSnaps.peek();
        while (gcIndex < logHistory.size() && logHistory.get(gcIndex).death < oldestSnap) {
            gcIndex++; // entry is invisible to every live iterator
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    // Helper function to iterate all elements in the iterator for easier visualization
    private static List<Integer> iterateAllElements(Iterator<Integer> it) {
        List<Integer> res = new ArrayList<>();
        while (it.hasNext())
            res.add(it.next());
        return res;
    }

    public static void test1() {
        System.out.println("======== test 1: =========");
        SnapshotSet set = new SnapshotSet();
        System.out.println(set.add(1)); // Expected: true
        System.out.println(set.add(2)); // Expected: true
        System.out.println(set.add(3)); // Expected: true
        System.out.println(set.add(4)); // Expected: true
        System.out.println(set.add(1)); // Expected: false
        Iterator<Integer> it1 = set.getIterator();
        System.out.println(set.remove(1)); // Expected: true
        System.out.println(set.remove(3)); // Expected: true
        System.out.println(set.remove(5)); // Expected: false
        Iterator<Integer> it2 = set.getIterator();
        
        System.out.println(iterateAllElements(it1)); // Expected: [1, 2, 3, 4]
        System.out.println(iterateAllElements(it2)); // Expected: [2, 4]
    }

    public static void test2() {
        System.out.println("======== test 2: =========");
        SnapshotSet set = new SnapshotSet();
        Iterator<Integer> it1 = set.getIterator();
        System.out.println(set.add(10)); // Expected: true
        Iterator<Integer> it2 = set.getIterator();
        System.out.println(set.add(20)); // Expected: true
        Iterator<Integer> it3 = set.getIterator();
        System.out.println(set.add(30)); // Expected: true
        Iterator<Integer> it4 = set.getIterator();
        System.out.println(set.remove(30)); // Expected: true
        Iterator<Integer> it5 = set.getIterator();
        System.out.println(set.remove(20)); // Expected: true
        Iterator<Integer> it6 = set.getIterator();
        System.out.println(set.remove(10)); // Expected: true
        Iterator<Integer> it7 = set.getIterator();

        System.out.println(iterateAllElements(it1)); // Expected: []
        System.out.println(iterateAllElements(it2)); // Expected: [10]
        System.out.println(iterateAllElements(it3)); // Expected: [10, 20]
        System.out.println(iterateAllElements(it4)); // Expected: [10, 20, 30]
        System.out.println(iterateAllElements(it5)); // Expected: [10, 20]
        System.out.println(iterateAllElements(it6)); // Expected: [10]
        System.out.println(iterateAllElements(it7)); // Expected: []
    }

    public static void test3() {
        System.out.println("======== test 3: =========");
        SnapshotSet set = new SnapshotSet();
        System.out.println(set.remove(5)); // Expected: false
        System.out.println(set.add(5)); // Expected: true
        System.out.println(set.remove(5)); // Expected: true
        System.out.println(set.add(5)); // Expected: true
        System.out.println(iterateAllElements(set.getIterator())); // Expected: [5]
    }

    public static void test4() {
        System.out.println("======== test 4: =========");
        SnapshotSet set = new SnapshotSet();
        System.out.println(set.add(1)); // Expected: true
        System.out.println(set.add(2)); // Expected: true
        System.out.println(set.add(3)); // Expected: true
        System.out.println(set.add(4)); // Expected: true
        System.out.println(set.add(5)); // Expected: true
        Iterator<Integer> it1 = set.getIterator();
        System.out.println(set.remove(2)); // Expected: true
        System.out.println(set.remove(4)); // Expected: true
        System.out.println(set.add(6)); // Expected: true
        Iterator<Integer> it2 = set.getIterator();
        System.out.println(iterateAllElements(it1)); // Expected: [1, 2, 3, 4, 5]
        System.out.println(iterateAllElements(it2)); // Expected: [1, 3, 5, 6]
    }
}
