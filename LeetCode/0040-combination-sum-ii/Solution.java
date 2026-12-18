import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // Sort to group duplicates and allow early pruning
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start,
                           List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current)); // Add a copy of the valid combination
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Skip duplicate candidates at the same recursion level to avoid duplicate combinations
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Since the array is sorted, no later candidate can fit either
            if (candidates[i] > remaining) {
                break;
            }

            current.add(candidates[i]);
            // Pass 'i + 1' because each number can only be used once
            backtrack(candidates, remaining - candidates[i], i + 1, current, result);
            current.remove(current.size() - 1); // Undo choice (backtrack)
        }
    }
}