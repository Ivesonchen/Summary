import java.util.*;
import java.math.*;

class AnalyticsEntry {
    String songTitle;
    int uniqueUserCount;

    AnalyticsEntry(String songTitle, int uniqueUserCount) {
        this.songTitle = songTitle;
        this.uniqueUserCount = uniqueUserCount;
    }
}
class MusicPlayer {
    private Map<Integer, String> songIdToTitle;
    private Map<Integer, Set<Integer>> songIdToUsers;
    private int nextSongId;

    public MusicPlayer() {
        this.songIdToTitle = new HashMap<>();
        this.songIdToUsers = new HashMap<>();
        this.nextSongId = 1;
    }

    public int addSong(String songTitle) {
        int songId = nextSongId;
        songIdToTitle.put(songId, songTitle);
        songIdToUsers.put(songId, new HashSet<>());
        nextSongId++;
        return songId;
    }

    public void playSong(int songId, int userId) {
        // Track unique users who played this song
        Set<Integer> users = songIdToUsers.get(songId);
        if (users != null) {
            users.add(userId);
        }
    }

    public List<String> printAnalyticsSummary() {
        List<String> result = new ArrayList<>();

        // Create list of analytics entries
        List<AnalyticsEntry> entries = new ArrayList<>();
        for (Map.Entry<Integer, String> entry : songIdToTitle.entrySet()) {
            int songId = entry.getKey();
            String title = entry.getValue();
            
            int uniqueUserCount = songIdToUsers.get(songId).size();
            entries.add(new AnalyticsEntry(title, uniqueUserCount));
        }

        // Sort by unique user count (descending), then alphabetically for ties
        entries.sort((e1, e2) -> {
            int compare = Integer.compare(e2.uniqueUserCount, e1.uniqueUserCount);
            if (compare != 0) {
                return compare;
            }
            return e1.songTitle.compareTo(e2.songTitle);
        });

        for (AnalyticsEntry entry : entries) {
            result.add(entry.songTitle + ":" + entry.uniqueUserCount);
        }

        return result;
    }
}
