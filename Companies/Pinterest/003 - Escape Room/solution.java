import java.util.*;
import java.math.*;

class Entry {
    final String id;
    final int room;
    final long ts;

    Entry(String id, int room, long ts) {
        this.id = id;
        this.room = room;
        this.ts = ts;
    }
} 
class PlayerState {
    int room;
    long ts;
    
    PlayerState(int room, long ts) {
        this.room = room;
        this.ts = ts;
    }
} 
public class EscapeRoom {

    private final int numRooms;
    private final int capacity;
    private final int[] roomCount;
    private long timestamp = 0;

    private final Map<String, PlayerState> state = new HashMap<>();
    // Max heap ordered by: highest room -> earliest timestamp -> player ID
    private final PriorityQueue<Entry> heap = new PriorityQueue<>(
        (a, b) -> {
            if (a.room != b.room) {
                return Integer.compare(b.room, a.room);
            }
            if (a.ts != b.ts) {
                return Long.compare(a.ts, b.ts);
            }
            return a.id.compareTo(b.id);
        }
    );

    public EscapeRoom(int numRooms, int maxParticipants) {
        this.numRooms = numRooms;
        this.capacity = maxParticipants;
        this.roomCount = new int[numRooms];
    }

    public void registerParticipant(String participantId) {
        if (state.size() >= capacity || state.containsKey(participantId)) {
            return;
        }
        
        long ts = timestamp++;
        state.put(participantId, new PlayerState(0, ts));
        heap.offer(new Entry(participantId, 0, ts));
        roomCount[0]++;
    }

    // Advances player to next room, maintaining counts and timestamps
    public boolean increment(String participantId) {
        PlayerState ps = state.get(participantId);
        if (ps == null || ps.room == numRooms - 1) {
            return false;
        }
        
        roomCount[ps.room]--;
        int newRoom = ps.room + 1;
        long newTs = timestamp++;
        ps.room = newRoom;
        ps.ts = newTs;
        heap.offer(new Entry(participantId, newRoom, newTs));
        roomCount[newRoom]++;
        return true;
    }

    public int countParticipantsInRoom(int room) {
        if (room < 0 || room >= numRooms) {
            return 0;
        }
        return roomCount[room];
    }

    public String[] getTopParticipants(int k) {
        int total = state.size();
        int take = Math.min(k, total);
        String[] result = new String[take];
        List<Entry> buffer = new ArrayList<>();

        int idx = 0;
        // Skip stale entries (where player has moved to a different room/time)
        while (idx < take && !heap.isEmpty()) {
            Entry e = heap.poll();
            PlayerState ps = state.get(e.id);
            if (ps.room == e.room && ps.ts == e.ts) {
                result[idx++] = e.id;
                buffer.add(e);
            }
        }
        // push valid entries back
        for (Entry e : buffer) {
            heap.offer(e);
        }
        return result;
    }
}
