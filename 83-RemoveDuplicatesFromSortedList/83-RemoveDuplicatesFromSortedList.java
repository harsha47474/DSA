// Last updated: 11/30/2026, 7:14:49 PM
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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null){
            return null;
        }
        
        ListNode temp = head.next;
        ListNode prev = head;
        while(temp != null){
            if(temp.val == prev.val){
                prev.next = temp.next;
            }else{
                prev = prev.next;
            }
            temp = temp.next;
        }
        return head;
    }
}