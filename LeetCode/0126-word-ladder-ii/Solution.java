import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return result;
        }

        // Phase 1: BFS to build the shortest-path parent graph (DAG)
        Map<String, List<String>> parents = new HashMap<>();
        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(beginWord);
        dict.remove(beginWord);

        boolean found = false;

        while (!currentLevel.isEmpty() && !found) {
            Set<String> nextLevel = new HashSet<>();

            // Remove all words discovered in the next level only AFTER finishing the current level
            // so multiple parents on the same level can point to the same next-level word
            for (String word : currentLevel) {
                char[] chars = word.toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[i] = c;
                        String nextWord = new String(chars);

                        if (dict.contains(nextWord)) {
                            if (nextWord.equals(endWord)) {
                                found = true;
                            }
                            nextLevel.add(nextWord);
                            parents.computeIfAbsent(nextWord, k -> new ArrayList<>()).add(word);
                        }
                    }

                    chars[i] = original;
                }
            }

            dict.removeAll(nextLevel);
            currentLevel = nextLevel;
        }

        // Phase 2: Backtrack from endWord to beginWord using the parent map
        if (found) {
            LinkedList<String> path = new LinkedList<>();
            path.add(endWord);
            backtrack(endWord, beginWord, parents, path, result);
        }

        return result;
    }

    private void backtrack(String word, String beginWord, Map<String, List<String>> parents,
                           LinkedList<String> path, List<List<String>> result) {
        if (word.equals(beginWord)) {
            result.add(new ArrayList<>(path));
            return;
        }

        List<String> wordParents = parents.get(word);
        if (wordParents == null) return;

        for (String parent : wordParents) {
            path.addFirst(parent);
            backtrack(parent, beginWord, parents, path, result);
            path.removeFirst();
        }
    }
}