class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null) return null;
        int length = 0;
        ListNode ptr = head;
        while(ptr != null){
            length ++;
            ptr = ptr.next;
        }
         if(length == 1) return head;
        if(length < k)
        {
            k %= length;
        }
        return rotate(head,k);
        
    }
    public ListNode rotate(ListNode head,int k)
    {
        while(k > 0) {
        ListNode ptr = head;
        ListNode prev = ptr;
        ListNode preprev = prev;
        while(ptr != null)
        {
            preprev = prev;
            prev = ptr;
            ptr = ptr.next;
        }
        preprev.next = null;
        prev.next = head;
        head = prev;
        k--;
        }
        return head;
    }
}
