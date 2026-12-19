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
    public ListNode reverseList(ListNode head) {
        
        // [0 -> 1 -> 2 -> 3] 
        //O(n)
        //O(1)
        //edge case
        if (head == null){
            return null;
        }
        //change head to tail
        //chaneg tail to head
        //update each pointer

        ListNode walker = head;
        ListNode prev = null;
        ListNode temp ; 

        while (walker != null){
            temp = walker.next;
            walker.next = prev;
            prev = walker;
            walker = temp;
        }
        return prev;

    }
}
