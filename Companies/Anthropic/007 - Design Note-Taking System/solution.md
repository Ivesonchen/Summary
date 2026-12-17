# Design Note-Taking System

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/69b351ffa4e93c007df404fd/practice?questionId=69b35205a4e93c007df404fe |

## Problem

Design and implement a note-taking system called `SecondBrainSystem` that manages personal notes with CRUD operations. The system operates entirely in memory and assigns each note a **unique** identifier. Notes are searchable by their identifiers and include metadata that tracks their creation and modification times.

Implement the `SecondBrainSystem` class:

- `SecondBrainSystem()` Initializes an empty note-taking system.

- `String createNote(int timestamp, String title, String content)` Creates a new note with the specified `title` and `content`. The `title` must be **non-empty**. The note ID is generated automatically in the format `note<N>` where `N` is sequential, starting from `1`. Both `createdAt` and `updatedAt` fields are set to the given `timestamp`.
  - Returns the assigned note ID (e.g., `"note1"`, `"note2"`) if successful.
  - Returns an empty string `""` if `title` is empty or a note with the same `title` already exists (case-insensitive match).

- `String getNote(int timestamp, String noteId)` Retrieves the specified note as a pipe-delimited string in the format `"<noteId>|<title>|<content>|<createdAt>|<updatedAt>|<workspace>"`. At this level, all notes belong to a workspace called `"default"`. Whitespaces within `title` and `content` are preserved exactly as stored. For example: `"note1|My Title|Some content|1|1|default"`.
  - Returns the pipe-delimited note string if the note exists.
  - Returns an empty string `""` if the note does not exist.

- `boolean updateNote(int timestamp, String noteId, String title, String content)` Updates the `title` and `content` of an existing note identified by `noteId`. The `title` must be **non-empty**. The `updatedAt` timestamp is set to the provided `timestamp`.
  - Returns `true` if successful.
  - Returns `false` if the note does not exist, `title` is empty, or `title` conflicts with another existing note (case-insensitive).

- `boolean deleteNote(int timestamp, String noteId)` Deletes the note identified by `noteId`. When a note is deleted, its title becomes available for reuse.
  - Returns `true` if the note existed and was deleted.
  - Returns `false` if the note does not exist.

**Constraints:**
- 1 ≤ `timestamp` ≤ 10<sup>9</sup>
- 0 ≤ `title.length()` ≤ 100
- 0 ≤ `content.length()` ≤ 10<sup>4</sup>
- 1 ≤ noteId sequential number ≤ 10<sup>4</sup>
- All strings contain only valid ASCII characters.
- No pipe character (`'|'`) will appear in `title` or `content`.

**Example:**
> **Input:**
> ["SecondBrainSystem", "createNote", "createNote", "createNote", "createNote", "updateNote", "updateNote", "updateNote", "updateNote", "updateNote", "getNote", "updateNote", "deleteNote", "deleteNote", "getNote"]
>
> [[],
&nbsp;[1, "Quick Ideas", "Idea 1"],
&nbsp;[2, "quick ideas", "Duplicate?"],
&nbsp;[3, "", "Empty title"],
&nbsp;[4, "Meeting Notes", "Discuss X"],
&nbsp;[5, "note2", "Meeting Notes", "Keep same title, update content"],
&nbsp;[6, "note2", "", "Try empty title"],
&nbsp;[7, "note2", "Meeting Notes", "Same-title update with new content"],
&nbsp;[8, "note2", "Quick Ideas", "Should fail: title taken"],
&nbsp;[9, "note2", "Random Note", "Title successfully changed"],
&nbsp;[10, "note2"],
&nbsp;[11, "note99", "Ghost Note", "Should fail: non-existent note"],
&nbsp;[12, "note2"],
&nbsp;[13, "note2"],
&nbsp;[14, "note2"]]
>
> **Output:**
> [null, "note1", "", "", "note2", true, false, true, false, true, "note2|Random Note|Title successfully changed|4|9|default", false, true, false, ""]
>
> **Explanation:**
> - `SecondBrainSystem sys = new SecondBrainSystem();`
> - `sys.createNote(1, "Quick Ideas", "Idea 1");` // Returns "note1". The first note is created with ID "note1".
> - `sys.createNote(2, "quick ideas", "Duplicate?");` // Returns "". Title "quick ideas" conflicts with existing "Quick Ideas" (case-insensitive).
> - `sys.createNote(3, "", "Empty title");` // Returns "". Empty titles are not allowed.
> - `sys.createNote(4, "Meeting Notes", "Discuss X");` // Returns "note2". Second note created successfully.
> - `sys.updateNote(5, "note2", "Meeting Notes", "Keep same title, update content");` // Returns true. Content updated, title unchanged.
> - `sys.updateNote(6, "note2", "", "Try empty title");` // Returns false. Empty titles are not allowed.
> - `sys.updateNote(7, "note2", "Meeting Notes", "Same-title update with new content");` // Returns true. Same title, content updated again.
> - `sys.updateNote(8, "note2", "Quick Ideas", "Should fail: title taken");` // Returns false. Title "Quick Ideas" is owned by "note1".
> - `sys.updateNote(9, "note2", "Random Note", "Title successfully changed");` // Returns true. Title changed to "Random Note", freeing "Meeting Notes".
> - `sys.getNote(10, "note2");` // Returns "note2|Random Note|Title successfully changed|4|9|default". The note shows current state: created at timestamp 4, updated at timestamp 9.
> - `sys.updateNote(11, "note99", "Ghost Note", "Should fail: non-existent note");` // Returns false. Note "note99" does not exist.
> - `sys.deleteNote(12, "note2");` // Returns true. Note "note2" deleted successfully.
> - `sys.deleteNote(13, "note2");` // Returns false. Note "note2" no longer exists.
> - `sys.getNote(14, "note2");` // Returns "". Note "note2" has been deleted.

