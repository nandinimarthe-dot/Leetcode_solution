import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        dfs(root, targetSum, currentPath, result);
        return result;
    }

    private void dfs(TreeNode node, int remainingSum, List<Integer> currentPath, List<List<Integer>> result) {
        if (node == null) {
            return;
        }

        currentPath.add(node.val);

        // If we are at a leaf and the sum matches, save a snapshot of the current path
        if (node.left == null && node.right == null && remainingSum == node.val) {
            result.add(new ArrayList<>(currentPath));
        } else {
            int nextSum = remainingSum - node.val;
            dfs(node.left, nextSum, currentPath, result);
            dfs(node.right, nextSum, currentPath, result);
        }

        // Backtrack to restore currentPath for sibling branches
        currentPath.remove(currentPath.size() - 1);
    }
}