import java.util.*;

class AlienBaseAttack {
    private int n;
    private Map<Integer, double[]> healthy;

    public AlienBaseAttack(double base) {
        this.n = (int) base;
        this.healthy = new HashMap<>();

        for (int i = 0; i < n; i++) {
            healthy.put(i, new double[]{i, i + 1});
        }
    }

    public void attack(double x) {
        int i = (int) x;

        // Attack the tail of cell i.
        if (healthy.containsKey(i)) {
            double[] range = healthy.get(i);
            double start = range[0], end = range[1];

            if (x <= start) {
                healthy.remove(i);
            } else if (x < end) {
                healthy.put(i, new double[]{start, x});
            }
        }

        // Attack the head of cell i + 1.
        int j = i + 1;

        if (healthy.containsKey(j)) {
            double[] range = healthy.get(j);
            double start = range[0], end = range[1];
            double newStart = x + 1;

            if (newStart >= end) {
                healthy.remove(j);
            } else if (newStart > start) {
                healthy.put(j, new double[]{newStart, end});
            }
        }
    }

    public boolean isGameOver() {
        return healthy.isEmpty();
    }
}
