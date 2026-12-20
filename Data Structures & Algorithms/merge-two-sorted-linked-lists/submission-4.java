/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode list3 = new ListNode();
        ListNode head = list3;

        while (list1 != null && list2 != null) {
            ListNode temp;

            // temp = list1.val <= list2.val ? list1 : list2;
            if (list1.val <= list2.val) {
                temp = new ListNode(list1.val);
                list1 = list1.next;
            } else {
                temp = new ListNode(list2.val);
                list2 = list2.next;
            }
            list3.next = temp;
            list3 = list3.next;
        }

        if (list1 == null) {
            list3.next = list2;

        } else if (list2 == null) {
            list3.next = list1;
        }

        return head.next;
    }
}