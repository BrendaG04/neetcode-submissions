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
        

        //two pointer method

        ListNode walker = head;
        ListNode prev = null;
        ListNode temp;

        while (walker != null){
            temp = walker.next;
            walker.next = prev;
            prev = walker;
            walker = temp; 
        }
        return prev;
    }
}
