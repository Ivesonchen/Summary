# Music Player

| Field | Value |
| --- | --- |
| Company | Rippling |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/rippling/coding-questions/691e1b1f08ad7861624b5692/practice?questionId=691e23ea08ad7861624b569b |

## Problem

You are tasked with implementing the analytics core for a cloud-based music player platform. Your system must efficiently record song additions, user plays, and generate reports summarizing song popularity by **distinct** users. All data is stored in memory. You may assume all song and user IDs provided to the methods are valid.

Implement the `MusicPlayer` class:

* `MusicPlayer()`
  Initializes the music player system.

* `int addSong(String songTitle)`
  Adds a song with the given `songTitle` to the library. Returns the **unique** `songId` assigned to this song. The first song added receives `songId = 1`, with each subsequent song assigned the next incremental integer.

* `void playSong(int songId, int userId)`
  Records that a user with `userId` has streamed the song with `songId`.

* `List<String> printAnalyticsSummary()`
  Returns a list summarizing the analytics, each element is a string in the following format: `"<songTitle>:<count>"`, where `songTitle` is the name of the song, and `count` is the number of **distinct** users who have played that song.
  * The result should be sorted in **descending** order by unique user count.
  * If two songs have the same listener count, order them by the title  **lexicographically**.

**Constraints:**

* 1 ≤ `userId` ≤ 10⁹
* 1 ≤ `songId` ≤ 10⁶
* All operations are called in a valid sequence (e.g., `playSong` is only called with an existing `songId`).

**Example**

> **Input:**
> ["MusicPlayer", "addSong", "playSong", "playSong", "addSong", "playSong", "addSong", "printAnalyticsSummary"]
> [[], ["Song A"], [1, 100], [1, 101], ["Song B"], [2, 100], ["Song C"], []]
>
> **Output:**
> [null, 1, null, null, 2, null, 3, [["Song A", "2"], ["Song B", "1"], ["Song C", "0"]]]
>
> **Explanation:**
>
> * `MusicPlayer player = new MusicPlayer();`
> * `player.addSong("Song A");` // Returns 1. "Song A" is assigned with ID 1.
> * `player.playSong(1, 100);`
> * `player.playSong(1, 101);`
> * `player.addSong("Song B");` // Returns 2.
> * `player.playSong(2, 100);`
> * `player.addSong("Song C");` // Returns 3.
> * `player.printAnalyticsSummary();` // Returns [["Song A", "2"], ["Song B", "1"], ["Song C", "0"]]. The list is sorted in descending order of unique user count.

## 推荐算法

**按歌曲编号维护听众集合，生成报表时按人数排名**

热度取决于有多少不同用户听过歌，而不是播放次数。把用户编号加入对应歌曲的集合，重复播放不会增加人数。歌曲登记时就建立空集合，因此没有人听过的歌也会以 0 人进入报表。

设有 n 首歌、p 个不同的歌曲与听众组合。按定长歌名计，加歌和播放平均时间 O(1)，生成报表时间 O(n log n)，状态空间 O(n + p)，报表所需空间 O(n)。

## 伪代码

```text
加歌时从 1 起顺次分配歌曲编号
    存下歌名并建立空听众集合，返回新编号
记录播放时，把用户编号加入这首歌的听众集合
生成报表时，逐首取出歌名和听众集合大小
    按人数从多到少排序，同人数时按歌名字典序升序排列
    将每项写成「歌名:人数」，冒号后不加空格
返回排好的文本列表
```

## Solution

```java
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
```

## Signature

```java
public int addSong(String songTitle)
public void playSong(int songId, int userId)
public List<String> printAnalyticsSummary()
```

## Test cases

**Case 1**

```
# MusicPlayer
Expected: null
# addSong
Input:    songTitle = "Song A"
Expected: 1
# playSong
Input:    songId = 1
Input:    userId = 100
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 101
Expected: null
# addSong
Input:    songTitle = "Song B"
Expected: 2
# playSong
Input:    songId = 2
Input:    userId = 100
Expected: null
# addSong
Input:    songTitle = "Song C"
Expected: 3
# printAnalyticsSummary
Expected: ["Song A:2", "Song B:1", "Song C:0"]
```

**Case 2**

```
# MusicPlayer
Expected: null
# addSong
Input:    songTitle = "Favorite Song"
Expected: 1
# playSong
Input:    songId = 1
Input:    userId = 500
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 500
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 500
Expected: null
# printAnalyticsSummary
Expected: ["Favorite Song:1"]
```

**Case 3**

```
# MusicPlayer
Expected: null
# addSong
Input:    songTitle = "Hit Song"
Expected: 1
# playSong
Input:    songId = 1
Input:    userId = 1
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 2
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 3
Expected: null
# addSong
Input:    songTitle = "Popular Track"
Expected: 2
# playSong
Input:    songId = 2
Input:    userId = 1
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 4
Expected: null
# playSong
Input:    songId = 2
Input:    userId = 2
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 5
Expected: null
# playSong
Input:    songId = 1
Input:    userId = 1
Expected: null
# playSong
Input:    songId = 2
Input:    userId = 3
Expected: null
# playSong
Input:    songId = 2
Input:    userId = 4
Expected: null
# addSong
Input:    songTitle = "Rising Star"
Expected: 3
# playSong
Input:    songId = 3
Input:    userId = 10
Expected: null
# playSong
Input:    songId = 3
Input:    userId = 11
Expected: null
# playSong
Input:    songId = 3
Input:    userId = 12
Expected: null
# addSong
Input:    songTitle = "Niche Song"
Expected: 4
# playSong
Input:    songId = 4
Input:    userId = 20
Expected: null
# addSong
Input:    songTitle = "Underground"
Expected: 5
# printAnalyticsSummary
Expected: ["Hit Song:5", "Popular Track:4", "Rising Star:3", "Niche Song:1", "Underground:0"]
```

**Case 4**

```
# MusicPlayer
Expected: null
# addSong
Input:    songTitle = "Single Song"
Expected: 1
# printAnalyticsSummary
Expected: ["Single Song:0"]
```

**Case 5**

```
# MusicPlayer
Expected: null
# addSong
Input:    songTitle = "Only Song"
Expected: 1
# playSong
Input:    songId = 1
Input:    userId = 999
Expected: null
# printAnalyticsSummary
Expected: ["Only Song:1"]
```
