class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode first = dummy;
        for (int i = 1; i < left; i++) {
            first = first.next;
        }
        ListNode curr = first.next;
        ListNode prev = null;
        ListNode next = null;
        for (int i = 0; i < right - left + 1; i++) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        first.next.next = curr;
        first.next = prev;
        return dummy.next;
    }
}