import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || s.isEmpty() || words == null || words.length == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int totalWords = words.length;
        int windowLen = wordLen * totalWords;

        if (s.length() < windowLen) {
            return result;
        }

        Map<String, Integer> wordCount = new HashMap<>();
        for (String w : words) {
            wordCount.put(w, wordCount.getOrDefault(w, 0) + 1);
        }

        // Slide across each possible starting alignment (0 to wordLen - 1)
        for (int i = 0; i < wordLen; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = i;
            int matchedWords = 0;

            for (int right = i; right <= s.length() - wordLen; right += wordLen) {
                String currentWord = s.substring(right, right + wordLen);

                if (wordCount.containsKey(currentWord)) {
                    seen.put(currentWord, seen.getOrDefault(currentWord, 0) + 1);
                    matchedWords++;

                    // Shrink the window from the left if we have too many occurrences of currentWord
                    while (seen.get(currentWord) > wordCount.get(currentWord)) {
                        String leftWord = s.substring(left, left + wordLen);
                        seen.put(leftWord, seen.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }

                    if (matchedWords == totalWords) {
                        result.add(left);
                    }
                } else {
                    // Invalid word encountered: reset the window
                    seen.clear();
                    matchedWords = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}