import java.util.*;

class Note {
    String title;
    String content;
    final int createdAt;
    int updatedAt;

    Note(String title, String content, int createdAt, int updatedAt) {
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}

class SecondBrainSystem {
    private final Map<String, Note> notes;
    private final Map<String, String> titleIndex; // lower(title) -> noteId
    private int counter;

    public SecondBrainSystem() {
        this.notes = new HashMap<>();
        this.titleIndex = new HashMap<>();
        this.counter = 1;
    }

    public String createNote(int timestamp, String title, String content) {
        if (title.isEmpty()) {
            return "";
        }

        String key = title.toLowerCase();
        if (titleIndex.containsKey(key)) {
            return "";
        }

        String noteId = "note" + counter;
        counter++;

        notes.put(noteId, new Note(title, content, timestamp, timestamp));
        titleIndex.put(key, noteId);

        return noteId;
    }

    public String getNote(int timestamp, String noteId) {
        Note note = notes.get(noteId);
        if (note == null) {
            return "";
        }

        return String.join("|", noteId, note.title, note.content, String.valueOf(note.createdAt),
                String.valueOf(note.updatedAt), "default");
    }

    public boolean updateNote(int timestamp, String noteId, String title, String content) {
        if (!notes.containsKey(noteId) || title.isEmpty()) {
            return false;
        }

        String newKey = title.toLowerCase();
        String existing = titleIndex.get(newKey);
        if (existing != null && !existing.equals(noteId)) {
            return false;
        }

        Note note = notes.get(noteId);
        String oldKey = note.title.toLowerCase();

        if (!oldKey.equals(newKey)) {
            titleIndex.remove(oldKey);
            titleIndex.put(newKey, noteId);
        }

        note.title = title;
        note.content = content;
        note.updatedAt = timestamp;

        return true;
    }

    public boolean deleteNote(int timestamp, String noteId) {
        Note note = notes.get(noteId);
        if (note == null) {
            return false;
        }

        titleIndex.remove(note.title.toLowerCase());
        notes.remove(noteId);

        return true;
    }
}
