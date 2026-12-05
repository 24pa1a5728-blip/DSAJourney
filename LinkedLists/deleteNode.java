class Solution {
    public void deleteNode(ListNode node) {
        ListNode temp = node;
        ListNode next = temp.next;
        temp.val = next.val;
        temp.next = next.next;
    }
}
