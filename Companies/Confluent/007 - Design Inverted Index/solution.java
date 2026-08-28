import java.util.*;
import java.math.*;

class DocumentLibrary {
    Map<String, Set<Pair>> map;

    public DocumentLibrary(List<List<String>> documents) {
        map = new HashMap<>();

        // Build inverted index map with word position
        for (List<String> doc : documents) {
            String docId = doc.get(0); // Convert document ID to integer
            String text = doc.get(1).replaceAll("[.,?!]", "").toLowerCase(); // Ignore special characters
            String[] words = text.split(" ");

            for (int j = 0; j < words.length; j++) {
                map.putIfAbsent(words[j], new HashSet<>());
                map.get(words[j]).add(new Pair(docId, j));
            }
        }
    }
    

    public List<String> search(String phrase) {
        if (phrase == null || phrase.length() == 0) {
            return new ArrayList<>();
        }

        // Search for the pairs that match the first word as candidates
        String[] phraseWords = phrase.toLowerCase().split(" ");
        if (!map.containsKey(phraseWords[0])) {
            return new ArrayList<>();
        }
        Set<Pair> candidates = map.get(phraseWords[0]);

        // From the second word, filter the candidates
        for (int i = 1; i < phraseWords.length; i++) {
            Set<Pair> phraseWordIdx = map.getOrDefault(phraseWords[i], new HashSet<>());
            Set<Pair> newCandidates = new HashSet<>();
            for (Pair pair : candidates) {
                Pair nextWordIdx = new Pair(pair.docId, pair.wordIdx + 1);

                if (phraseWordIdx.contains(nextWordIdx)) {
                    newCandidates.add(nextWordIdx);
                }
            }
            candidates = newCandidates;
        }

        // Convert result from set to list, remove duplicates docId
        Set<String> matchingDocuments = new HashSet<>();
        for (Pair wordIdx : candidates) {
            matchingDocuments.add(wordIdx.docId);
        }

        return new ArrayList<>(matchingDocuments);
    }
}

class Pair {
    String docId;
    int wordIdx;

    public Pair(String docId, int wordIdx) {
        this.docId = docId;
        this.wordIdx = wordIdx;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pair pair = (Pair) obj;
        return Objects.equals(docId, pair.docId) && wordIdx == pair.wordIdx;
    }

    @Override
    public int hashCode() {
        return Objects.hash(docId, wordIdx);
    }
}
