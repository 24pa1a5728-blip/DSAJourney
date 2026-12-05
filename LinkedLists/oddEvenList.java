class Solution {
    public ListNode oddEvenList(ListNode head) {
        if(head == null)
        {
            return null;
        }
        ListNode dummy = new ListNode(-1);
        ListNode currentNew = dummy;
        ListNode currentOld = head;
         while(currentOld != null)
         {
            currentNew.next = new ListNode(currentOld.val);
            currentNew = currentNew.next;
            currentOld = currentOld.next;
         }
         ListNode ptr = head;
         int ogLen= 0;
         while(ptr != null)
         {
             ogLen++;
             ptr = ptr.next;
         }
         ListNode dummyPtr = dummy.next;
         int dummyLen = 0;
         while(dummyPtr != null){
            dummyLen++;
            dummyPtr = dummyPtr.next;
         }
         ptr = head;
         for(int i=1;i<ogLen;i+=2)
         {
            ListNode oddNodes = ptr.next.next;
            ptr.next = oddNodes;
            ptr = ptr.next; 
         }
         dummy = dummy.next.next;
         dummyPtr = dummy;
         for(int i=2;i<dummyLen;i+=2)
         {
            ListNode evenNodes = dummyPtr.next.next;
            dummyPtr.next = evenNodes;
            dummyPtr = dummyPtr.next;
         }
         ListNode temp = head;
         while(temp.next != null) temp = temp.next;
         temp.next = dummy;
         return head;
    }
}
