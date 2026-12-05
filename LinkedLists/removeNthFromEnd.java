class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode ptr = head;
        int length = 0;
        while(ptr != null)
        {
            length++;
            ptr = ptr.next;
        }
         ptr = head;
        int pos = length - n;
        if(pos == 0)
        {
            head = head.next;
            return head;
        }
        for(int i=0;i<pos-1;i++) ptr= ptr.next;
        ListNode nodeToDelete = ptr.next;
        ListNode nextNode = nodeToDelete.next;
        ptr.next = nextNode;
        return head;
    }
}
