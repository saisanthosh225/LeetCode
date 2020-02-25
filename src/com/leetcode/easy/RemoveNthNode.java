package com.leetcode.easy;

public class RemoveNthNode {
    public static void main(String a[]) {
        LinkedList linkedList = new LinkedList();
        linkedList.insert(1);
        linkedList.insert(2);
        linkedList.insert(3);
        linkedList.insert(4);
        linkedList.insert(5);

        //onePassRemove(linkedList.head, 2);
        twoPassRemove(linkedList.head, 2);
    }

    private static Node onePassRemove(Node head, int n) {
        Node fast = head;
        Node slow = head;
        for (int i = 0 ; i < n; i++) {
            fast = fast.next;
        }

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    private static Node twoPassRemove(Node head, int n) {
        int length = 0;
        Node temp = head;
        while (temp != null) {
            length += 1;
            temp = temp.next;
        }

        int indexToRemove = length - n;
        if (indexToRemove == 0) {
            return head.next;
        }
        temp = head;
        int counter = 0;
        while (temp != null) {
            counter += 1;
            if (counter == indexToRemove) {
                temp.next = temp.next.next;
            }
            temp = temp.next;
        }

        return head;
    }
}
