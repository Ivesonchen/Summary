import java.util.*;

class ObjectFieldOffsetManager {
    private final List<String> fields;
    private final Map<String, Integer> offsets;
    private int totalSize;

    public ObjectFieldOffsetManager(List<String> fieldNames, List<Integer> fieldSizes) {
        this.fields = new ArrayList<>(fieldNames);
        this.offsets = new HashMap<>();
        this.totalSize = 0;

        initializeOffsets(fieldNames, fieldSizes);
    }

    private void initializeOffsets(List<String> fieldNames, List<Integer> fieldSizes) {
        for (int i = 0; i < fieldNames.size(); i++) {
            offsets.put(fieldNames.get(i), totalSize);
            totalSize += fieldSizes.get(i);
        }
    }

    public int getOffset(String field) {
        return offsets.get(field);
    }

    // shift offsets of all fields at positions >= index
    public void insert(String field, int length, int index) {
        int newOffset = (index < fields.size()) ? offsets.get(fields.get(index)) : totalSize;

        for (int i = index; i < fields.size(); i++) {
            String name = fields.get(i);
            offsets.put(name, offsets.get(name) + length);
        }

        fields.add(index, field);
        offsets.put(field, newOffset);
        totalSize += length;
    }
}
