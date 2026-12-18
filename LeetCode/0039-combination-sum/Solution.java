import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // Sort to enable early pruning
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
            // Since the array is sorted, no later candidate can fit either
            if (candidates[i] > remaining) {
                break;
            }

            current.add(candidates[i]);
            // Pass 'i' (not 'i + 1') because the same number can be reused
            backtrack(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1); // Undo choice (backtrack)
        }
    }
}