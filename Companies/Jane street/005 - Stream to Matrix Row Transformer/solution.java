import java.util.*;

class StreamTransformer {
    private final Map<String, Integer> codeToIndex;
    private final int codeCount;
    private int currentTimestamp;
    private int[] currentRow;
    private boolean hasData;

    public StreamTransformer(List<String> codes) {
        this.codeCount = codes.size();
        this.codeToIndex = new HashMap<>();
        buildCodeIndex(codes);

        this.currentTimestamp = -1;
        this.currentRow = new int[codeCount];
        this.hasData = false;
    }

    private void buildCodeIndex(List<String> codes) {
        for (int i = 0; i < codes.size(); i++) {
            this.codeToIndex.put(codes.get(i), i);
        }
    }

    public List<Integer> processRecord(int timestamp, String code, int value) {
        // Initialize state lazily on the first record
        if (currentTimestamp == -1) {
            currentTimestamp = timestamp;
            Arrays.fill(currentRow, -1);
            hasData = true;
        }

        // New timestamp signals the previous row is complete; emit it and reset
        if (timestamp != currentTimestamp) {
            List<Integer> result = buildRow(currentTimestamp, currentRow);

            currentTimestamp = timestamp;
            Arrays.fill(currentRow, -1);

            int index = codeToIndex.get(code);
            currentRow[index] = value;

            return result;
        }

        int index = codeToIndex.get(code);
        currentRow[index] = value;

        return new ArrayList<>();
    }

    public List<Integer> flush() {
        if (!hasData) {
            return new ArrayList<>();
        }

        List<Integer> result = buildRow(currentTimestamp, currentRow);
        hasData = false;
        currentTimestamp = -1;
        return result;
    }

    private List<Integer> buildRow(int timestamp, int[] values) {
        List<Integer> row = new ArrayList<>();
        row.add(timestamp);
        for (int val : values) {
            row.add(val);
        }
        return row;
    }
}
