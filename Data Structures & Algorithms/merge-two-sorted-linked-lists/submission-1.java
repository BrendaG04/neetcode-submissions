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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode dummy = new ListNode();
        ListNode node = dummy;

        //check while both lists are not empty
        while (list1!=null && list2 != null){
            //if the value from list1 is less 
            if(list1.val < list2.val){
                //add that value to the dummy node
                node.next = list1;
                //update to next pointer
                list1 = list1.next;
            } else {
                node.next = list2;
                list2 = list2.next;
            }
            node = node.next;
        }
        
        if(list1 != null){
            node.next = list1;
        }else{                
            node.next = list2;
        }
        return dummy.next;
    }
}