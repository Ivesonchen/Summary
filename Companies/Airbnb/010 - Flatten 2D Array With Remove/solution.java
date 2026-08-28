import java.util.*;

public class Vector2D {
    private final List<List<Integer>> vec;
    private int row = 0, col = 0;
    private int lastRow = -1, lastCol = -1;
    private boolean canRemove = false; // ensure at most one remove per next

    public Vector2D(List<List<Integer>> vec2d) {
        // deep copy
        vec = new ArrayList<>(vec2d.size());
        for (List<Integer> r : vec2d)
            vec.add(new ArrayList<>(r));
        advance();
    }

    public int next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements to iterate.");
        }

        int val = vec.get(row).get(col);
        lastRow = row;
        lastCol = col;

        col++;
        advance();

        canRemove = true;
        return val;
    }

    public boolean hasNext() {
        return row < vec.size();
    }

    public void remove() {
        if (!canRemove)
            return;
        vec.get(lastRow).remove(lastCol);
        if (row == lastRow && lastCol < col)
            col--;
        advance();
        canRemove = false;
    }

    public List<List<Integer>> getVectorSnapshot() {
        List<List<Integer>> snapshot = new ArrayList<List<Integer>>();
        for (List<Integer> row : vec) {
            snapshot.add(new ArrayList<Integer>(row));
        }
        return snapshot;
    }

    private void advance() {
        while (row < vec.size() && col >= vec.get(row).size()) {
            row++;
            col = 0;
        }
    }
}
