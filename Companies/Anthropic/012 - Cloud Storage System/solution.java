import java.util.*;

public class CloudStorage {
    // Store file name to its size
    private Map<String, Integer> files;

    public CloudStorage() {
        files = new HashMap<>();
    }

    public boolean addFile(String name, int size) {
        if (files.containsKey(name)) {
            return false;
        }
        files.put(name, size);
        return true;
    }

    public boolean copyFile(String nameFrom, String nameTo) {
        if (!files.containsKey(nameFrom) || files.containsKey(nameTo)) {
            return false;
        }
        files.put(nameTo, files.get(nameFrom));
        return true;
    }

    public int getFileSize(String name) {
        return files.containsKey(name) ? files.get(name) : -1;
    }
}
