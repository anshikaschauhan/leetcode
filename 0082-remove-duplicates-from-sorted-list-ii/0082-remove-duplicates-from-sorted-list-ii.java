
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(-1);
        ListNode upd = dummy;

        while(head != null) {

            if(head.next != null && head.val == head.next.val) {

                int a = head.val;

                while(head != null && head.val == a) {
                    head = head.next;
                }
            }

            else {
                upd.next = head;
                upd = upd.next;
                head = head.next;
            }
        }

        upd.next = null;

        return dummy.next;
    }
}
