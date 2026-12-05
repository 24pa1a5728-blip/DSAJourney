class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if(head.next == null) return null;
        ListNode slow = head;
        ListNode fast = head;
        ListNode prevS = slow;
        while(fast != null && fast.next != null)
        {
            prevS = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prevS.next = slow.next;
        return head;
    }
}
