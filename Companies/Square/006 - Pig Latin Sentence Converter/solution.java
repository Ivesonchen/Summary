public class Solution {
    public String convertToPigLatin(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return sentence;
        }

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(convertWord(words[i]));
        }

        return result.toString();
    }

    private String convertWord(String word) {
        if (word.isEmpty()) {
            return word;
        }

        // Separate trailing punctuation
        String punctuation = "";
        int lastLetterIndex = word.length() - 1;
        while (lastLetterIndex >= 0 && !Character.isLetter(word.charAt(lastLetterIndex))
                && word.charAt(lastLetterIndex) != '\'') {
            lastLetterIndex--;
        }

        if (lastLetterIndex < 0) {
            return word;
        }

        if (lastLetterIndex < word.length() - 1) {
            punctuation = word.substring(lastLetterIndex + 1);
            word = word.substring(0, lastLetterIndex + 1);
        }

        // Check if first letter is uppercase
        boolean isCapitalized = Character.isUpperCase(word.charAt(0));

        String lowerWord = word.toLowerCase();

        // Check if starts with vowel
        char firstChar = lowerWord.charAt(0);
        boolean startsWithVowel = (firstChar == 'a' || firstChar == 'e' || firstChar == 'i' || firstChar == 'o'
                || firstChar == 'u');

        String transformed;
        if (startsWithVowel) {
            transformed = lowerWord + "way";
        } else {
            // Move first consonant to end and append "ay"
            transformed = lowerWord.substring(1) + lowerWord.charAt(0) + "ay";
        }

        // Apply capitalization to first letter only
        if (isCapitalized) {
            transformed = Character.toUpperCase(transformed.charAt(0)) + transformed.substring(1);
        }

        return transformed + punctuation;
    }
}
