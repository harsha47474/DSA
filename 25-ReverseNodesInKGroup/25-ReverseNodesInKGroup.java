// Last updated: 11/30/2026, 7:15:45 PM
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        // This pointer always stands right before the group to be reversed
        ListNode beforeStart = dummy;

        while (true) {
            ListNode start = beforeStart.next;
            ListNode end = getTheEnd(beforeStart, k);
            
            // If there aren't enough nodes left, stop completely
            if (end == null) {
                break;
            }

            // Isolate the group
            ListNode nextNode = end.next;
            end.next = null;

            // Reverse the isolated group (Your exact same logic!)
            ListNode temp = start;
            ListNode prev = null;
            while (temp != null) {
                ListNode next = temp.next;
                temp.next = prev;
                prev = temp;
                temp = next;
            }

            // Stitch the links back together manually
            beforeStart.next = prev; // Old previous tail connects to new head
            start.next = nextNode;   // New tail connects to the remaining list

            // Move the anchor forward to the tail of our freshly completed group
            beforeStart = start;
        }

        return dummy.next;
    }

    private ListNode getTheEnd(ListNode beforeStart, int k) {
        ListNode temp = beforeStart;
        for (int i = 0; i < k && temp != null; i++) {
            temp = temp.next;
        }
        return temp;
    }
}
