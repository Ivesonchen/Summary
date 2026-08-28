import java.util.*;
import java.math.*;

class LogsAndQueries {
    private int queryCounter;
    private Map<Integer, Map<String, Integer>> queryWordCounts; // qid -> Counter(tokens)
    private Map<String, Set<Integer>> invertedIndex; // token -> set(qid)
    private Map<String, Integer> queryMap; // normalizedKey -> qid
    private List<String> results;
    
    public LogsAndQueries() {
        this.queryCounter = 0;
        this.queryWordCounts = new HashMap<>();
        this.invertedIndex = new HashMap<>();
        this.queryMap = new HashMap<>();
        this.results = new ArrayList<>();
    }
    
    private List<String> tokenize(String text) {
        List<String> words = new ArrayList<>();
        StringBuilder buf = new StringBuilder();
        
        for (char ch : text.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                buf.append(Character.toLowerCase(ch));
            } else {
                if (buf.length() > 0) {
                    words.add(buf.toString());
                    buf.setLength(0);
                }
            }
        }
        if (buf.length() > 0) {
            words.add(buf.toString());
        }
        return words;
    }
    
    private Map<String, Integer> countWords(List<String> tokens) {
        Map<String, Integer> count = new HashMap<>();
        for (String token : tokens) {
            count.put(token, count.getOrDefault(token, 0) + 1);
        }
        return count;
    }
    
    private void processEntry(String entry) {
        if (entry.startsWith("Q: ")) {
            String queryRaw = entry.substring(3).strip();
            List<String> tokens = tokenize(queryRaw);
            
            List<String> sortedTokens = new ArrayList<>(tokens);
            Collections.sort(sortedTokens);
            String normalizedKey = String.join(" ", sortedTokens);
            
            int qid;
            if (queryMap.containsKey(normalizedKey)) {
                // Reuse existing QID
                qid = queryMap.get(normalizedKey);
            } else {
                // Register new QID
                queryCounter++;
                qid = queryCounter;
                queryMap.put(normalizedKey, qid);
                
                Map<String, Integer> wordCount = countWords(tokens);
                queryWordCounts.put(qid, wordCount);
                
                // Update inverted index
                for (String word : wordCount.keySet()) {
                    invertedIndex.computeIfAbsent(word, k -> new HashSet<>()).add(qid);
                }
            }
            
            results.add("ACK: " + queryRaw + "; QID=" + qid);
            
        } else if (entry.startsWith("L: ")) {
            String logRaw = entry.substring(3).strip();
            Map<String, Integer> logCount = countWords(tokenize(logRaw));
            
            Set<Integer> candidates = new HashSet<>();
            for (String word : logCount.keySet()) {
                if (invertedIndex.containsKey(word)) {
                    candidates.addAll(invertedIndex.get(word));
                }
            }
            
            List<Integer> matched = new ArrayList<>();
            for (int qid : candidates) {
                Map<String, Integer> qCount = queryWordCounts.get(qid);
                
                // Check if log contains all query words with sufficient frequency
                boolean isMatch = true;
                for (Map.Entry<String, Integer> wordEntry : qCount.entrySet()) {
                    String word = wordEntry.getKey();
                    int neededCount = wordEntry.getValue();
                    if (logCount.getOrDefault(word, 0) < neededCount) {
                        isMatch = false;
                        break;
                    }
                }
                
                if (isMatch) {
                    matched.add(qid);
                }
            }
            
            Collections.sort(matched);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < matched.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(matched.get(i));
            }
            String idsStr = sb.toString();
            results.add("M: " + logRaw + "; Q=" + idsStr);
        }
    }

    public List<String> processLogsAndQueries(List<String> logs_and_queries) {
        for (String entry : logs_and_queries) {
            processEntry(entry);
        }
        return results;
    }
}
