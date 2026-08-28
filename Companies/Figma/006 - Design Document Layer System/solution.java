import java.util.*;
import java.math.*;

class Document {
    private final Map<Integer, Map<String, String>> layers;
    private final Deque<Object[]> undoStack;

    public Document() {
        this.layers = new HashMap<>();
        this.undoStack = new ArrayDeque<>();
    }

    public void apply(int id, String propertyName, String value) {
        if (!layers.containsKey(id)) {
            layers.put(id, new HashMap<>());
        }
        Map<String, String> layer = layers.get(id);

        String prevValue = layer.get(propertyName);
        undoStack.push(new Object[]{id, propertyName, prevValue});

        layer.put(propertyName, value);
    }

    public List<String> getLayer(int id) {
        if (!layers.containsKey(id)) {
            return new ArrayList<>();
        }
        Map<String, String> layer = layers.get(id);
        List<String> result = new ArrayList<>();
        for (String propertyName : new TreeSet<>(layer.keySet())) {
            result.add(propertyName + "=" + layer.get(propertyName));
        }
        return result;
    }

    public void undo() {
        Object[] record = undoStack.pop();
        int id = (int) record[0];
        String propName = (String) record[1];
        String prevValue = (String) record[2];

        if (prevValue == null) {
            layers.get(id).remove(propName);
        } else {
            layers.get(id).put(propName, prevValue);
        }
    }
}
