class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy; // Last confirmed distinct node
        ListNode curr = head;

        while (curr != null) {
            // Check if current node starts a duplicate sequence
            if (curr.next != null && curr.val == curr.next.val) {
                // Skip all nodes with this duplicate value
                while (curr.next != null && curr.val == curr.next.val) {
                    curr = curr.next;
                }
                // Connect prev to the node right after the duplicate group
                prev.next = curr.next;
            } else {
                // Node is distinct; advance prev
                prev = prev.next;
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}