class Solution {
    public ListNode reverseList(ListNode head) {
        Stack<Integer> revStack = new Stack<>();
        while(head != null)
        {
            revStack.push(head.val);
            head = head.next;
        } 
        ListNode revList = new ListNode(-1);
        ListNode ptr = revList;
        while(!revStack.isEmpty())
        {
           ptr.next=new ListNode(revStack.pop());
           ptr = ptr.next;
        }       
        return revList.next;
    }
}
