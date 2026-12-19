package com.assignment.dsa.linkedlist;

import com.assignment.dsa.common.ListNode;

/** Problem 7: Keep one copy of each value in a sorted linked list. */
public class RemoveDuplicatesFromSortedList {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val) current.next = current.next.next;
            else current = current.next;
        }
        return head;
    }
}
