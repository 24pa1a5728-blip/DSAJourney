class Solution {
public ListNode reverseBetween(ListNode head, int left, int right) {
ListNode ptr = head;
ListNode revList = new ListNode(Integer.MIN_VALUE);
ListNode revPtr = revList;
int currIndex = 1;
while(ptr != null && currIndex < left)
{
   revPtr.next = new ListNode(ptr.val);
   ptr = ptr.next;
   revPtr = revPtr.next; 
   currIndex++;
}
Stack<ListNode> stack = new Stack<>();
while(ptr != null && currIndex <= right)
{
  stack.push(ptr);
   ptr = ptr.next;
 currIndex++;

}
while(!stack.isEmpty())
{
 revPtr.next = new ListNode(stack.pop().val);
revPtr = revPtr.next;
} 
while(ptr != null && currIndex >= right)
{
 revPtr.next = new ListNode(ptr.val);
 ptr = ptr.next;
   revPtr = revPtr.next; 
 currIndex++;}

return revList.next;
}
}
