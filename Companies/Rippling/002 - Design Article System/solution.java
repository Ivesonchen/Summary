import java.util.*;
import java.math.*;

class ArticleSystem {
    private int nextArticleId;
    private Map<Integer, Integer> articleScore;
    private TreeMap<Integer, TreeSet<Integer>> scoreMap;
    private Map<Integer, Map<Integer, Integer>> votes;
    private Map<Integer, Deque<Integer>> userFlips;

    public ArticleSystem() {
        nextArticleId = 1;
        articleScore = new HashMap<>();
        scoreMap = new TreeMap<>(Collections.reverseOrder());
        votes = new HashMap<>();
        userFlips = new HashMap<>();
    }

    public int addArticle(String articleName) {
        int id = nextArticleId;
        nextArticleId = nextArticleId + 1;

        articleScore.put(id, 0);

        if (!scoreMap.containsKey(0)) {
            scoreMap.put(0, new TreeSet<>());
        }
        scoreMap.get(0).add(id);

        votes.put(id, new HashMap<>());

        return id;
    }

    public void upvoteArticle(int articleId, int userId) {
        Map<Integer, Integer> articleVotes = votes.get(articleId);
        Integer prevVote = articleVotes.get(userId);

        if (prevVote != null && prevVote == 1) {
            return;
        }

        if (prevVote == null) {
            articleVotes.put(userId, 1);
            updateScore(articleId, 1);
        } else {
            // Flip from downvote to upvote: +2 (remove -1, add +1)
            articleVotes.put(userId, 1);
            updateScore(articleId, 2);
            recordFlip(userId, articleId);
        }
    }

    public void downvoteArticle(int articleId, int userId) {
        Map<Integer, Integer> articleVotes = votes.get(articleId);
        Integer prevVote = articleVotes.get(userId);

        if (prevVote != null && prevVote == -1) {
            return;
        }

        if (prevVote == null) {
            articleVotes.put(userId, -1);
            updateScore(articleId, -1);
        } else {
            // Flip from upvote to downvote: -2 (remove +1, add -1)
            articleVotes.put(userId, -1);
            updateScore(articleId, -2);
            recordFlip(userId, articleId);
        }
    }

    private void updateScore(int articleId, int delta) {
        int oldScore = articleScore.get(articleId);
        int newScore = oldScore + delta;

        TreeSet<Integer> oldSet = scoreMap.get(oldScore);
        oldSet.remove(articleId);
        if (oldSet.isEmpty()) {
            scoreMap.remove(oldScore);
        }

        if (!scoreMap.containsKey(newScore)) {
            scoreMap.put(newScore, new TreeSet<>());
        }
        scoreMap.get(newScore).add(articleId);

        articleScore.put(articleId, newScore);
    }

    private void recordFlip(int userId, int articleId) {
        if (!userFlips.containsKey(userId)) {
            userFlips.put(userId, new ArrayDeque<>());
        }

        Deque<Integer> flips = userFlips.get(userId);
        flips.addLast(articleId);

        // Keep only the last 3 flips
        if (flips.size() > 3) {
            flips.pollFirst();
        }
    }

    public List<Integer> getMostRecent3FlipArticle(int userId) {
        if (!userFlips.containsKey(userId)) {
            return new ArrayList<>();
        }

        // Return in reverse order (most recent first)
        List<Integer> result = new ArrayList<>(userFlips.get(userId));
        Collections.reverse(result);
        return result;
    }

    public List<Integer> getTopK(int k) {
        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, TreeSet<Integer>> entry : scoreMap.entrySet()) {
            for (int articleId : entry.getValue()) {
                result.add(articleId);
                if (result.size() == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
