package com.leetcode.hard;

public class SortList {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            this.val = x;
        }
    }


    public static void main(String a[]) {
        SortList.ListNode listNode = new SortList.ListNode(1);
        listNode.next = new SortList.ListNode(4);
        listNode.next.next = new SortList.ListNode(2);
        listNode.next.next.next = new SortList.ListNode(1);
        listNode.next.next.next.next = new SortList.ListNode(3);
        ListNode result = sortList(listNode);
        System.out.print(result.next);
    }

    private static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode middle = getMiddleNode(head);
        ListNode nextToMiddle = middle.next;
        middle.next = null;

        ListNode left = sortList(head);
        ListNode right = sortList(nextToMiddle);

        return sortedMerge(left, right);
    }

    private static ListNode sortedMerge(ListNode left, ListNode right)
    {
        ListNode result = null;
        /* Base cases */
        if (left == null)
            return right;
        if (right == null)
            return left;

        /* Pick either a or b, and recur */
        if (left.val <= right.val) {
            result = left;
            result.next = sortedMerge(left.next, right);
        }
        else {
            result = right;
            result.next = sortedMerge(left, right.next);
        }
        return result;
    }

    private static ListNode getMiddleNode(ListNode node) {
        ListNode fast = node;
        ListNode slow = node;
        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }
}
