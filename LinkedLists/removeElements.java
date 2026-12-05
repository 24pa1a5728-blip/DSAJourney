class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode ptr = head;
        ListNode prev = ptr;
        while(ptr != null)
        {
            if(head.val == val)
            {
                head = head.next;
            }
            if(ptr.val == val)
            {
                ListNode next = ptr.next;
                prev.next =  next;
                 ptr = ptr.next;
               
            }
            else 
            {
                 prev = ptr;
                ptr = ptr.next;
            }
        }
        return head;
    }
}
