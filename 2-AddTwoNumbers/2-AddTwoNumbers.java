// Last updated: 11/30/2026, 7:16:13 PM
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // initialize a variable for carry (9+1 = 0 (1 carry) like that)
        int carry = 0;
        ListNode sumNode = new ListNode(0);
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        ListNode temp3 = sumNode;
        while (temp1 != null || temp2 != null || carry > 0) {
            int sum = carry;
            
            if(temp1 != null){
                sum += temp1.val;
                temp1 = temp1.next;
            }

            if(temp2 != null){
                sum+= temp2.val;
                temp2 = temp2.next;
            }

            carry = sum / 10;
            temp3.next = new ListNode(sum % 10);
            
            temp3 = temp3.next;
        }
        return sumNode.next;
    }
}