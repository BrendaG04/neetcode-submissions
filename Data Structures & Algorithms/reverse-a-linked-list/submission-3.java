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
        // /Keeps track of the previous node (helps reverse links).
        ListNode prev = null;
        // /Stores the next node to avoid losing reference.
        ListNode temp ; 
        
        //walker → [1] → [2] → [3] → [4] → null
        //walker → [2] → [3] → [4] → null

        while (walker != null){
            //temp → [2] → [3] → [4] → null
            //we save [2] in temp // save [3] in temp
            temp = walker.next;
            //[1] → null         // [2]->[1]-> null
            walker.next = prev;
            //prev → [1] → null (move prev forward) //prev → [2] → [1] → null
            prev = walker;
            //walker → [2] → [3] → [4] → null (move on to next node) //walker → [3] → [4] → null

            walker = temp;
        }
        return prev;

    }
}
