import java.util.*;
import java.math.*;

class EventLogger {
private final int window;
    private final Map<String, Integer> lastPrintTime;

    public EventLogger(int window) {
        this.window = window;
        this.lastPrintTime = new HashMap<>();
    }

    public String printEvent(String name, int timestamp) {
        if (!this.lastPrintTime.containsKey(name)) {
            this.lastPrintTime.put(name, timestamp);
            return name;
        }

        int lastTimestamp = this.lastPrintTime.get(name);

        // Check if the time elapsed since the last print is sufficient.
        if (timestamp - lastTimestamp >= window) {
            this.lastPrintTime.put(name, timestamp);
            return name;
        }

        return "";
    }
}