## 推荐算法

**分开保存原始笔记和不分大小写的标题索引**

标题要忽略大小写判重，显示时却必须保留大小写和空格。编号表保存原文和时间，标题表只记录小写标题属于谁。先检查冲突再更新两张表，失败就不会丢掉旧标题。

单个标题最长 L，返回字符串长 b，全部笔记内容及索引共 S。创建、更新、删除平均时间 O(L + 1)，读取平均时间 O(b + 1)，存储空间 O(S)。

## 伪代码

```text
创建时，标题为空串或小写标题已占用就返回空字符串
    分配从 note1 开始的新编号，创建时间和修改时间都设为当前时间戳
    保存原文，登记标题到编号的映射，返回编号
查询时，不存在就返回空字符串，否则按 编号|标题|正文|创建时间|修改时间|default 返回
更新时，编号无效、标题为空串或属于其他笔记，都返回假
    小写标题改变时替换索引，再更新标题、正文和修改时间，保留创建时间并返回真
删除时，找不到就返回假，否则删除笔记并释放标题，返回真
```

## Solution

```java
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
```

## Signature

```java
public String createNote(int timestamp, String title, String content)
public String getNote(int timestamp, String noteId)
public boolean updateNote(int timestamp, String noteId, String title, String content)
public boolean deleteNote(int timestamp, String noteId)
```

## Test cases

**Case 1**

```
# SecondBrainSystem
Expected: null
# createNote
Input:    timestamp = 1
Input:    title = "Quick Ideas"
Input:    content = "Idea 1"
Expected: "note1"
# createNote
Input:    timestamp = 2
Input:    title = "quick ideas"
Input:    content = "Duplicate?"
Expected: ""
# createNote
Input:    timestamp = 3
Input:    title = ""
Input:    content = "Empty title"
Expected: ""
# createNote
Input:    timestamp = 4
Input:    title = "Meeting Notes"
Input:    content = "Discuss X"
Expected: "note2"
# updateNote
Input:    timestamp = 5
Input:    noteId = "note2"
Input:    title = "Meeting Notes"
Input:    content = "Keep same title, update content"
Expected: true
# updateNote
Input:    timestamp = 6
Input:    noteId = "note2"
Input:    title = ""
Input:    content = "Try empty title"
Expected: false
# updateNote
Input:    timestamp = 7
Input:    noteId = "note2"
Input:    title = "Meeting Notes"
Input:    content = "Same-title update with new content"
Expected: true
# updateNote
Input:    timestamp = 8
Input:    noteId = "note2"
Input:    title = "Quick Ideas"
Input:    content = "Should fail: title taken"
Expected: false
# updateNote
Input:    timestamp = 9
Input:    noteId = "note2"
Input:    title = "Random Note"
Input:    content = "Title successfully changed"
Expected: true
# getNote
Input:    timestamp = 10
Input:    noteId = "note2"
Expected: "note2|Random Note|Title successfully changed|4|9|default"
# updateNote
Input:    timestamp = 11
Input:    noteId = "note99"
Input:    title = "Ghost Note"
Input:    content = "Should fail: non-existent note"
Expected: false
# deleteNote
Input:    timestamp = 12
Input:    noteId = "note2"
Expected: true
# deleteNote
Input:    timestamp = 13
Input:    noteId = "note2"
Expected: false
# getNote
Input:    timestamp = 14
Input:    noteId = "note2"
Expected: ""
```

