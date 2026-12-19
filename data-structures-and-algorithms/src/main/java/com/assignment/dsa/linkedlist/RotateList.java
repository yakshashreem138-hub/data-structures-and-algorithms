package com.assignment.dsa.linkedlist;

import com.assignment.dsa.common.ListNode;

/** Problem 6: Rotate a linked list to the right by k places. */
public class RotateList {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        int length = 1; ListNode tail = head;
        while (tail.next != null) { tail = tail.next; length++; }
        int shift = k % length;
        if (shift == 0) return head;
        tail.next = head;
        int stepsToNewTail = length - shift - 1;
        ListNode newTail = head;
        for (int i = 0; i < stepsToNewTail; i++) newTail = newTail.next;
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}
