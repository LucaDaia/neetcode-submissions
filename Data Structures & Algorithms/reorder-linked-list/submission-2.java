
class Solution {
    public void reorderList(ListNode head) {

        if (head == null || head.next == null) return;

        ListNode middle = findMiddle(head);

        ListNode tail = revertList(middle.next);
        middle.next = null;

        while (tail != null) {

            ListNode t1 = head.next;
            ListNode t2 = tail.next;

            head.next = tail;
            tail.next = t1;

            head = t1;
            tail = t2;
        }
    }

    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static ListNode revertList(ListNode head) {
        ListNode prev = null;

        while (head != null) {
            ListNode temp = head.next;
            head.next = prev;
            prev = head;
            head = temp;
        }

        return prev;
    }
}
