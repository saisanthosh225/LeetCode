package com.leetcode.hard;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MergeKSortedLists {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            this.val = x;
        }
    }

    static class ListNodeComparator implements Comparator<ListNode> {
        public int compare(ListNode l1, ListNode l2) {
            if (l1.val < l2.val)
                return -1;
            else if (l1.val > l2.val)
                return 1;
            return 0;
        }
    }

    public static void main(String a[]) {
        ListNode node1 = new ListNode(1);
        node1.next = new ListNode(4);
        node1.next.next = new ListNode(5);
        ListNode node2 = new ListNode(1);
        node2.next = new ListNode(3);
        node2.next.next = new ListNode(4);
        ListNode node3 = new ListNode(2);
        node3.next = new ListNode(6);
        ListNode[] nodes = {node1, node2, node3};
        System.out.println(mergeKLists(nodes));
    }

    private static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> queue = new PriorityQueue<>(new ListNodeComparator());
        for (int i = 0; i < lists.length; i++) {
            queue.add(lists[i]);
        }

        ListNode result = new ListNode(0);
        ListNode temp = result;
        while(!queue.isEmpty()) {
            ListNode current = queue.poll();
            temp.next = current;
            if (current.next != null) {
                queue.add(current.next);
            }
            temp = temp.next;
        }

        return result.next;
    }
}
