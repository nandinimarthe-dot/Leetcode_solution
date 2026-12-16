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
    public ListNode swapPairs(ListNode head) {
        // Dummy node acts as the predecessor to the head
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        ListNode prev = dummy;
        
        // Ensure there are at least two nodes left to swap
        while (prev.next != null && prev.next.next != null) {
            // Identify the two nodes to be swapped
            ListNode first = prev.next;
            ListNode second = prev.next.next;
            
            // Perform the pointer swap
            first.next = second.next;
            second.next = first;
            prev.next = second;
            
            // Advance prev to the end of the swapped pair
            prev = first;
        }
        
        return dummy.next;
    }
}