import java.util.*;

class Solution {

    public List<String> formatArticles(List<String> articles, int maxWidth) {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < articles.size(); i++) {
            if (i > 0) {
                result.add("----");
            }
            wrapArticle(articles.get(i), maxWidth, result);
        }

        return result;
    }

    private void wrapArticle(String article, int maxWidth, List<String> lines) {
        List<String> articleLines = new ArrayList<>();
        String[] words = article.split(" ");
        StringBuilder current = new StringBuilder(words[0]);

        for (int i = 1; i < words.length; i++) {
            String word = words[i];
            int projectedLen = current.length() + 1 + word.length();

            if (startsWithPunctuation(word)) {
                // punctuation-starting word must not open a new line
                current.append(" ").append(word);
            } else if (projectedLen <= maxWidth) {
                current.append(" ").append(word);
            } else {
                articleLines.add(current.toString());
                current = new StringBuilder(word);
            }
        }

        articleLines.add(current.toString());
        rebalanceSingleWordLines(articleLines, maxWidth);
        lines.addAll(articleLines);
    }

    private void rebalanceSingleWordLines(List<String> articleLines, int maxWidth) {
        for (int i = 1; i < articleLines.size(); i++) {
            String current = articleLines.get(i);
            String previous = articleLines.get(i - 1);
            String[] currentWords = current.split(" ");
            String[] previousWords = previous.split(" ");

            if (currentWords.length != 1 || previousWords.length < 3) {
                continue;
            }

            String borrowedWord = previousWords[previousWords.length - 1];
            String candidateCurrent = borrowedWord + " " + current;

            if (!startsWithPunctuation(borrowedWord) && candidateCurrent.length() <= maxWidth) {
                articleLines.set(i - 1, previous.substring(0, previous.length() - borrowedWord.length() - 1));
                articleLines.set(i, candidateCurrent);
            }
        }
    }

    private boolean startsWithPunctuation(String word) {
        char first = word.charAt(0);
        return first == '.' || first == ',' || first == '!'
            || first == '?' || first == ';' || first == ':';
    }
}
