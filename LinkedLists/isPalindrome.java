class Solution {
    public boolean isPalindrome(ListNode head) {
        //dividing the linked list into two halves
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = slow;
        while(fast != null && fast.next!= null)
        {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null;
        //reversing the second half of the linked list
        ListNode prevR = null;
        ListNode curr = slow;
        while(curr != null)
        {
            ListNode next = curr.next;
            curr.next = prevR;
            prevR = curr;
            curr = next;
        }
      ListNode  headR = prevR;
        //comparing two linked lists
        ListNode ptr1 = head;
        ListNode ptr2 = headR;
        while(ptr1 != null && ptr2 != null)
        {
            if(ptr1.val == ptr2.val){
                ptr1 = ptr1.next;
                ptr2 = ptr2.next;
            }
            else
            {
                return false;
            }
        }
       return true;
    }
}
