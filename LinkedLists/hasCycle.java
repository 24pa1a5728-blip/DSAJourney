public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head == null) return false;
        ListNode ptr = head;
        ListNode slow = ptr;
        ListNode fast = ptr;
        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) return true;
        }
        return false;
    }
}
