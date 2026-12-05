class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ptr1 = list1;
        ListNode ptr2 = list2;
        ListNode newList = new ListNode(-111);
        ListNode newHead = newList;
        ListNode tail = newList;
        while(ptr1 != null && ptr2 != null)
        {
            if(ptr1.val == ptr2.val)
            {
                ListNode node1 = new ListNode(ptr1.val);
                tail.next = node1;
                tail = node1;
                ListNode node2 = new ListNode(ptr2.val);
                tail.next = node2;
                tail = node2;
                ptr1 = ptr1.next;
                ptr2 = ptr2.next;
            }
            else if(ptr1.val < ptr2.val)
            {
                ListNode node1 = new ListNode(ptr1.val);
                tail.next = node1;
                tail = node1;
                ptr1 = ptr1.next;
            }
            else{
                ListNode node2 = new ListNode(ptr2.val);
                tail.next = node2;
                tail = node2;
                ptr2 = ptr2.next;
            }
        }
        if(ptr1 != null){
            while(ptr1 != null)
            {
                ListNode node1 = new ListNode(ptr1.val);
                 tail.next = node1;
                tail = node1;
                ptr1 = ptr1.next;
            }
        }
        else{
            while(ptr2 != null)
            {
                 ListNode node2 = new ListNode(ptr2.val);
                tail.next = node2;
                tail = node2;
                ptr2 = ptr2.next;
            }
        }
        tail.next = null;
        return newHead.next;  
    }
}
