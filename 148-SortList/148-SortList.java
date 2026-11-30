// Last updated: 11/30/2026, 7:13:43 PM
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
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // step 1 : is to find the mid and make the mid.next to null to sepereate the linked list
        ListNode mid = findMid(head);
        ListNode nextToMid = mid.next;
        mid.next = null;

        // step 2 : split the list recursively both left and right and then use the merge function to sort the list and merge it
        ListNode left = sortList(head);
        ListNode right = sortList(nextToMid);

        return merge(left, right);
    }

    private ListNode findMid(ListNode head) {
        // using slow and fast pointer to return the mid of the given linked list
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    private ListNode merge(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }

        // if elements remaining in the list then merge the rest completely to the current
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;
    }
}