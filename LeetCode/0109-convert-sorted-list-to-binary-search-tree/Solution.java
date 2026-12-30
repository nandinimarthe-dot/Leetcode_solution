class Solution {
    private ListNode current;

    public TreeNode sortedListToBST(ListNode head) {
        if (head == null) {
            return null;
        }

        // 1. Find the total length of the linked list
        int size = 0;
        ListNode temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        // 2. Build BST by simulating inorder traversal
        current = head;
        return buildBST(0, size - 1);
    }

    private TreeNode buildBST(int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        // Build left subtree first (advances 'current' to the middle node)
        TreeNode leftChild = buildBST(left, mid - 1);

        // Current node becomes the root
        TreeNode root = new TreeNode(current.val);
        root.left = leftChild;
        current = current.next;

        // Build right subtree
        root.right = buildBST(mid + 1, right);

        return root;
    }
}