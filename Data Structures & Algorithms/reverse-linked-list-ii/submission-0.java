class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ListNode curr = head;
        ListNode prev = null;

        int length = right - left + 1;

        if (left > 1) {
            while ((left - 1) > 0 && curr != null) {
                left--;
                right--;
                prev = curr;
                curr = curr.next;
            }
        }

        ListNode leftNode = curr;

        while ((right - 1) > 0 && curr != null) {
            right--;
            curr = curr.next;
        }

        ListNode rightNode = curr;

        // Node immediately after the sublist
        curr = rightNode.next;

        // Reverse the sublist
        int i = 0;

        while (i < length) {
            ListNode temp = leftNode.next;
            leftNode.next = curr;
            curr = leftNode;
            leftNode = temp;
            i++;
        }

        // Reconnect the reversed sublist
        if (prev != null) {
            prev.next = curr;
        } else {
            head = curr;
        }

        return head;
    }
}