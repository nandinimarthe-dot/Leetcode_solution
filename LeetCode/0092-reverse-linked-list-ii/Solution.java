class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        // 1. Move prev to the node right before position 'left'
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // 2. 'curr' will end up at the tail of the reversed sublist
        ListNode curr = prev.next;

        // 3. Repeatedly move the node after 'curr' to the front of the sublist (right after 'prev')
        for (int i = 0; i < right - left; i++) {
            ListNode nextNode = curr.next;
            curr.next = nextNode.next;
            nextNode.next = prev.next;
            prev.next = nextNode;
        }

        return dummy.next;
    }
}