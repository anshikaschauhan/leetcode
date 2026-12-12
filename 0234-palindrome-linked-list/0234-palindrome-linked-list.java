
class Solution {
    public boolean isPalindrome(ListNode head) {

        if(head == null || head.next == null) {
            return true;
        }

        // Find middle
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode prev = null;
        ListNode curr = slow;

        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Compare both halves
        ListNode old = head;
        ListNode rev = prev;

        while(rev != null) {
            if(old.val != rev.val) {
                return false;
            }

            old = old.next;
            rev = rev.next;
        }

        return true;
    }
}
