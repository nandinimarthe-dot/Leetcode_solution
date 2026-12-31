class Solution {
    public Node connect(Node root) {
        Node curr = root;
        Node dummy = new Node(0);
        Node tail = dummy;

        while (curr != null) {
            if (curr.left != null) {
                tail.next = curr.left;
                tail = tail.next;
            }
            if (curr.right != null) {
                tail.next = curr.right;
                tail = tail.next;
            }

            curr = curr.next;

            // End of current level: move to the head of the next level we just built
            if (curr == null) {
                curr = dummy.next;
                dummy.next = null;
                tail = dummy;
            }
        }

        return root;
    }
}