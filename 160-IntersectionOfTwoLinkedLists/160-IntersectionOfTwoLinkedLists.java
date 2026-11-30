// Last updated: 11/30/2026, 7:13:34 PM
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashSet<ListNode> visitedNodes = new HashSet<>();

        ListNode temp1 = headA;
        while (temp1 != null) {
            visitedNodes.add(temp1);
            temp1 = temp1.next;
        }

        ListNode temp2 = headB;
        while(temp2 != null){
            if(visitedNodes.contains(temp2)){
                return temp2;
            }
            temp2 = temp2.next;
        }

        return null;
    }
}