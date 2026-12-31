class Solution {
    public Node connect(Node root) {
        if (root == null) {
            return null;
        }

        Node levelStart = root;

        // Stop when we reach the leaf level (since there are no children below to connect)
        while (levelStart.left != null) {
            Node curr = levelStart;

            while (curr != null) {
                // 1. Connect left child to right child of the same parent
                curr.left.next = curr.right;

                // 2. Connect right child to the left child of the parent's next node
                if (curr.next != null) {
                    curr.right.next = curr.next.left;
                }

                curr = curr.next;
            }

            // Move to the leftmost node of the next level
            levelStart = levelStart.left;
        }

        return root;
    }
}