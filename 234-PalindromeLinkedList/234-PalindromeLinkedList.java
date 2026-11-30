// Last updated: 11/30/2026, 7:12:58 PM
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null)
            return true;
        
        ListNode slow = head;
        ListNode fast = head;

        // 1. Corrected loop guard to find the middle safely
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse the second half of the list
        ListNode newHead = reverse(slow);
        
        ListNode first = head;
        ListNode second = newHead;
        boolean isPalin = true;

        // 3. Compare values side-by-side
        while (second != null) {
            if (first.val != second.val) {
                isPalin = false;
                break; // Break early so we can restore the list below
            }
            first = first.next;
            second = second.next;
        }

        // 4. Cleanly restore the list using our reference to newHead
        reverse(newHead);
        
        return isPalin;
    }

    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        ListNode next = null;

        while (current != null) {
            next = current.next; 
            current.next = prev; 
            prev = current; 
            current = next; 
        }
        return prev; 
    }
}
