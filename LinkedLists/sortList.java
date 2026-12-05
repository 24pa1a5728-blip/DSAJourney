class Solution {

    public ListNode sortList(ListNode head) {

        // Base condition
        if(head == null || head.next == null)
            return head;

        // Find middle
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while(fast != null && fast.next != null)
        {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Divide the list into two halves
        prev.next = null;

        // Recursively sort both halves
        ListNode left = sortList(head);
        ListNode right = sortList(slow);

        // Merge both sorted halves
        return merge(left, right);
    }

    public ListNode merge(ListNode left, ListNode right) {

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while(left != null && right != null)
        {
            if(left.val <= right.val)
            {
                tail.next = left;
                left = left.next;
            }
            else
            {
                tail.next = right;
                right = right.next;
            }

            tail = tail.next;
        }

        if(left != null)
            tail.next = left;

        if(right != null)
            tail.next = right;

        return dummy.next;
    }
}
