/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        // Pointer immediately before the current k-group
        ListNode groupPrev = dummy;

        while (true) {
            // 1. Find the k-th node from groupPrev
            ListNode kth = getKthNode(groupPrev, k);
            if (kth == null) {
                break; // Fewer than k nodes left; leave them untouched
            }
            
            ListNode groupNext = kth.next; // First node of the NEXT group

            // 2. Reverse the current k-group
            // Start prev at groupNext so the first node of the group points to groupNext after reversal
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            
            while (curr != groupNext) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            // 3. Reconnect the reversed group and advance groupPrev
            // groupPrev.next was the start of the group, so it is now the TAIL
            ListNode newGroupTail = groupPrev.next;
            groupPrev.next = kth; // kth is now the HEAD of the reversed group
            groupPrev = newGroupTail;
        }

        return dummy.next;
    }

    private ListNode getKthNode(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }
}