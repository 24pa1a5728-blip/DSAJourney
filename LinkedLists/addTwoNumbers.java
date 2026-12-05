class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       int carry = 0 , sum = 0,digit = 0;
       ListNode ptr1 = l1;
       ListNode ptr2 = l2;
       ListNode res = new ListNode(-1);
       ListNode dummy = res;
       ListNode tail = res;
       while(ptr1 != null && ptr2 != null)
       {
          sum = ptr1.val+ptr2.val+carry;
          digit = sum % 10;
          carry = sum / 10;
          ListNode node = new ListNode(digit);
          tail.next = node;
          tail = node;
          ptr1 = ptr1.next;
          ptr2 = ptr2.next; 
       }
       if(ptr1 != null)
       {
          while(ptr1 != null)
          {
            sum = ptr1.val + carry;
            digit = sum % 10;
            carry = sum / 10;
            ListNode node = new ListNode(digit);
            tail.next = node;
            tail = node;
            ptr1 = ptr1.next;
          }
       }
       else
       {
        while(ptr2 != null)
        {
            sum = ptr2.val + carry;
            digit = sum % 10;
            carry = sum / 10;
            ListNode node = new ListNode(digit);
            tail.next = node;
            tail = node;
            ptr2 = ptr2.next;
        }
       }
       if(carry > 0)
       {
        ListNode node = new ListNode(carry);
            tail.next = node;
            tail = node;
       }
       tail.next = null;
       return dummy.next;
    }
}
