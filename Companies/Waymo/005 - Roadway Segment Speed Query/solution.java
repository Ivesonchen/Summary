import java.util.HashMap;
import java.util.Map;

class SegCell {
    long lazy;
    SegCell leftCell;
    SegCell rightCell;
}

class RangeAdder {
    private final int minPos;
    private final int maxPos;
    private final SegCell root;

    RangeAdder(int minPos, int maxPos) {
        this.minPos = minPos;
        this.maxPos = maxPos;
        this.root = new SegCell();
    }

    void addRange(int left, int right, long delta) {
        update(root, minPos, maxPos, left, right, delta);
    }

    long queryPoint(int point) {
        return query(root, minPos, maxPos, point);
    }

    private void update(SegCell cell, int curLeft, int curRight, int tarLeft, int tarRight, long delta) {
        if (tarLeft > curRight || tarRight < curLeft) {
            return;
        }

        if (tarLeft <= curLeft && curRight <= tarRight) {
            cell.lazy += delta;
            return;
        }

        int mid = curLeft + (curRight - curLeft) / 2;
        if (tarLeft <= mid) {
            if (cell.leftCell == null) {
                cell.leftCell = new SegCell();
            }
            update(cell.leftCell, curLeft, mid, tarLeft, tarRight, delta);
        }
        if (tarRight > mid) {
            if (cell.rightCell == null) {
                cell.rightCell = new SegCell();
            }
            update(cell.rightCell, mid + 1, curRight, tarLeft, tarRight, delta);
        }
    }

    private long query(SegCell cell, int curLeft, int curRight, int point) {
        if (cell == null) {
            return 0L;
        }

        if (curLeft == curRight) {
            return cell.lazy;
        }

        int mid = curLeft + (curRight - curLeft) / 2;
        if (point <= mid) {
            return cell.lazy + query(cell.leftCell, curLeft, mid, point);
        }
        return cell.lazy + query(cell.rightCell, mid + 1, curRight, point);
    }
}

class RoadwaySpeedTracker {
    private static final int MIN_POS = 0;
    private static final int MAX_POS = 1_000_000_000;

    private final RangeAdder speedTree;
    private final RangeAdder countTree;
    // Tracks how many copies of each (start, end, speed) tuple exist,
    // so removeRecord can verify the record was actually added.
    private final Map<String, Integer> recordCount;

    public RoadwaySpeedTracker() {
        this.speedTree = new RangeAdder(MIN_POS, MAX_POS);
        this.countTree = new RangeAdder(MIN_POS, MAX_POS);
        this.recordCount = new HashMap<>();
    }

    public void addRecord(int start, int end, int speed) {
        // Convert half-open [start, end) to closed [start, end-1] for the segment tree
        speedTree.addRange(start, end - 1, speed);
        countTree.addRange(start, end - 1, 1);

        String key = toKey(start, end, speed);
        int freq = recordCount.getOrDefault(key, 0);
        recordCount.put(key, freq + 1);
    }

    public void removeRecord(int start, int end, int speed) {
        String key = toKey(start, end, speed);
        int freq = recordCount.getOrDefault(key, 0);

        // Subtract via negative delta
        speedTree.addRange(start, end - 1, -speed);
        countTree.addRange(start, end - 1, -1);

        if (freq == 1) {
            recordCount.remove(key);
        } else {
            recordCount.put(key, freq - 1);
        }
    }

    public double getAverageSpeed(int point) {
        long carCount = countTree.queryPoint(point);
        if (carCount == 0L) {
            return 0.0;
        }

        long totalSpeed = speedTree.queryPoint(point);
        return (double) totalSpeed / carCount;
    }

    private String toKey(int start, int end, int speed) {
        return start + "#" + end + "#" + speed;
    }
}
