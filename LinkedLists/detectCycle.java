public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode ptr = head;
        ListNode slow = ptr;
        ListNode fast = ptr;
        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast)
             {
                slow = head;
                while(slow != fast) {
                slow = slow.next;
                fast = fast.next;  }
                return slow; 
             }   
        }
        return null;
    }
}
