import java.util.*;

class DistinctPIIValuesCounter {
    private final Set<String> uniquePii = new HashSet<>();

    public DistinctPIIValuesCounter() {
    }

    public void handleEvent(String[] event) {
        if (!"underwriting".equals(event[0])) {
            return;
        }

        for (int index = 1; index < event.length; index++) {
            addIfPresent(event[index]);
        }
    }

    public int getTotalUniquePIIValues() {
        return uniquePii.size();
    }

    private void addIfPresent(String value) {
        if (value != null && !value.isEmpty()) {
            uniquePii.add(value);
        }
    }
}