**Case 2**

```
# SecondBrainSystem
Expected: null
# createNote
Input:    timestamp = 1
Input:    title = "Alpha"
Input:    content = "content a"
Expected: "note1"
# createNote
Input:    timestamp = 2
Input:    title = "Beta"
Input:    content = "content b"
Expected: "note2"
# updateNote
Input:    timestamp = 3
Input:    noteId = "note1"
Input:    title = "Beta"
Input:    content = "x"
Expected: false
# updateNote
Input:    timestamp = 4
Input:    noteId = "note2"
Input:    title = "Alpha"
Input:    content = "y"
Expected: false
# updateNote
Input:    timestamp = 5
Input:    noteId = "note1"
Input:    title = "Gamma"
Input:    content = "z"
Expected: true
# createNote
Input:    timestamp = 6
Input:    title = "Alpha"
Input:    content = "reclaimed"
Expected: "note3"
# getNote
Input:    timestamp = 7
Input:    noteId = "note1"
Expected: "note1|Gamma|z|1|5|default"
# getNote
Input:    timestamp = 8
Input:    noteId = "note3"
Expected: "note3|Alpha|reclaimed|6|6|default"
```

**Case 3**

```
# SecondBrainSystem
Expected: null
# createNote
Input:    timestamp = 1
Input:    title = "Temp"
Input:    content = "will be deleted"
Expected: "note1"
# deleteNote
Input:    timestamp = 2
Input:    noteId = "note1"
Expected: true
# createNote
Input:    timestamp = 3
Input:    title = "Temp"
Input:    content = "recycled title"
Expected: "note2"
# getNote
Input:    timestamp = 4
Input:    noteId = "note1"
Expected: ""
# getNote
Input:    timestamp = 5
Input:    noteId = "note2"
Expected: "note2|Temp|recycled title|3|3|default"
# createNote
Input:    timestamp = 6
Input:    title = "TEMP"
Input:    content = "case conflict"
Expected: ""
```

**Case 4**

```
# SecondBrainSystem
Expected: null
# createNote
Input:    timestamp = 1
Input:    title = "Alpha"
Input:    content = "first"
Expected: "note1"
# createNote
Input:    timestamp = 2
Input:    title = "Beta"
Input:    content = "second"
Expected: "note2"
# updateNote
Input:    timestamp = 3
Input:    noteId = "note2"
Input:    title = "Gamma"
Input:    content = "renamed to gamma"
Expected: true
# updateNote
Input:    timestamp = 4
Input:    noteId = "note1"
Input:    title = "Beta"
Input:    content = "took freed beta"
Expected: true
# getNote
Input:    timestamp = 5
Input:    noteId = "note1"
Expected: "note1|Beta|took freed beta|1|4|default"
# createNote
Input:    timestamp = 6
Input:    title = "Alpha"
Input:    content = "reclaim alpha"
Expected: "note3"
# getNote
Input:    timestamp = 7
Input:    noteId = "note3"
Expected: "note3|Alpha|reclaim alpha|6|6|default"
# updateNote
Input:    timestamp = 8
Input:    noteId = "note3"
Input:    title = "Gamma"
Input:    content = "should fail"
Expected: false
# updateNote
Input:    timestamp = 9
Input:    noteId = "note2"
Input:    title = "Alpha"
Input:    content = "should fail"
Expected: false
```

**Case 5**

```
# SecondBrainSystem
Expected: null
# getNote
Input:    timestamp = 1
Input:    noteId = "note99"
Expected: ""
# updateNote
Input:    timestamp = 2
Input:    noteId = "note99"
Input:    title = "Ghost"
Input:    content = "content"
Expected: false
# deleteNote
Input:    timestamp = 3
Input:    noteId = "note99"
Expected: false
# createNote
Input:    timestamp = 4
Input:    title = "Real Note"
Input:    content = "content"
Expected: "note1"
# deleteNote
Input:    timestamp = 5
Input:    noteId = "note1"
Expected: true
# getNote
Input:    timestamp = 6
Input:    noteId = "note1"
Expected: ""
# updateNote
Input:    timestamp = 7
Input:    noteId = "note1"
Input:    title = "Real Note"
Input:    content = "try update deleted"
Expected: false
# deleteNote
Input:    timestamp = 8
Input:    noteId = "note1"
Expected: false
# createNote
Input:    timestamp = 9
Input:    title = "Real Note"
Input:    content = "new owner"
Expected: "note2"
# getNote
Input:    timestamp = 10
Input:    noteId = "note2"
Expected: "note2|Real Note|new owner|9|9|default"
```
