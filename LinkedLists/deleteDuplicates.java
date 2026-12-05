class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode ptr = head;
        while(ptr != null)
        {
            ListNode next = ptr.next;
            if(next != null && ptr.val == next.val)
            {
                ptr.next = next.next;
              if(next != null && ptr.val == next.val)  ptr.next = next.next;

            } 
            else
            {
                 ptr = ptr.next;
            }
        }
        return head;
    }
}
