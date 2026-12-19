
package wordcounter;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Locale;

public class WordAnalyzer {

    private String text;

    // Constructor
    public WordAnalyzer(String text) {
        this.text = text;
    }

    // Convert text into lowercase words
    private String[] getWords() {

        return text.toLowerCase(Locale.ROOT)
                .split("[^\\p{L}\\p{N}]+");
    }

    // Count total words
    public int countWords() {

        int count = 0;

        for (String word : getWords()) {

            if (!word.isEmpty()) {
                count++;
            }
        }

        return count;
    }

    // Count total characters
    public int countCharacters() {

        return text.length();
    }

    // Count total sentences
    public int countSentences() {

        if (text.trim().isEmpty()) {
            return 0;
        }

        String[] sentences = text.trim().split("[.!?]+");

        int count = 0;

        for (String sentence : sentences) {

            if (!sentence.trim().isEmpty()) {
                count++;
            }
        }

        return count;
    }

    // Count unique words
    public int countUniqueWords() {

        Set<String> uniqueWords = new HashSet<>();

        for (String word : getWords()) {

            if (!word.isEmpty()) {
                uniqueWords.add(word);
            }
        }

        return uniqueWords.size();
    }

    // Calculate word frequency
    public Map<String, Integer> getWordFrequency() {

        Map<String, Integer> frequency =
                new LinkedHashMap<>();

        for (String word : getWords()) {

            if (!word.isEmpty()) {

                frequency.put(
                        word,
                        frequency.getOrDefault(word, 0) + 1
                );
            }
        }

        return frequency;
    }

    // Find the most frequently used word
    public String getMostFrequentWord() {

        Map<String, Integer> frequency = getWordFrequency();

        if (frequency.isEmpty()) {
            return "No Words Found";
        }

        String mostFrequent = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry :
                frequency.entrySet()) {

            if (entry.getValue() > maxCount) {

                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        return mostFrequent + " (" + maxCount + " times)";
    }
}
