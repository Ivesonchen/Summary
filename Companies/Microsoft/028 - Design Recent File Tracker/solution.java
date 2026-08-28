import java.util.*;
import java.math.*;

class FileRecord {
    String file;
    String date;  

    public FileRecord(String file, String date) {
        this.file = file;
        this.date = date;
    }
}

class FileStorageSystem {
    private List<FileRecord> records = new ArrayList<>();

    public void storeFile(String file, String date) {
        records.add(new FileRecord(file, date));
    }

    public List<String> getKthRecentFiles(int k) {
        // Use a min-heap (by ascending date and descending file name), 
        // so we can keep the top k most recent
        PriorityQueue<FileRecord> minHeap = new PriorityQueue<>( (a, b) -> {
            int dateCompare = a.date.compareTo(b.date);
            if (dateCompare != 0) {
                return dateCompare;
            }
            return b.file.compareTo(a.file);
        });
        for (FileRecord record : records) {
            minHeap.offer(record);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        // Now minHeap contains up to k most recent files, but in ascending order of dates
        List<String> topK = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            topK.add(minHeap.poll().file);
        }
        // Reverse to get descending by date (and correct alphabetical for same dates)
        Collections.reverse(topK);
        return topK;
    }
    
    public List<String> returnAllFiles() {
        // Return files in insertion order
        List<String> allFiles = new ArrayList<>();
        for (FileRecord rec : records) {
            allFiles.add(rec.file);
        }
        return allFiles;
    }
}
