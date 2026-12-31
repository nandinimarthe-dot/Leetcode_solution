class Solution {
    public void flatten(TreeNode root) {
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left != null) {
                // Find the rightmost node in the left subtree
                TreeNode predecessor = curr.left;
                while (predecessor.right != null) {
                    predecessor = predecessor.right;
                }

                // Connect the original right subtree to the predecessor
                predecessor.right = curr.right;

                // Move left subtree to right and clear left pointer
                curr.right = curr.left;
                curr.left = null;
            }

            // Move to the next node in the flattened list
            curr = curr.right;
        }
    }
}